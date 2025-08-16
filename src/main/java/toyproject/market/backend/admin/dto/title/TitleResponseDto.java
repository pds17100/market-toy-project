package toyproject.market.backend.admin.dto.title;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TitleResponseDto {

    private Long titleId;
    private String titleImageUrl;
    private String titleText;

}
