package com.mysite.sbb1;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * 기본 테스트 : 스프링 애플리케이션이 에러 없이 실행(빈 등록, DB 연결 등)되는지 확인
 */
@SpringBootTest  // 스프링 컨텍스트를 띄워 통합 테스트 실행
class Sbb1ApplicationTests {

    @Test  // 테스트 메서드 표시
    void contextLoads() {
    }

}
