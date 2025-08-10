package toyproject.market.backend.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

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

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime orderDate;

    @Enumerated(EnumType.STRING)
    private OrderStatus status; // 주문 상태: CREATED, PAID, CANCELLED 등

    @Column(unique = true)
    private String merchantUid; // 아임포트 고유 주문번호 (프론트에서 생성됨)

    @OneToOne(mappedBy = "order", cascade = CascadeType.ALL)
    private Payment payment;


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
        order.merchantUid = generateMerchantUid();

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

    private static String generateMerchantUid() {
        return "ORDER_" + System.currentTimeMillis() + "_" +
                UUID.randomUUID().toString().substring(0, 8);
    }

    public void confirmOrder() {
        this.status = OrderStatus.PAID;
    }

    public void cancelOrder() {
        this.status = OrderStatus.CANCELLED;
    }

    /**
     *  맞는지 모름
     */
    public void setPayment(Payment payment) {
        this.payment = payment;
        payment.setOrder(this);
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





}
