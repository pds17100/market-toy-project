package toyproject.market.backend.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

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

    @Column(unique = true)
    private String impUid;//결제 고유 번호 (결제완료 후 PortOne이 발급)

    @Column(nullable = false, unique = true)
    private String merchantUid; //주문번호

    @Column(nullable = false)
    private int amount; //결제 금액

    private String payMethod;   //카카오(결제수단)

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private PaymentStatus status; // PENDING, PAID, FAILED, CANCELLED

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime paidAt;   //결제 완료 일시

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime createdAt;    //생성 일시

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id")
    @JsonIgnore
    private Order order;

    public Payment(String impUid, String merchantUid, int amount, String payMethod, PaymentStatus status, LocalDateTime paidAt, LocalDateTime createdAt, Order order) {
        this.impUid = impUid;
        this.merchantUid = merchantUid;
        this.amount = amount;
        this.payMethod = payMethod;
        this.status = status;
        this.paidAt = paidAt;
        this.createdAt = createdAt;
        this.order = order;
    }

    /**
     * 주문 연결
     */
    public void setOrder(Order order) {
        this.order = order;
    }


    // ===== 정적 팩토리 메서드 =====

    /**
     * 결제 준비 상태로 생성
     */
    public static Payment createPrepare(String merchantUid, int amount) {
        Payment payment = new Payment();
        payment.merchantUid = merchantUid;
        payment.amount = amount;
        payment.status = PaymentStatus.PENDING;
        payment.createdAt = LocalDateTime.now();
        return payment;
    }


    // ===== 비즈니스 로직 메서드 =====

    /**
     * 결제 완료 처리 (impUid, payMethod 업데이트)
     */
    public void complete(String impUid, String payMethod) {
        if (this.status == PaymentStatus.PAID) {
            throw new IllegalStateException("이미 결제가 완료된 상태입니다.");
        }
        if (this.status == PaymentStatus.CANCELLED) {
            throw new IllegalStateException("취소된 결제는 완료 처리할 수 없습니다.");
        }
        this.impUid = impUid;
        this.payMethod = payMethod;
        this.status = PaymentStatus.PAID;
        this.paidAt = LocalDateTime.now();
    }

    /**
     * 결제 실패 처리
     */
    public void fail(String reason) {
        if (this.status == PaymentStatus.CANCELLED) {
            throw new IllegalStateException("취소된 결제는 실패 처리할 수 없습니다.");
        }
        this.status = PaymentStatus.FAILED;
    }


    /**
     * 결제 취소 처리
     */
    public void cancel(String reason) {
        if (this.status != PaymentStatus.PAID) {
            throw new IllegalStateException("결제 완료 상태만 취소할 수 있습니다. 현재 상태: " + this.status);
        }
        this.status = PaymentStatus.CANCELLED;
    }



    // ===== JPA 라이프사이클 콜백 =====

    @PrePersist
    protected void onCreate() {
        if (this.createdAt == null) {
            this.createdAt = LocalDateTime.now();
        }
        if (this.status == null) {
            this.status = PaymentStatus.PENDING;
        }
    }


    // ===== 조회 메서드 =====

    /**
     * 결제 완료 여부 확인
     */
    public boolean isPaid() {
        return this.status == PaymentStatus.PAID;
    }

    /**
     * 취소 가능 여부 확인
     */
    public boolean isCancellable() {
        return this.status == PaymentStatus.PAID;
    }

    /**
     * 상태를 문자열로 반환
     */
    public String getStatusString() {
        return this.status.name();
    }




}
