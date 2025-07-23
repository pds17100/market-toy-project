package toyproject.market.backend.admin.dto.item;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;
import toyproject.market.backend.dto.item.ItemRequestDto;

import java.util.List;

@Data
@NoArgsConstructor
public class ItemRegisterRequestDto {
    private ItemRequestDto itemRequestDto;
    private List<Long> categoryIds;

}
