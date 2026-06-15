package be.ehb.entrepriseapp.entreprise_app_houdeyfaouladbentaib.repository;

import be.ehb.entrepriseapp.entreprise_app_houdeyfaouladbentaib.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface EventRepository extends JpaRepository<Event, Long> {

    // 10 most recent past events
    List<Event> findTop10ByDateTimeBeforeOrderByDateTimeDesc(LocalDateTime now);

    // 10 next upcoming events
    List<Event> findTop10ByDateTimeAfterOrderByDateTimeAsc(LocalDateTime now);
}
