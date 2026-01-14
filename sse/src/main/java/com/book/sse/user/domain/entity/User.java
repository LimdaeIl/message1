package com.book.sse.user.domain.entity;

import com.book.sse.common.audit.BaseEntity;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
@Entity
public class User extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String email;

    private String password;

    @Enumerated(EnumType.STRING)
    private UserRole role;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<UserAddress> addresses = new ArrayList<>();

    private User(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = UserRole.ROLE_USER;
    }

    public static User create(
            String name,
            String email,
            String password,
            String zipcode,
            String roadAddress,
            String jibunAddress,
            String detailAddress,
            String label
    ) {
        User user = new User(name, email, password);

        UserAddress address = UserAddress.create(
                zipcode,
                roadAddress,
                jibunAddress,
                detailAddress,
                label
        );

        user.addAddress(address);
        return user;
    }

    public void addAddress(UserAddress address) {
        address.assignUser(this);
        this.addresses.add(address);
    }
}

