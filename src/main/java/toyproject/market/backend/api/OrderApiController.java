package toyproject.market.backend.api;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import toyproject.market.backend.dto.order.OrderResponseDto;
import toyproject.market.backend.login.SessionConst;
import toyproject.market.backend.service.ItemService;
import toyproject.market.backend.service.MemberService;
import toyproject.market.backend.service.OrderService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/orders")
public class OrderApiController {

    private final MemberService memberService;
    private final OrderService orderService;
    private final ItemService itemService;

    /**
     * 장바구니 기반 주문 생성
     */
    @Operation(summary = "장바구니 기반 주문", description = "장바구니 기반 주문 입니다.")
    @PostMapping
    public ResponseEntity<String> createOrder(
            @CookieValue(value = SessionConst.SESSION_ID, required = false) String sessionId) {

        if (sessionId == null) {
            return ResponseEntity.status(401).body("로그인이 필요합니다.");
        }

        try {
            orderService.orderCartItems(sessionId);
            return ResponseEntity.ok("주문이 완료되었습니다.");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body("주문실패: " + e.getMessage());
        }

    }

    /**
     * 주문 조회
     */



}
