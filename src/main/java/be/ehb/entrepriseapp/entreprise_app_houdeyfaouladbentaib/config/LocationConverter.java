package be.ehb.entrepriseapp.entreprise_app_houdeyfaouladbentaib.config;

import be.ehb.entrepriseapp.entreprise_app_houdeyfaouladbentaib.model.Location;
import be.ehb.entrepriseapp.entreprise_app_houdeyfaouladbentaib.repository.LocationRepository;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

/**
 * Converts the location id submitted by the form (as a String)
 * into a Location entity for binding on the Event.
 */
@Component
public class LocationConverter implements Converter<String, Location> {

    private final LocationRepository locationRepository;

    public LocationConverter(LocationRepository locationRepository) {
        this.locationRepository = locationRepository;
    }

    @Override
    public Location convert(String id) {
        if (id.isBlank()) {
            return null;
        }
        return locationRepository.findById(Long.valueOf(id)).orElse(null);
    }
}
