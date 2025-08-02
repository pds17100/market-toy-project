package toyproject.market.backend.admin.restcontroller;


import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import toyproject.market.backend.dto.member.MemberRequestDto;
import toyproject.market.backend.dto.member.MemberResponseDto;
import toyproject.market.backend.service.MemberService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/admin/members")
public class AdminMemberController {

    private final MemberService memberService;

    /**
     *  모든 멤버 조회
     */
    @Operation(summary = "admin에서 모든 회원 조회", description = "admin에서 모든 회원 조회 입니다.")
    @GetMapping
    public List<MemberResponseDto> findMembers() {
        return memberService.findAllMemberDtos();
    }

    /**
     *  id값으로 한명의 회원 조회
     */
    @GetMapping("/{id}")
    public MemberResponseDto findMember(@PathVariable("id") Long id) {
        return memberService.findMember(id);
    }

    /**
     * 멤버 생성
     */
    @Operation(summary = "admin에서 회원 가입", description = "admin에서 회원 가입 합니다.")
    @PostMapping
    public ResponseEntity<MemberResponseDto> createMember(@RequestBody MemberRequestDto memberRequestDto) {

        MemberResponseDto response = memberService.join(memberRequestDto);
        return ResponseEntity.ok(response);

/*        Long id = memberService.join(memberRequestDto);
        MemberResponseDto response = new MemberResponseDto(
                id,
                memberRequestDto.getName(),
                memberRequestDto.getAddress(),
                memberRequestDto.getEmail(),
                memberRequestDto.getPhone(),
                Role.USER);
        return ResponseEntity.ok(response);*/

    }

    /**
     *  멤버 삭제
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMember(@PathVariable("id") Long id) {
        memberService.deleteMember(id);
        return ResponseEntity.noContent().build();
    }

}
