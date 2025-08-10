package toyproject.market.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
@AllArgsConstructor
public class ResponseDto<T> {

    private String rsltDesc;

    private String rsltCd;

    private T data;

}
