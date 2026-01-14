package com.book.sse.user.domain.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
public class UserAddress {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false, length = 5)
    private String zipcode;

    @Column(nullable = false, length = 255)
    private String roadAddress;

    @Column(length = 255)
    private String jibunAddress;

    @Column(length = 255)
    private String detailAddress;

    @Column(nullable = false, length = 50)
    private String label;

    @Column(nullable = false)
    private boolean isDefault;

    @Column(nullable = false)
    private int sortOrder;


    private UserAddress(
            String zipcode,
            String roadAddress,
            String jibunAddress,
            String detailAddress,
            String label
    ) {
        this.zipcode = zipcode;
        this.roadAddress = roadAddress;
        this.jibunAddress = jibunAddress;
        this.detailAddress = detailAddress;
        this.label = label;
        this.isDefault = true;
        this.sortOrder = 0;
    }

    public static UserAddress create(
            String zipcode,
            String roadAddress,
            String jibunAddress,
            String detailAddress,
            String label
    ) {
        return new UserAddress(zipcode, roadAddress, jibunAddress, detailAddress, label);
    }


    void assignUser(User user) {
        this.user = user;
    }

}
