package toyproject.market.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import toyproject.market.backend.domain.Item;
import toyproject.market.backend.domain.Member;
import toyproject.market.backend.domain.Order;
import toyproject.market.backend.domain.OrderItem;
import toyproject.market.backend.repository.ItemRepository;
import toyproject.market.backend.repository.MemberRepository;
import toyproject.market.backend.repository.OrderRepository;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class OrderService {

    private final OrderRepository orderRepository;
    private final MemberRepository memberRepository;
    private final ItemRepository itemRepository;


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



}
