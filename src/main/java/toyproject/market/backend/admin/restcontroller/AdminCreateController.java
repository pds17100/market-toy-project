package toyproject.market.backend.admin.restcontroller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import toyproject.market.backend.admin.dto.AdminCreateDto;
import toyproject.market.backend.service.MemberService;

@RestController
@RequestMapping("/admin/new")
@RequiredArgsConstructor
public class AdminCreateController {

    private final MemberService memberService;

    /**
     *  admin 계정 생성
     * */
    @Operation(summary = "amdin 계정 생성", description = "admin 계정 생성 입니다.")
    @PostMapping
    public ResponseEntity<String> createAdmin(@RequestBody AdminCreateDto adminCreateDto) {
        memberService.admin_join(adminCreateDto);
        return ResponseEntity.ok("Admin 계정 생성 완료");
    }
}
