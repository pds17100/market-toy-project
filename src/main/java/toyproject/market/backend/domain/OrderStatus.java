package toyproject.market.backend.domain;

public enum OrderStatus {
    CREATED,    //주문 생성
    PAID,       //결제 완료
    CANCELLED   //주문 취소

/*    PENDING_PAYMENT,  // 결제 대기 (주문 생성 직후)
    PAYMENT_COMPLETED,// 결제 완료
    PREPARING,        // 상품 준비중
    SHIPPING,         // 배송중
    DELIVERED,        // 배송 완료
    CANCELLED,        // 주문 취소
    REFUNDED         // 환불 완료*/

}
