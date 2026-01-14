package com.book.sse.notification.application.service;

import java.io.IOException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@Service
public class SseService {

    private final ConcurrentHashMap<Long, Set<SseEmitter>> emitters = new ConcurrentHashMap<>();

    public SseEmitter add(Long userId, SseEmitter emitter) {
        emitters.computeIfAbsent(userId, k -> ConcurrentHashMap.newKeySet()).add(emitter);
        return emitter;
    }

    public void remove(Long userId, SseEmitter emitter) {
        Set<SseEmitter> set = emitters.get(userId);
        if (set != null) {
            set.remove(emitter);
            if (set.isEmpty()) {
                emitters.remove(userId);
            }
        }
    }

    public boolean hasEmitters(Long userId) {
        Set<SseEmitter> set = emitters.get(userId);
        return set != null && !set.isEmpty();
    }

    public void send(Long userId, SseEmitter.SseEventBuilder event) {
        Set<SseEmitter> set = emitters.get(userId);
        if (set == null || set.isEmpty()) {
            return;
        }

        for (SseEmitter emitter : set) {
            try {
                emitter.send(event);
            } catch (IOException | IllegalStateException ex) {
                remove(userId, emitter); // 연결 끊김/응답 커밋 등 -> 제거
            }
        }
    }

    public void sendToAll(SseEmitter.SseEventBuilder event) {
        emitters.forEach((userId, set) -> send(userId, event));
    }

    public void completeAll() {
        emitters.forEach((userId, set) -> {
            for (SseEmitter emitter : set) {
                try {
                    emitter.complete();
                } catch (Exception ignore) {
                }
            }
        });
        emitters.clear();
    }

}
