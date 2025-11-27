package toyproject.market.backend.admin.init;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.annotation.Profile;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import toyproject.market.backend.domain.Title;
import toyproject.market.backend.repository.TitleRepository;

@Component
@RequiredArgsConstructor
@Profile("docker")
public class InitTitle {

    private final TitleRepository titleRepository;

    @EventListener(ApplicationReadyEvent.class)
    @Transactional
    public void initTitles() {

        if (titleRepository.count() > 0) {
            return;
        }

        Title title1 = new Title("title1");
        title1.setImageUrl("/title/title1.webp");
        titleRepository.save(title1);

        Title title2 = new Title("title2");
        title2.setImageUrl("/title/title2.webp");
        titleRepository.save(title2);

        Title title3 = new Title("title3");
        title3.setImageUrl("/title/title3.webp");
        titleRepository.save(title3);

        Title title4 = new Title("title4");
        title4.setImageUrl("/title/title4.webp");
        titleRepository.save(title4);

        Title title5 = new Title("title5");
        title5.setImageUrl("/title/title5.webp");
        titleRepository.save(title5);

        Title title6 = new Title("title6");
        title6.setImageUrl("/title/title6.webp");
        titleRepository.save(title6);
    }

}
