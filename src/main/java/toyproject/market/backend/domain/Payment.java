package toyproject.market.backend.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import toyproject.market.backend.dto.payment.PaymentInfoResponse;

import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor
@Table(name = "payment")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "payment_id")
    private Long id;

    @Column(nullable = false)
    private String impUid;//결제 고유 번호

    @Column(nullable = false, unique = true)
    private String merchantUid; //주문번호

    private int amount;

    private String payMethod;   //카카오

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime paidAt;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id")
    @JsonIgnore
    private Order order;

    public static Payment create(Order order, PaymentInfoResponse dto) {
        Payment payment = new Payment();
        payment.order = order;
        payment.impUid = dto.getImpUid();
        payment.merchantUid = dto.getMerchantUid();
        payment.amount = dto.getAmount();
        payment.payMethod = dto.getPayMethod();
        payment.paidAt = dto.getPaidAt() != null ? dto.getPaidAt() : LocalDateTime.now();

        return payment;
    }


    public void setOrder(Order order) {
        this.order = order;
    }


}
