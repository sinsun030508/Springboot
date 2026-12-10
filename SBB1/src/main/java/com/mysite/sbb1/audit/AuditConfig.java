package com.mysite.sbb1.audit;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@Configuration  // 스프링 설정 클래스로 등록
@EnableJpaAuditing //자동 감지

public class AuditConfig {
    @Bean  // 반환 객체를 스프링 빈으로 등록
    public AuditorAware<String> auditorAware(){
        return new AuditorAwareImple();
    }
}
