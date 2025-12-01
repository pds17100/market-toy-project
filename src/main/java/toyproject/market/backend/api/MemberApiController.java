package toyproject.market.backend.api;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import toyproject.market.backend.domain.Member;
import toyproject.market.backend.dto.member.MemberRequestDto;
import toyproject.market.backend.dto.member.MemberResponseDto;
import toyproject.market.backend.dto.member.MemberUpdateRequestDto;
import toyproject.market.backend.exception.BusinessException;
import toyproject.market.backend.exception.ErrorCode;
import toyproject.market.backend.login.SessionConst;
import toyproject.market.backend.service.MemberService;
import toyproject.market.backend.service.SessionService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
@Slf4j
@RequestMapping("/api/members")
public class MemberApiController {

    private final MemberService memberService;
    private final SessionService sessionService;

    /**
     *  회원가입 api
     */
    @Operation(summary = "회원 가입", description = "회원 가입 입니다.")
    @PostMapping("/new")
    public ResponseEntity<MemberResponseDto> saveMember(@RequestBody @Valid MemberRequestDto memberRequestDto) {
            MemberResponseDto response = memberService.join(memberRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }


    /**
     * 회원정보 수정
     */
    @Operation(summary = "회원 정보 수정", description = "회원 정보 수정 입니다. (주소, 전화번호만 수정 가능)")
    @PutMapping("/update")
    public ResponseEntity<MemberResponseDto> updateMemberInfo(
            @RequestBody @Valid MemberUpdateRequestDto requestDto, HttpServletRequest request) {

        String email = sessionService.getAuthenticatedUser(request);

        MemberResponseDto response = memberService.update(email, requestDto);

        return ResponseEntity.ok(response);
    }



    /**
     *  회원목록 조회
     */
    @GetMapping("/getMembers")
    public List<MemberResponseDto> getMembers() {

        List<Member> findMembers = memberService.findAll();
        List<MemberResponseDto> members = findMembers.stream()
                .map(m -> new MemberResponseDto(m.getId(), m.getName(), m.getAddress(), m.getEmail(), m.getPhone(), m.getRole()))
                .collect(Collectors.toList());
        return members;
    }


}


