package toyproject.market.backend.api;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import toyproject.market.backend.dto.ResponseDto;
import toyproject.market.backend.dto.auth.AuthResponseDto;
import toyproject.market.backend.service.SessionService;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthApiController {

    private final SessionService sessionService;

    @Operation(summary = "로그인 확인용", description = "로그인 중인지 아닌지 확인할 수 있습니다.")
    @GetMapping("/check")
    public ResponseEntity<ResponseDto<AuthResponseDto>> checkLoginStatus(HttpServletRequest request) {
        boolean isLoggedIn = sessionService.isLoggedIn(request);
        if (isLoggedIn) {
            String email = sessionService.getUserFromSession(request);
            AuthResponseDto authResponseDto = new AuthResponseDto(isLoggedIn, email);
            return ResponseEntity.ok(new ResponseDto<>("로그인된 사용자입니다.", "200", authResponseDto));
        } else {
            return ResponseEntity.ok(new ResponseDto<>("로그인이 필요합니다.", "200", new AuthResponseDto(isLoggedIn)));
        }

    }


}
