# SBB1 프로젝트 요약

질문/답변 게시판. Spring Boot + JPA(MySQL) + Spring Security + Thymeleaf + Bootstrap.

## 1. 구조
```
com.mysite.sbb1
├─ question / answer / member   각각 controller · service · repository · entity · dto
├─ audit    BaseEntity(작성자·작성/수정시각 자동 기록), AuditConfig, AuditorAwareImple
├─ config   SecurityConfig
└─ common   indexController(/, /temp), StartController(/start)
```
요청 흐름: `Controller → Service → Repository → DB`, 화면은 `templates/*.html`(Thymeleaf).

## 2. 엔티티와 관계
| 엔티티 | 핵심 |
|---|---|
| Question | `subject`(200자, not null), `content`(TEXT), `answerList`(1:N), `author`(N:1 Member) |
| Answer | `content`(컬럼명 `countent`, TEXT), `question`(N:1), `author`(N:1 Member) |
| Member | `username`(unique), `password`(BCrypt 암호화), `email`, `gender`, `department`(enum, STRING 저장) |

- `@OneToMany(mappedBy="question", cascade=ALL, orphanRemoval=true)`: FK는 Answer 쪽이 관리. 질문 삭제 시 답변도 삭제.
- `@ManyToOne` / `@OneToMany`는 `LAZY`로 필요할 때만 조회.
- `@ToString(exclude="answerList")`: Question↔Answer 순환 호출(StackOverflow) 방지.
- `BaseEntity`: `@CreatedBy`, `@LastModifiedBy`와 `BaseTimeEntity`의 `@CreatedDate`, `@LastModifiedDate`로 자동 기록 (`@EnableJpaAuditing`).

## 3. Repository
- `JpaRepository<Question, Long>` 상속 → `save`, `findById`, `delete` 등 자동 제공.
- 메서드 이름 규칙으로 쿼리 생성: `findBySubject`, `findBySubjectAndContent`, `findBySubjectLike`.
- 페이징: `findAll(Pageable)`.

## 4. 페이징
```java
PageRequest.of(page, 10, Sort.by(Sort.Order.desc("created")))  // page는 0부터
questionRepository.findAll(pageable);                           // Page<Question>
```
컨트롤러: `@RequestParam(value="page", defaultValue="0") int page`.
화면: `paging.number`(현재 페이지), `paging.totalPages`, `hasPrevious`, `hasNext`.

## 5. URL
| URL | 설명 | 로그인 |
|---|---|---|
| GET `/question/list` | 목록(페이징) | 필요 |
| GET `/question/{id}` | 상세 | 필요 |
| GET·POST `/question/create` | 질문 등록 | 필요 |
| GET·POST `/question/modify/{id}` | 질문 수정(작성자만) | 필요 |
| GET `/question/delete/{id}` | 질문 삭제(작성자만) | 필요 |
| POST `/answer/create/{id}` | 답변 등록 | 필요 |
| GET·POST `/answer/modify/{id}` | 답변 수정(작성자만) | 필요 |
| GET `/answer/delete/{id}` | 답변 삭제(작성자만) | 필요 |
| GET·POST `/member/signup`, GET `/member/login` | 회원가입 / 로그인 | 불필요 |

수정/삭제 권한 검사: `author.getUsername().equals(principal.getName())` 아니면 `ResponseStatusException`.

## 6. 보안 (SecurityConfig)
- `formLogin`: 로그인 페이지 `/member/login`, 성공 시 `/`, 실패 시 `/member/login/error`.
- 허용: `/css/**`, `/js/**`, `/`, `/member/**`. 나머지는 `authenticated()`.
- `BCryptPasswordEncoder`로 비밀번호 암호화.
- `@EnableMethodSecurity` + `@PreAuthorize("isAuthenticated()")`로 메서드 단위 로그인 검사.
- `MemberService implements UserDetailsService`: `loadUserByUsername()`에서 DB 회원 조회. username이 `admin`이면 ADMIN, 아니면 USER 권한.
- 컨트롤러에서 현재 사용자: `Principal.getName()` → `memberService.getMember()`.

## 7. DTO + Validation
- `QuestionDto`: `@NotEmpty`, `@Size(max=150)` / `AnswerDto`: `@NotEmpty`.
- `MemberDto`: `@Size`, `@Email`, `@NotNull`, `@AssertTrue`, 비밀번호 확인(password1/password2).
- 컨트롤러: `@Valid DTO` + `BindingResult`, 오류가 있으면 `bindingResult.hasErrors()`로 폼으로 복귀.
- 엔티티 대신 DTO로 폼 값을 받아 서비스에서 엔티티로 변환.

## 8. 설정 (application.yml)
- 포트 8080, MySQL `sbb_c` DB, Thymeleaf `cache: false`.
- `ddl-auto: update`(테이블 자동 생성/유지), `show-sql: true`, 카멜케이스 → 언더스코어 컬럼명.
- `open-in-view: true`.

## 9. 자주 쓰는 애노테이션
`@Entity` 테이블 매핑 · `@Id`/`@GeneratedValue(IDENTITY)` 기본키 자동 증가 · `@Builder` 빌더 · `@RequiredArgsConstructor` final 필드 생성자 주입 · `@Slf4j` 로그 · `@PathVariable` 경로 값 · `@RequestParam` 쿼리 파라미터 · `@Valid` 검증 실행 · `@PreAuthorize` 권한 검사 · `@Bean` 빈 등록.

## 10. 학습 시 짚을 점
- 연관관계의 주인(`mappedBy`)과 FK 위치
- LAZY vs EAGER, `cascade`, `orphanRemoval`
- 페이지 번호는 0부터, 정렬은 `Sort`
- 인증(로그인)과 인가(작성자 확인)의 차이
- 비밀번호는 평문 저장 금지(BCrypt)
