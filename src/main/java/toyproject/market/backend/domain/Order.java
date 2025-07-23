package toyproject.market.backend.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static jakarta.persistence.FetchType.LAZY;

@Entity
@NoArgsConstructor
@Getter
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_id")
    private Long id;

    @ManyToOne(fetch = LAZY)
    @JoinColumn(name = "member_id")
    private Member member;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    private List<OrderItem> orderItems = new ArrayList<>();

    private LocalDateTime orderDate;

    @Enumerated(EnumType.STRING)
    private OrderStatus status; // 주문 상태: CREATED, PAID, CANCELLED 등

    @Column(unique = true)
    private String merchantUid; // 아임포트 고유 주문번호 (프론트에서 생성됨)


    public Order(Member member) {
        this.member = member;
        this.orderDate = LocalDateTime.now();
        this.status = OrderStatus.CREATED;  //추가
    }


    /**
     * 단일 주문 생성 메서드(결제x)
     */
    public static Order createOrder(Member member, OrderItem... orderItems) {
        Order order = new Order();
        order.member = member;
        order.orderDate = LocalDateTime.now();
        order.status = OrderStatus.CREATED; //추가

        for (OrderItem orderItem : orderItems) {
            order.addOrderItem(orderItem);
        }
        return order;
    }

    /**
     * 장바구니 기반 주문 생성 메서드
     */
    public static Order createOrderFromCart(Member member, List<CartItem> cartItems) {
        Order order = new Order();
        order.member = member;
        order.orderDate = LocalDateTime.now();
        order.status = OrderStatus.CREATED; //추가

        for (CartItem cartItem : cartItems) {
            OrderItem orderItem = OrderItem.createOrderItem(
                    cartItem.getItem(),
                    cartItem.getItem().getEffectivePrice(),
                    cartItem.getQuantity()
            );
            order.addOrderItem(orderItem);
        }
        return order;
    }


    //연관관계 메서드
    public void addOrderItem(OrderItem orderItem) {
        orderItems.add(orderItem);
        orderItem.setOrder(this);
    }


    //연관관계 편의 메서드
    public void setMember(Member member) {
        this.member = member;
        member.getOrders().add(this);
    }

    public void setMerchantUid(String merchantUid) {
        this.merchantUid = merchantUid;
    }


    public int getTotalPrice() {
        return orderItems.stream()
                .mapToInt(OrderItem::getTotalPrice)
                .sum();
    }



    //주문 취소
    public void cancel() {
        if (this.status == OrderStatus.PAID) {
            throw new IllegalStateException("이미 결제 완료된 주문은 취소할 수 없습니다.");
        }
        this.status = OrderStatus.CANCELLED;
        for (OrderItem orderItem : orderItems) {
            Item item = orderItem.getItem();
            item.addStock(orderItem.getQuantity());
        }
    }

    /**
     *  결제 완료 처리
     */
    public void completePayment() {
        if (this.status != OrderStatus.CREATED) {
            throw new IllegalStateException("이미 결제 완료되었거나 취소된 주문입니다.");
        }
        this.status = OrderStatus.PAID;
    }


}
