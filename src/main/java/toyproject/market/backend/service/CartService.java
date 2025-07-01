package toyproject.market.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import toyproject.market.backend.domain.*;
import toyproject.market.backend.dto.cartItem.CartItemRequestDto;
import toyproject.market.backend.dto.cartItem.CartItemResponseDto;
import toyproject.market.backend.repository.CartItemRepository;
import toyproject.market.backend.repository.CartRepository;
import toyproject.market.backend.repository.ItemRepository;
import toyproject.market.backend.repository.MemberRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final MemberRepository memberRepository;
    private final ItemRepository itemRepository;


    /**
     * 카트에 상품 추가
     */
    @Transactional
    public void addItemToCart(String email, Long itemId, int quantity) {
        Member member = memberRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("해당 사용자를 찾을 수 없습니다."));

        Cart cart = cartRepository.findByMember(member)
                .orElseGet(() -> {
                    Cart newCart = new Cart(member);
                    return cartRepository.save(newCart);
                });

        Item item = itemRepository.findById(itemId)
                .orElseThrow(() -> new IllegalArgumentException("상품을 찾을 수 없습니다."));

        Optional<CartItem> existingItem = cart.getCartItems().stream()
                .filter(ci -> ci.getItem().getId().equals(item.getId()))
                .findFirst();

        if (existingItem.isPresent()) {
            CartItem cartItem = existingItem.get();
            cartItem.increaseQuantity(quantity);
        } else {
            CartItem cartItem = new CartItem(cart, item, quantity);
            cart.getCartItems().add(cartItem);
        }
    }




    /**
     * 장바구니 조회
     */
    public List<CartItemResponseDto> getCartItems(String email) {
        Member member = memberRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("회원을 찾을 수 없습니다."));

        Cart cart = cartRepository.findByMember(member)
                .orElseThrow(() -> new IllegalArgumentException("장바구니가 없습니다."));

/*        return cart.getCartItems().stream()
                .map(ci -> new CartItemResponseDto(
                        ci.getId(),
                        ci.getItem().getId(),
                        ci.getItem().getName(),
                        ci.getItem().getPrice(),
                        ci.getQuantity()
                )).collect(Collectors.toList());*/

        return cart.getCartItems().stream()
                .map(ci -> {
                    Item item = ci.getItem();
                    Discount discount = item.getDiscount();
                    boolean active = discount != null && discount.isActive();
                    int discountedPrice = active ? discount.getDiscountedPrice(item.getPrice()) : item.getPrice();

                    return new CartItemResponseDto(
                            ci.getId(),
                            ci.getItem().getId(),
                            ci.getItem().getName(),
                            ci.getItem().getPrice(),
                            discountedPrice,
                            active,
                            ci.getQuantity(),
                            item.getImageUrl()
                    );
                }).collect(Collectors.toList());

    }




}
