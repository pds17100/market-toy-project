package toyproject.market.backend.api;

import io.portone.sdk.server.PortOneClient;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import toyproject.market.backend.dto.payment.*;
import toyproject.market.backend.service.PaymentService;
import toyproject.market.backend.service.SessionService;

@Slf4j
@RestController
@RequestMapping("/api/payment")
@RequiredArgsConstructor
public class PaymentApiController {

    private final PaymentService paymentService;
    private final SessionService sessionService;

    /**
     * 결제 준비 - 주문번호 생성 및 결제 정보 반환
     */
    @Operation(summary = "결제 준비", description = "장바구니 상품 결제를 준비합니다.")
    @PostMapping("/prepare")
    public ResponseEntity<PaymentPrepareResponseDto> preparePayment(
            HttpServletRequest request,
            @RequestBody PaymentPrepareRequestDto paymentRequest) {

        String email = sessionService.getUserFromSession(request);
        if (email == null) {
            return ResponseEntity.status(401).build();
        }

        try {
            PaymentPrepareResponseDto response = paymentService.preparePayment(email, paymentRequest);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException | IllegalStateException e) {
            log.error("결제 준비 실패: {}", e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * 결제 검증 및 주문 완료
     */
    @Operation(summary = "결제 검증", description = "PortOne 결제를 검증하고 주문을 생성합니다.")
    @PostMapping("/verify")
    public ResponseEntity<PaymentVerifyResponseDto> verifyPayment(
            HttpServletRequest request,
            @RequestBody PaymentVerifyRequestDto verifyRequest) {

        String email = sessionService.getUserFromSession(request);
        if (email == null) {
            return ResponseEntity.status(401).build();
        }

        try {
            PaymentVerifyResponseDto response = paymentService.verifyAndCompletePayment(email, verifyRequest);

            if (response.isSuccess()) {
                return ResponseEntity.ok(response);
            } else {
                return ResponseEntity.badRequest().body(response);
            }
        } catch (Exception e) {
            log.error("결제 검증 실패: {}", e.getMessage(), e);
            return ResponseEntity.status(500)
                    .body(new PaymentVerifyResponseDto(false, "결제 검증 중 오류가 발생했습니다."));
        }
    }



}
