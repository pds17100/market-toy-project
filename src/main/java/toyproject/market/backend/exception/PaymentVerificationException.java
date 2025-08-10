package toyproject.market.backend.exception;


public class PaymentVerificationException extends RuntimeException {

    public PaymentVerificationException(String message) {
        super(message);
    }

    public PaymentVerificationException(String message, Throwable cause) {
        super(message, cause);
    }

    // 특정 에러 타입별 정적 팩토리 메서드들
    public static PaymentVerificationException paymentNotCompleted() {
        return new PaymentVerificationException("결제가 완료되지 않았습니다.");
    }

    public static PaymentVerificationException amountMismatch(int expected, int actual) {
        return new PaymentVerificationException(
                String.format("결제 금액이 일치하지 않습니다. 예상: %d원, 실제: %d원", expected, actual)
        );
    }

    public static PaymentVerificationException merchantUidMismatch(String expected, String actual) {
        return new PaymentVerificationException(
                String.format("주문번호가 일치하지 않습니다. 예상: %s, 실제: %s", expected, actual)
        );
    }

    public static PaymentVerificationException duplicatePayment(String impUid) {
        return new PaymentVerificationException(
                String.format("이미 처리된 결제입니다. (imp_uid: %s)", impUid)
        );
    }

    public static PaymentVerificationException portOneApiError(String message) {
        return new PaymentVerificationException(
                "포트원 API 호출 중 오류가 발생했습니다: " + message
        );
    }

}
