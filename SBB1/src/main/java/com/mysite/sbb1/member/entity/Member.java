package com.mysite.sbb1.member.entity;


import com.mysite.sbb1.audit.BaseEntity;
import com.mysite.sbb1.audit.BaseTimeEntity;
import com.mysite.sbb1.member.constant.Department;
import com.mysite.sbb1.member.constant.Gender;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity  // DB 테이블과 연결되는 JPA 엔티티 클래스
@Getter  // 모든 필드의 getter 메서드 자동 생성(Lombok)
@Setter  // 모든 필드의 setter 메서드 자동 생성(Lombok)
@ToString  // toString() 메서드 자동 생성(Lombok)
@NoArgsConstructor  // 기본(파라미터 없는) 생성자 자동 생성(Lombok)
@AllArgsConstructor  // 모든 필드를 받는 생성자 자동 생성(Lombok)
@Builder  // 빌더 패턴으로 객체 생성 가능(Lombok)
public class Member extends BaseTimeEntity {

    @Id  // 기본키(PK) 지정
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // 기본키 값을 DB가 자동 증가(auto_increment)로 생성
    private Long id;

    @Column(nullable = false)  // 컬럼 설정: null 저장 불가
    private String username;                // 이름

    private String password;                // 비밀번호

    @Column(unique = true, nullable = false)  // 컬럼 설정: 중복 값 불가(유니크), null 저장 불가
    private String email;                   // 이메일

    @Enumerated(EnumType.STRING)//열거형
    @Column(nullable = false, length = 20)  // 컬럼 설정: 최대 20자, null 저장 불가
    private Gender gender;                  // 성별

    @Enumerated(EnumType.STRING)  // enum을 DB에 저장하는 방식 지정(STRING = 이름 문자열로 저장)
    @Column(nullable = false, length = 30)  // 컬럼 설정: 최대 30자, null 저장 불가
    private Department department;          // 학과

    @Column(nullable = false)  // 컬럼 설정: null 저장 불가
    private Boolean registration;           // 등록 확인



}
