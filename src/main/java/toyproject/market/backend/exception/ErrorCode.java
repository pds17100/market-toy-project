package toyproject.market.backend.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum ErrorCode {

    //MEMBER
    EMAIL_DUPLICATE(HttpStatus.BAD_REQUEST, "M001", "중복된 이메일이 존재합니다."),
    MEMBER_NOT_FOUND(HttpStatus.NOT_FOUND, "M002", "회원을 찾을 수 없습니다."),

    //LOGIN
    LOGIN_REQUIRED(HttpStatus.UNAUTHORIZED, "L001", "로그인이 필요합니다."),
    INVALID_PASSWORD(HttpStatus.UNAUTHORIZED, "L002", "비밀번호가 일치하지 않습니다."),
    LOGIN_FAIL(HttpStatus.UNAUTHORIZED, "L003", "로그인에 실패하였습니다."),

    //COMMON
    INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "C001", "서버 내부 오류가 발생했습니다.")

    ;

    private final HttpStatus status;
    private final String code;
    private final String message;

}
