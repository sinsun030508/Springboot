package com.mysite.sbb1.audit;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@EntityListeners(AuditingEntityListener.class)  // 엔티티 저장/수정 시 이벤트 감지(Auditing용)
@MappedSuperclass  // 테이블은 만들지 않고 필드만 자식 엔티티에 상속
@Setter  // 모든 필드의 setter 메서드 자동 생성(Lombok)
@Getter  // 모든 필드의 getter 메서드 자동 생성(Lombok)
public class BaseEntity extends BaseTimeEntity{
    @CreatedBy  // 생성한 사용자 자동 기록
    @Column(updatable = false)  // 컬럼 설정: 수정 불가(최초 저장 시에만 기록)
    private String createdBy;

    @LastModifiedBy  // 마지막 수정한 사용자 자동 기록
    private String modifiedBy;

}
