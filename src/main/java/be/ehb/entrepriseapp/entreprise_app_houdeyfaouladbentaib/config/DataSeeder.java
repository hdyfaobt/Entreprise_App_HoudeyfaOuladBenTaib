package be.ehb.entrepriseapp.entreprise_app_houdeyfaouladbentaib.config;

import be.ehb.entrepriseapp.entreprise_app_houdeyfaouladbentaib.model.Event;
import be.ehb.entrepriseapp.entreprise_app_houdeyfaouladbentaib.model.Location;
import be.ehb.entrepriseapp.entreprise_app_houdeyfaouladbentaib.repository.EventRepository;
import be.ehb.entrepriseapp.entreprise_app_houdeyfaouladbentaib.repository.LocationRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;

/**
 * Seeds the in-memory database with some locations and events
 * so the prototype has data to show on startup.
 */
@Configuration
public class DataSeeder {

    @Bean
    public CommandLineRunner seedDatabase(LocationRepository locationRepository,
                                          EventRepository eventRepository) {
        return args -> {
            if (locationRepository.count() > 0) {
                return;
            }

            Location buurthuis = locationRepository.save(
                    new Location("Buurthuis De Brug", "Wayezstraat 56, 1070 Anderlecht", 80));
            Location sporthal = locationRepository.save(
                    new Location("Sporthal Het Veer", "Bergensesteenweg 168, 1070 Anderlecht", 250));
            Location parkzaal = locationRepository.save(
                    new Location("Parkzaal Astrid", "Astridpark 1, 1070 Anderlecht", 120));
            Location campusKaai = locationRepository.save(
                    new Location("Campus Kaai", "Nijverheidskaai 170, 1070 Anderlecht", 300));

            // --- 13 past events ---
            eventRepository.save(new Event(LocalDateTime.now().minusDays(90).withHour(10).withMinute(0),
                    "Kledinginzameling winter", "Inzameling van warme winterkledij voor gezinnen in nood.",
                    "Eigen beheer", "kledij@ngo-anderlecht.be", buurthuis));
            eventRepository.save(new Event(LocalDateTime.now().minusDays(75).withHour(18).withMinute(30),
                    "Soepbedeling Zuidplein", "Wekelijkse soepbedeling voor dak- en thuislozen.",
                    "Eigen beheer", "soep@ngo-anderlecht.be", parkzaal));
            eventRepository.save(new Event(LocalDateTime.now().minusDays(60).withHour(14).withMinute(0),
                    "Huiswerkbegeleiding", "Gratis huiswerkbegeleiding voor kinderen uit de buurt.",
                    "Partner: VZW Leerhulp", "info@leerhulp.be", buurthuis));
            eventRepository.save(new Event(LocalDateTime.now().minusDays(50).withHour(9).withMinute(30),
                    "Buurtontbijt lente", "Gezellig ontbijt om buren samen te brengen.",
                    "Eigen beheer", "ontbijt@ngo-anderlecht.be", parkzaal));
            eventRepository.save(new Event(LocalDateTime.now().minusDays(40).withHour(13).withMinute(0),
                    "Sportdag voor jongeren", "Sportieve namiddag met voetbal, basket en dans.",
                    "Partner: Sport Anderlecht", "jeugd@sportanderlecht.be", sporthal));
            eventRepository.save(new Event(LocalDateTime.now().minusDays(30).withHour(19).withMinute(0),
                    "Infoavond budgetbeheer", "Tips en begeleiding rond budgetteren en schulden.",
                    "Partner: Budget In Zicht", "contact@budgetinzicht.be", campusKaai));
            eventRepository.save(new Event(LocalDateTime.now().minusDays(22).withHour(10).withMinute(0),
                    "Voedselbedeling april", "Maandelijkse bedeling van voedselpakketten.",
                    "Eigen beheer", "voedsel@ngo-anderlecht.be", buurthuis));
            eventRepository.save(new Event(LocalDateTime.now().minusDays(18).withHour(15).withMinute(0),
                    "Taalcafé Nederlands", "Nederlands oefenen in een ontspannen sfeer.",
                    "Partner: Huis van het Nederlands", "taalcafe@hvn.be", campusKaai));
            eventRepository.save(new Event(LocalDateTime.now().minusDays(12).withHour(11).withMinute(0),
                    "Repair Café", "Breng kapotte spullen mee en herstel ze samen met vrijwilligers.",
                    "Eigen beheer", "repair@ngo-anderlecht.be", buurthuis));
            eventRepository.save(new Event(LocalDateTime.now().minusDays(8).withHour(14).withMinute(0),
                    "Buurttuin workshop", "Workshop moestuinieren voor beginners.",
                    "Partner: Groene Buurt VZW", "tuin@groenebuurt.be", parkzaal));
            eventRepository.save(new Event(LocalDateTime.now().minusDays(5).withHour(19).withMinute(30),
                    "Film & debat", "Vertoning van een sociale documentaire gevolgd door debat.",
                    "Eigen beheer", "cultuur@ngo-anderlecht.be", campusKaai));
            eventRepository.save(new Event(LocalDateTime.now().minusDays(3).withHour(10).withMinute(0),
                    "Voedselbedeling mei", "Maandelijkse bedeling van voedselpakketten.",
                    "Eigen beheer", "voedsel@ngo-anderlecht.be", buurthuis));
            eventRepository.save(new Event(LocalDateTime.now().minusDays(1).withHour(16).withMinute(0),
                    "Naailessen voor beginners", "Gratis naailessen voor volwassenen.",
                    "Partner: Atelier Anderlechtois", "naaien@atelier.be", buurthuis));

            // --- 12 upcoming events ---
            eventRepository.save(new Event(LocalDateTime.now().plusDays(3).withHour(17).withMinute(30),
                    "Buurtfeest zomer", "Groot buurtfeest met muziek, eten en animatie voor kinderen.",
                    "Eigen beheer", "feest@ngo-anderlecht.be", parkzaal));
            eventRepository.save(new Event(LocalDateTime.now().plusDays(7).withHour(20).withMinute(0),
                    "Benefietconcert", "Concert ten voordele van de winterwerking.",
                    "Partner: Muziekschool Anderlecht", "concert@muziekschool.be", sporthal));
            eventRepository.save(new Event(LocalDateTime.now().plusDays(10).withHour(9).withMinute(0),
                    "Vrijwilligersdag", "Kennismakingsdag voor nieuwe vrijwilligers.",
                    "Eigen beheer", "vrijwilligers@ngo-anderlecht.be", campusKaai));
            eventRepository.save(new Event(LocalDateTime.now().plusDays(14).withHour(14).withMinute(0),
                    "Zomerkamp inschrijving", "Inschrijvingsdag voor het zomerkamp voor kinderen 6-12 jaar.",
                    "Eigen beheer", "kamp@ngo-anderlecht.be", buurthuis));
            eventRepository.save(new Event(LocalDateTime.now().plusDays(18).withHour(19).withMinute(0),
                    "Infoavond huurrechten", "Informatie over huurrechten en bemiddeling met verhuurders.",
                    "Partner: Huurdersbond", "info@huurdersbond.be", campusKaai));
            eventRepository.save(new Event(LocalDateTime.now().plusDays(21).withHour(10).withMinute(0),
                    "Voedselbedeling juni", "Maandelijkse bedeling van voedselpakketten.",
                    "Eigen beheer", "voedsel@ngo-anderlecht.be", buurthuis));
            eventRepository.save(new Event(LocalDateTime.now().plusDays(25).withHour(15).withMinute(0),
                    "Sportdag zomer", "Sportieve dag voor alle leeftijden in het park.",
                    "Partner: Sport Anderlecht", "sport@sportanderlecht.be", sporthal));
            eventRepository.save(new Event(LocalDateTime.now().plusDays(30).withHour(18).withMinute(30),
                    "Barbecue vrijwilligers", "Jaarlijkse barbecue als dank voor onze vrijwilligers.",
                    "Eigen beheer", "vrijwilligers@ngo-anderlecht.be", parkzaal));
            eventRepository.save(new Event(LocalDateTime.now().plusDays(35).withHour(9).withMinute(30),
                    "Taalcafé zomer", "Nederlands oefenen in de zomerse sfeer.",
                    "Partner: Huis van het Nederlands", "taalcafe@hvn.be", campusKaai));
            eventRepository.save(new Event(LocalDateTime.now().plusDays(42).withHour(14).withMinute(0),
                    "Repair Café juli", "Breng kapotte spullen mee en herstel ze samen met vrijwilligers.",
                    "Eigen beheer", "repair@ngo-anderlecht.be", buurthuis));
            eventRepository.save(new Event(LocalDateTime.now().plusDays(50).withHour(20).withMinute(0),
                    "Culturele avond", "Voorstellingen van lokale kunstenaars uit Anderlecht.",
                    "Eigen beheer", "cultuur@ngo-anderlecht.be", sporthal));
            eventRepository.save(new Event(LocalDateTime.now().plusDays(60).withHour(10).withMinute(0),
                    "Voedselbedeling juli", "Maandelijkse bedeling van voedselpakketten.",
                    "Eigen beheer", "voedsel@ngo-anderlecht.be", buurthuis));
        };
    }
}
