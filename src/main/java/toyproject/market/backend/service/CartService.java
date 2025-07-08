package toyproject.market.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import toyproject.market.backend.domain.*;
import toyproject.market.backend.dto.cartItem.CartItemRequestDto;
import toyproject.market.backend.dto.cartItem.CartItemResponseDto;
import toyproject.market.backend.dto.item.ItemResponseDto;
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
            //Casecade설정으로 자동 저장되어 별도의 save가 필요없음,
            CartItem cartItem = CartItem.create(cart, item, quantity);
        }
    }




    /**
     * 장바구니 조회
     */
    public List<CartItemResponseDto> getCartItems(String email) {
        Member member = memberRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("회원을 찾을 수 없습니다."));

        Cart cart = cartRepository.findWithItemsAndDiscountsByMember(member)
                .orElseThrow(() -> new IllegalArgumentException("장바구니가 없습니다."));

        return cart.getCartItems().stream()
                .map(ci -> {
                    Item item = ci.getItem();
                    Discount discount = item.getDiscount();
                    boolean active = discount != null && discount.isActive();
                    int originalPrice = item.getPrice();
                    int discountedPrice = active ? discount.getDiscountedPrice(originalPrice) : originalPrice;

                    return new CartItemResponseDto(
                            ci.getId(),
                            ci.getQuantity(),
                            new ItemResponseDto(ci.getItem())
                    );
                }).collect(Collectors.toList());

/*        return cart.getCartItems().stream()
                .map(ci -> {
                    Item item = ci.getItem();
                    Discount discount = item.getDiscount();
                    boolean active = discount != null && discount.isActive();
                    int originalPrice = item.getPrice();
                    int discountedPrice = active ? discount.getDiscountedPrice(originalPrice) : originalPrice;

                    return new CartItemResponseDto(
                            ci.getId(),
                            item.getId(),
                            item.getName(),
                            originalPrice,
                            discountedPrice,
                            active,
                            ci.getQuantity(),
                            item.getImageUrl(),
                            item.getExplains()
                    );
                }).collect(Collectors.toList());*/



    }




}
