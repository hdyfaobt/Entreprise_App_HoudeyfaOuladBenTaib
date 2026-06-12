package be.ehb.entrepriseapp.entreprise_app_houdeyfaouladbentaib.repository;

import be.ehb.entrepriseapp.entreprise_app_houdeyfaouladbentaib.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EventRepository extends JpaRepository<Event, Long> {

    List<Event> findTop10ByOrderByDateTimeDesc();
}
