package com.book.sse.auth.application.dto.request;


import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record SignupRequest(

        @NotBlank(message = "회원가입: 이름은 필수 입니다.")
        @Size(max = 50, message = "회원가입: 이름은 최대 50자까지 가능합니다.")
        String name,

        @Email(message = "회원가입: 이메일 형식이 올바르지 않습니다.")
        @NotBlank(message = "회원가입: 이메일은 필수 입니다.")
        @Size(max = 255, message = "회원가입: 이메일은 최대 255자까지 가능합니다.")
        String email,

        @NotBlank(message = "회원가입: 비밀번호는 필수 입니다.")
        @Pattern(
                regexp = "^(?=.*[A-Za-z])(?=.*\\d)(?=.*[!@#$%^&*()_+\\-={}|\\[\\]:\";'<>?,./]).{8,}$",
                message = "회원가입: 비밀번호는 최소 8자이며, 영문자/숫자/특수문자를 각각 1개 이상 포함해야 합니다."
        )
        @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
        String password,

        @NotBlank(message = "회원가입: 우편번호는 필수 입니다.")
        @Pattern(regexp = "^\\d{5}$", message = "회원가입: 우편번호는 5자리 숫자여야 합니다.")
        String zipcode,

        @NotBlank(message = "회원가입: 도로명 주소는 필수 입니다.")
        @Size(max = 255, message = "회원가입: 도로명 주소는 최대 255자까지 가능합니다.")
        String roadAddress,

        @Size(max = 255, message = "회원가입: 지번 주소는 최대 255자까지 가능합니다.")
        String jibunAddress,

        @Size(max = 255, message = "회원가입: 상세 주소는 최대 255자까지 가능합니다.")
        String detailAddress,

        @NotBlank(message = "회원가입: 주소 라벨은 필수 입니다.")
        @Size(max = 50, message = "회원가입: 주소 라벨은 최대 50자까지 가능합니다.")
        String label
) {

}
