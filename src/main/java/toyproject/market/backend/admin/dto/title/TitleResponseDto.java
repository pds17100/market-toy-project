package toyproject.market.backend.admin.dto.title;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import toyproject.market.backend.domain.Title;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TitleResponseDto {

    private Long titleId;
    private String titleImageUrl;
    private String titleText;

    public TitleResponseDto(Title title) {
        this.titleId = title.getId();
        this.titleImageUrl = title.getImageUrl();
        this.titleText = title.getText();
    }

}
