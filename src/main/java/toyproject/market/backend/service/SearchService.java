package toyproject.market.backend.service;


import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import toyproject.market.backend.domain.Item;
import toyproject.market.backend.dto.item.ItemResponseDto;
import toyproject.market.backend.repository.ItemRepository;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SearchService {

    private final ItemRepository itemRepository;

    public Page<ItemResponseDto> searchItemsByKeyword(String keyword, Pageable pageable) {

        if (keyword == null || keyword.trim().isEmpty()) {
            throw new IllegalArgumentException("검색 키워드는 필수입니다.");
        }

        String trimmedKeyword = keyword.trim();
        Page<Item> items = itemRepository.findByNameContainingIgnoreCase(trimmedKeyword, pageable);
        return items.map(ItemResponseDto::new);
    }

}
