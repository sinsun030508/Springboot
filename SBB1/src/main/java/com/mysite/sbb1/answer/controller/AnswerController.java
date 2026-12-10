package com.mysite.sbb1.answer.controller;

import com.mysite.sbb1.answer.dto.AnswerDto;
import com.mysite.sbb1.answer.entity.Answer;
import com.mysite.sbb1.answer.service.AnswerService;
import com.mysite.sbb1.member.entity.Member;
import com.mysite.sbb1.member.servuce.MemberService;
import com.mysite.sbb1.question.dto.QuestionDto;
import com.mysite.sbb1.question.entity.Question;
import com.mysite.sbb1.question.service.QuestionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.security.Principal;
import java.time.LocalDateTime;

@Controller  // 웹 요청을 처리하고 뷰(HTML) 이름을 반환하는 컨트롤러
@RequiredArgsConstructor  // final 필드 생성자 자동 생성 → 의존성 주입(Lombok)
@RequestMapping("/answer")  // 이 컨트롤러의 공통 URL 경로 지정
@Slf4j  // 로그 객체 log 자동 생성(Lombok)
public class AnswerController {

    private final QuestionService questionService;
    private final AnswerService answerService;
    private final MemberService memberService;

    @PreAuthorize("isAuthenticated()") // 로그인한 사용자만 접근 가능
    @PostMapping("/modify/{id}")  // POST 요청(폼 전송 등)을 이 메서드와 연결
    public String modifyAnswer(@PathVariable("id") Long id,  // URL 경로의 {값}을 파라미터로 받음
                               @Valid AnswerDto answerDto, // 폼에 자동 전달할 DTO
                               BindingResult bindingResult,
                               Principal principal) { // 현재 로그인한 사용자 정보

        if(bindingResult.hasErrors()){
            return "/answer/modifyForm";
        }

        Answer answer = answerService.getAnswer(id);

        if(!answer.getAuthor().getUsername().equals(principal.getName())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "수정 권한이 없습니다.");
        }

        answerService.modify(answer, answerDto.getContent());
        return "redirect:/question/" +  answer.getQuestion().getId();
    }






    //@PathVariable 경로 변수
    @PreAuthorize("isAuthenticated()")  // 메서드 실행 전 권한 검사(로그인 여부 등)
    @GetMapping("/modify/{id}")  // GET 요청을 이 메서드와 연결
    public String modify(@PathVariable("id") Long id,  // URL 경로의 {값}을 파라미터로 받음
                         @Valid AnswerDto answerDto,  // DTO의 검증 애노테이션 실행(결과는 BindingResult에 담김)
                         BindingResult bindingResult,
                         Principal principal) {


        Answer answer = answerService.getAnswer(id);

        if(!answer.getAuthor().getUsername().equals(principal.getName())){
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "수정 권한이 없습니다.");
        }

        answerDto.setContent(answer.getContent());

        return "answer/modifyForm";
    }

    @PreAuthorize("isAuthenticated()") // 로그인한 사용자만 접근 가능
    @PostMapping("/create/{id}")  // POST 요청(폼 전송 등)을 이 메서드와 연결
    public String createAnswer(@PathVariable("id") Long id,  // URL 경로의 {값}을 파라미터로 받음
                               @Valid AnswerDto answerDto,  // DTO의 검증 애노테이션 실행(결과는 BindingResult에 담김)
                               BindingResult bindingResult,
                               Principal principal, // 현재 로그인한 사용자 정보(추가)
                               Model model ){
        log.info("=====> id : {}, answerDto : {}", id, answerDto);

        Question question = questionService.getQuestion(id);

        // 답변 작성자 정보 추가를 위해
        Member author = memberService.getMember(principal.getName()); // 현재 로그인한 사용자의 Member 엔티티 조회

        if(bindingResult.hasErrors()){
            model.addAttribute("question", question);
            return "question/detail";
        }

        answerService.createAnswer(question, answerDto, author);

        return "redirect:/question/" + question.getId();
    }



    @PreAuthorize("isAuthenticated()") // 로그인한 사용자만 접근 가능
    @GetMapping("/delete/{id}")  // GET 요청을 이 메서드와 연결
    public String deleteAnswer(@PathVariable("id") Long id, Principal principal) {  // URL 경로의 {값}을 파라미터로 받음
        Answer answer = answerService.getAnswer(id);

        if (!answer.getAuthor().getUsername().equals(principal.getName())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "삭제 권한이 없습니다.");
        }

        answerService.delete(answer);

        return "redirect:/question/" + answer.getQuestion().getId();
    }
}