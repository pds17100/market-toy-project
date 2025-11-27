package toyproject.market.backend.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import toyproject.market.backend.dto.member.MemberRequestDto;
import toyproject.market.backend.service.MemberService;

@Controller
@RequiredArgsConstructor
@Slf4j
public class MemberController {

    private final MemberService memberService;

    @GetMapping("/members/new")
    public String createForm(@ModelAttribute("memberRequestDto") MemberRequestDto memberRequestDto) {
        return "members/createMemberForm";
    }

    @PostMapping("/members/new")
    public String create(@Valid @ModelAttribute("memberRequestDto") MemberRequestDto memberRequestDto, BindingResult result) {
        if (result.hasErrors()) {
            log.info("회원 가입 에러!!");
            return "members/createMemberForm";
        }

        try {
            memberService.join(memberRequestDto);
        } catch (IllegalStateException e) {
            log.info("회원 가입 실패");
            result.reject("emailDuplicate", "이미 존재 하는 이메일 입니다.");
            return "members/createMemberForm";
        }

        log.info("회원 가입 성공!!");
        return "redirect:/";
    }
}
