package com.mysite.sbb1.member.constant;

import lombok.Getter;

@Getter  // 모든 필드의 getter 메서드 자동 생성(Lombok)
public enum MemberRole {
    ADMIN("ROLE_ADMIN"),
    USER("ROLE_USER");

    private String value;

    MemberRole(String value){
        this.value=value;

    }
}
