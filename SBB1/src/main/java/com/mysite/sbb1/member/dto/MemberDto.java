package com.mysite.sbb1.member.dto;


import com.mysite.sbb1.member.constant.Department;
import com.mysite.sbb1.member.constant.Gender;
import groovy.transform.builder.Builder;
import jakarta.validation.constraints.*;
import lombok.*;

@Getter  // 모든 필드의 getter 메서드 자동 생성(Lombok)
@Setter  // 모든 필드의 setter 메서드 자동 생성(Lombok)
@ToString  // toString() 메서드 자동 생성(Lombok)
@NoArgsConstructor  // 기본(파라미터 없는) 생성자 자동 생성(Lombok)
@AllArgsConstructor  // 모든 필드를 받는 생성자 자동 생성(Lombok)
@Builder  // 빌더 패턴으로 객체 생성 가능(Lombok)
public class MemberDto {
    @NotEmpty(message = "사용자 ID는 필수 항목입니다.")  // null과 빈 문자열("") 허용 안 함
    @Size(min = 3, max = 30, message = "사용자ID는 3~30자로 입력하세요.")  // 문자열 길이 제한 검사
    private String username;

    @NotEmpty(message = "비밀번호는 필수 항목입니다.")  // null과 빈 문자열("") 허용 안 함
    @Size(min = 4, message = "비밀번호는 4자 이상이어야 합니다.")  // 문자열 길이 제한 검사
    private String password1;

    @NotEmpty(message = "비밀번호 확인은 필수 항목입니다.")  // null과 빈 문자열("") 허용 안 함
    private String password2;

    @NotEmpty(message = "이메일은 필수 항목입니다.")  // null과 빈 문자열("") 허용 안 함
    @Email(message = "올바른 이메일 형식이 아닙니다.")  // 이메일 형식 검사
    private String email;

    @NotNull(message = "성별을 선택하세요.")  // null 허용 안 함
    private Gender gender;

    @NotNull(message = "학과를 선택하세요.")  // null 허용 안 함
    private Department department;

    // 등록 확인(체크박스): 미체크 시 null 이므로 Boolean 권장
    @AssertTrue(message = "등록(이용) 확인에 동의해야 가입할 수 있습니다.")  // 값이 true여야 통과
    private Boolean registration;
}