package toyproject.market.backend.api;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import toyproject.market.backend.dto.payment.PaymentCompleteRequestDto;
import toyproject.market.backend.login.SessionConst;
import toyproject.market.backend.service.MemberService;
import toyproject.market.backend.service.PaymentService;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentApiController {

    private final PaymentService paymentService;
    private final MemberService memberService;

    @PostMapping("/complete")
    public ResponseEntity<String> completePayment(@RequestBody PaymentCompleteRequestDto dto) {
        try {
            paymentService.completePayment(dto.getImpUid(), dto.getMerchantUid());
            return ResponseEntity.ok("결제가 완료되었습니다.");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("결제 실패: " + e.getMessage());
        }
    }

    /**
     *  장바구니 기반 결제
     */
/*    @PostMapping("/complete")
    public ResponseEntity<String> completePayment(@RequestBody PaymentCompleteRequestDto dto, HttpServletRequest request) {
        String sessionId = getSessionIdFromCookie(request);
        if (sessionId == null) return ResponseEntity.status(401).body("로그인이 필요합니다");

        String email = memberService.findEmailBySessionId(sessionId);
        try {
            paymentService.completeCartPayment(dto.getImpUid(), dto.getMerchantUid(), email);
            return ResponseEntity.ok("결제가 완료되었습니다.");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("결제 실패: " + e.getMessage());
        }
    }*/


    private String getSessionIdFromCookie(HttpServletRequest request) {
        if (request.getCookies() != null) {
            for (Cookie cookie : request.getCookies()) {
                if (cookie.getName().equals(SessionConst.SESSION_ID)) {
                    return cookie.getValue();
                }
            }
        }
        return null;
    }


}
