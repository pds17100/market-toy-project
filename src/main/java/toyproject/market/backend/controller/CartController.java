package toyproject.market.backend.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import toyproject.market.backend.domain.CartItem;
import toyproject.market.backend.dto.cartItem.CartItemResponseDto;
import toyproject.market.backend.service.CartService;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/cart")
public class CartController {

    private final CartService cartService;

    /**
     *  장바구니 조회
     */
    @GetMapping
    public List<CartItemResponseDto> getCartItems(String email) {
        return cartService.getCartItems(email);
    }


}
