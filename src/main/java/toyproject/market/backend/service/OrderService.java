package toyproject.market.backend.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import toyproject.market.backend.domain.*;
import toyproject.market.backend.repository.CartRepository;
import toyproject.market.backend.repository.ItemRepository;
import toyproject.market.backend.repository.MemberRepository;
import toyproject.market.backend.repository.OrderRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class OrderService {

    private final MemberService memberService;
    private final OrderRepository orderRepository;
    private final MemberRepository memberRepository;
    private final ItemRepository itemRepository;
    private final CartRepository cartRepository;


    /**
     *  단일 주문
     */
    @Transactional
    public Long order(String email, Long itemId, int quantity) {
        Member member = memberRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("회원이 존재하지 않습니다."));

        Item item = itemRepository.findById(itemId)
                .orElseThrow(() -> new IllegalArgumentException("상품이 존재하지 않습니다."));

        //수정 필요!! 확인해야함
        int orderPrice = item.getEffectivePrice();

        OrderItem orderItem = OrderItem.createOrderItem(item, orderPrice, quantity);
        Order order = Order.createOrder(member, orderItem);
        orderRepository.save(order);

        return order.getId();
    }

    /**
     *  장바구니 기반 주문
     */
    @Transactional
    public Order orderCartItems(String sessionId) {
        String email = memberService.findEmailBySessionId(sessionId);
        Member member = memberRepository.findByEmail(email)
                .orElseThrow(()-> new IllegalArgumentException("회원을 찾을 수 없습니다."));

        Cart cart = cartRepository.findByMember(member)
                .orElseThrow(()->new IllegalArgumentException("장바구니가 존재하지 않습니다."));

        List<CartItem> cartItems = cart.getCartItems();
        if (cartItems.isEmpty()) {
            throw new IllegalArgumentException("장바구니가 비어 있습니다.");
        }

        Order order = Order.createOrderFromCart(member, cartItems);
        orderRepository.save(order);

/*        cartItems.forEach(item -> item.getItem().removeStock(item.getQuantity()));
        cart.getCartItems().clear();*/

        return order;
    }

    /**
     *  결제 완료 후 주문 확정
     */
    @Transactional
    public void confirmOrder(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("주문을 찾을 수 없습니다."));

        if (order.getStatus() != OrderStatus.CREATED) {
            throw new IllegalArgumentException("결제 대기 중인 주문이 아닙니다.");
        }

        // 재고 차감
        order.getOrderItems().forEach(orderItem ->
                orderItem.getItem().removeStock(orderItem.getQuantity())
        );

        // 장바구니 비우기
        Cart cart = cartRepository.findByMember(order.getMember())
                .orElse(null);
        if (cart != null) {
            cart.getCartItems().clear();
        }

        // 주문 상태 변경
        order.confirmOrder();
    }

    /**
     *  주문 취소
     */
    @Transactional
    public void cancelOrder(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("주문을 찾을 수 없습니다."));

        if (order.getStatus() == OrderStatus.CREATED) {
            order.cancelOrder();
        }
    }


}
