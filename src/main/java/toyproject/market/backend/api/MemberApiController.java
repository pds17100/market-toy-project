package toyproject.market.backend.api;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import toyproject.market.backend.domain.Member;
import toyproject.market.backend.domain.Role;
import toyproject.market.backend.dto.member.MemberRequestDto;
import toyproject.market.backend.dto.member.MemberResponseDto;
import toyproject.market.backend.dto.member.MemberUpdateRequestDto;
import toyproject.market.backend.login.SessionConst;
import toyproject.market.backend.service.MemberService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
@Slf4j
@RequestMapping("/api/members")
public class MemberApiController {

    private final MemberService memberService;
    private final RedisTemplate<String, Object> redisTemplate;

    /**
     *  회원가입 api
     */
    @PostMapping("/new")
    public ResponseEntity<?> saveMember(@RequestBody @Valid MemberRequestDto memberRequestDto) {
        try {
            MemberResponseDto response = memberService.join(memberRequestDto);
            return ResponseEntity.ok(response);

/*            Long memberId = memberService.join(memberRequestDto);
            MemberResponseDto memberResponseDto = new MemberResponseDto(
                    memberId, memberRequestDto.getName(),
                    memberRequestDto.getAddress(),
                    memberRequestDto.getEmail(),
                    memberRequestDto.getPhone(),
                    Role.USER);

            return ResponseEntity.ok(memberResponseDto);    //성공 시 회원정보 반환*/
        } catch (IllegalStateException e) {
            log.info("회원 가입 실패", e.getMessage());
            return ResponseEntity.badRequest().body("회원 가입 실패" + e.getMessage());
        }

    }


/*    *//**
     * 이메일로 회원찾기
     *//*
*//*    @GetMapping("/{email}")
    public ResponseEntity<String> findEmail(@PathVariable("email") String email) {
        memberService.findEmail(email);
        return ResponseEntity.ok("회원이 있습니다.");
    }*//*


    *//**
     * 회원정보 수정
     *//*
    @PutMapping("/update")
    public ResponseEntity<MemberResponseDto> updateMemberInfo(
            @RequestBody @Valid MemberUpdateRequestDto requestDto,
            @CookieValue(name = SessionConst.SESSION_ID, required = false) String sessionId) {

        if (sessionId == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "로그인이 필요합니다.");
        }

        String email = (String) redisTemplate.opsForValue().get(sessionId);

        if (email == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "세션이 만료되었거나 유효하지 않습니다.");
        }

        MemberResponseDto member = memberService.update(email, requestDto);

        return ResponseEntity.ok(member);
    }



    *//**
     *  회원목록 조회
     *//*
    @GetMapping("/getMembers")
    public List<MemberResponseDto> getMembers() {

        List<Member> findMembers = memberService.findAll();
        List<MemberResponseDto> members = findMembers.stream()
                .map(m -> new MemberResponseDto(m.getId(), m.getName(), m.getAddress(), m.getEmail(), m.getPhone(), m.getRole()))
                .collect(Collectors.toList());
        return members;
    }*/

}


