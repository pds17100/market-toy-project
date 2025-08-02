package toyproject.market.backend.api;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import toyproject.market.backend.domain.Member;
import toyproject.market.backend.dto.cart.AddCartItemRequestDto;
import toyproject.market.backend.dto.cartItem.CartItemResponseDto;
import toyproject.market.backend.login.SessionConst;
import toyproject.market.backend.service.CartService;
import toyproject.market.backend.service.MemberService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/cart")
public class CartApiController {

    private final CartService cartService;
    private final MemberService memberService;

    /**
     *  장바구니의 상품 조회
     */
    @Operation(summary = "장바구니 상품 조회", description = "장바구니 상품 조회 입니다.")
    @GetMapping
    public ResponseEntity<List<CartItemResponseDto>> getCartItems(HttpServletRequest request) {
        String sessionId = getSessionIdFromCookie(request);
        if (sessionId == null) {
            return ResponseEntity.status(401).build();
        }

        String email = memberService.findEmailBySessionId(sessionId);
        List<CartItemResponseDto> cartItems = cartService.getCartItems(email);
        return ResponseEntity.ok(cartItems);
    }

    /**
     *  장바구니에 상품 담기
     */
    @Operation(summary = "장바구니에 상품 담기", description = "장바구니에 상품 담기 입니다.")
    @PostMapping
    public ResponseEntity<String> addToCart(@RequestBody AddCartItemRequestDto dto, HttpServletRequest request) {

        String sessionId = getSessionIdFromCookie(request);

        if (sessionId == null) {
            return ResponseEntity.status(401).body("로그인이 필요합니다.");
        }

        String email = memberService.findEmailBySessionId(sessionId);
        if (email == null) {
            return ResponseEntity.status(401).body("세션이 유효하지 않습니다. 다시 로그인 해주세요.");
        }

        cartService.addItemToCart(email, dto.getItemId(), dto.getQuantity());
        return ResponseEntity.ok("상품이 장바구니에 추가되었습니다.");
    }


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
