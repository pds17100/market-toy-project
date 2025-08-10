package toyproject.market.backend.api;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import toyproject.market.backend.domain.Order;
import toyproject.market.backend.dto.ResponseDto;
import toyproject.market.backend.dto.order.OrderResponseDto;
import toyproject.market.backend.service.OrderService;
import toyproject.market.backend.service.SessionService;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/orders")
public class OrderApiController {

    private final OrderService orderService;
    private final SessionService sessionService;

    /**
     * 장바구니 기반 주문 생성
     */
    @Operation(summary = "장바구니 기반 주문", description = "장바구니 기반 주문 입니다.")
    @PostMapping
    public ResponseEntity<ResponseDto<OrderResponseDto>> createOrder(HttpServletRequest request) {

        if (!sessionService.isLoggedIn(request)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new ResponseDto<>("로그인이 필요합니다.", "401", null));
        }

        String email = sessionService.getUserFromSession(request);
        String sessionId = sessionService.getSessionId(request);

        try {
            Order order = orderService.orderCartItems(sessionId);
            OrderResponseDto orderResponseDto = new OrderResponseDto(order);
            return ResponseEntity.ok(new ResponseDto<>("주문 성공", "200", orderResponseDto));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(new ResponseDto<>("주문 실패", "400 : " + e.getMessage(), null));
        }

    }




}
