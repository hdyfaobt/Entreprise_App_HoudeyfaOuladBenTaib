package be.ehb.entrepriseapp.entreprise_app_houdeyfaouladbentaib.controller;

import be.ehb.entrepriseapp.entreprise_app_houdeyfaouladbentaib.model.Event;
import be.ehb.entrepriseapp.entreprise_app_houdeyfaouladbentaib.repository.EventRepository;
import be.ehb.entrepriseapp.entreprise_app_houdeyfaouladbentaib.repository.LocationRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Controller
public class EventController {

    private final EventRepository eventRepository;
    private final LocationRepository locationRepository;

    public EventController(EventRepository eventRepository, LocationRepository locationRepository) {
        this.eventRepository = eventRepository;
        this.locationRepository = locationRepository;
    }

    /** Index: the ten latest events, split into upcoming and past (collapsible). */
    @GetMapping("/")
    public String index(Model model) {
        List<Event> latest = eventRepository.findTop10ByOrderByDateTimeDesc();
        LocalDateTime now = LocalDateTime.now();
        model.addAttribute("upcomingEvents",
                latest.stream().filter(e -> !e.getDateTime().isBefore(now)).toList());
        model.addAttribute("pastEvents",
                latest.stream().filter(e -> e.getDateTime().isBefore(now)).toList());
        return "index";
    }

    /** New: empty form for a new event. */
    @GetMapping("/events/new")
    public String newEvent(Model model) {
        model.addAttribute("event", new Event());
        model.addAttribute("locations", locationRepository.findAll());
        return "new";
    }

    /** New: validate and save; back to index if valid, otherwise show the form again. */
    @PostMapping("/events/new")
    public String createEvent(@Valid @ModelAttribute("event") Event event,
                              BindingResult bindingResult,
                              Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("locations", locationRepository.findAll());
            return "new";
        }
        eventRepository.save(event);
        return "redirect:/";
    }

    /** Details: all data of one event. */
    @GetMapping("/events/{id}")
    public String details(@PathVariable Long id, Model model) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Evenement niet gevonden"));
        model.addAttribute("event", event);
        return "details";
    }
}
