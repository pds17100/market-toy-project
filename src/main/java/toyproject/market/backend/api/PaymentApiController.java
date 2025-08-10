package toyproject.market.backend.api;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import toyproject.market.backend.dto.payment.PaymentVerificationRequestDto;
import toyproject.market.backend.dto.payment.PaymentVerificationResponseDto;
import toyproject.market.backend.service.PaymentService;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentApiController {

    private final PaymentService paymentService;


    @PostMapping("/verify")
    public ResponseEntity<PaymentVerificationResponseDto> verifyPayment(
            @RequestBody PaymentVerificationRequestDto request) {
        try {
            PaymentVerificationResponseDto response = paymentService.verifyPayment(request);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(PaymentVerificationResponseDto.failure(e.getMessage()));
        }
    }



}
