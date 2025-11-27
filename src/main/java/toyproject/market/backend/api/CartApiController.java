package toyproject.market.backend.api;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import toyproject.market.backend.domain.Member;
import toyproject.market.backend.dto.cart.AddCartItemRequestDto;
import toyproject.market.backend.dto.cart.CartResponseDto;
import toyproject.market.backend.dto.cartItem.CartItemResponseDto;
import toyproject.market.backend.login.SessionConst;
import toyproject.market.backend.repository.MemberRepository;
import toyproject.market.backend.service.CartService;
import toyproject.market.backend.service.MemberService;
import toyproject.market.backend.service.SessionService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/cart")
public class CartApiController {

    private final CartService cartService;
    private final MemberService memberService;
    private final SessionService sessionService;

    /**
     * 장바구니의 상품 조회
     */
    @Operation(summary = "장바구니 상품 조회", description = "장바구니 상품 조회 입니다.")
    @GetMapping
    public ResponseEntity<List<CartItemResponseDto>> getCartItems(HttpServletRequest request) {

        String email = sessionService.getUserFromSession(request);

        if (email == null) {
            return ResponseEntity.status(401).build();
        }

        List<CartItemResponseDto> cartItems = cartService.getCartItems(email);
        return ResponseEntity.ok(cartItems);
    }

    /**
     *  장바구니에 상품 담기
     */
    @Operation(summary = "장바구니에 상품 담기", description = "장바구니에 상품 담기 입니다.")
    @PostMapping
    public ResponseEntity<CartResponseDto> addToCart(@RequestBody AddCartItemRequestDto dto, HttpServletRequest request) {

        String sessionId = sessionService.getSessionId(request);

        if (sessionId == null) {
            return ResponseEntity.ok(new CartResponseDto("로그인이 필요합니다.", "401"));
//            return ResponseEntity.status(401).body("로그인이 필요합니다.");
        }

        String email = sessionService.getUserFromSession(request);
        if (email == null) {
            return ResponseEntity.ok(new CartResponseDto("세션이 유효하지 않습니다. 다시 로그인 해주세요.", "401"));
//            return ResponseEntity.status(401).body("세션이 유효하지 않습니다. 다시 로그인 해주세요.");
        }

        cartService.addItemToCart(email, dto.getItemId(), dto.getQuantity());
        CartResponseDto response = new CartResponseDto("상품이 장바구니에 추가되었습니다.", "200");
        return ResponseEntity.ok(response);
//        return ResponseEntity.ok("상품이 장바구니에 추가되었습니다.");

    }

    /**
     * 장바구니 상품 삭제
     */
    @Operation(summary = "장바구니에 상품 삭제", description = "장바구니에 상품 삭제 입니다.")
    @DeleteMapping("/{cartItemId}")
    public ResponseEntity<CartResponseDto> removeItemFromCart(@PathVariable("cartItemId") Long cartItemId, HttpServletRequest request) {

        String email = sessionService.getUserFromSession(request);
        if (email == null) {
            return ResponseEntity.ok(new CartResponseDto("유효하지 않은 사용자입니다.", "400"));
        }

        try {
            cartService.removeItemFromCart(email, cartItemId);
            CartResponseDto response = new CartResponseDto("상품이 장바구니에서 삭제되었습니다.", "200");
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.ok(new CartResponseDto(e.getMessage(), "400"));
        }


    }



}
