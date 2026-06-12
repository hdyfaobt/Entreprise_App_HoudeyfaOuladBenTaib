package be.ehb.entrepriseapp.entreprise_app_houdeyfaouladbentaib.config;

import be.ehb.entrepriseapp.entreprise_app_houdeyfaouladbentaib.model.Location;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

/**
 * Converts a Location entity back to its id (as String),
 * so the form keeps the selected location when it is redisplayed.
 */
@Component
public class LocationToStringConverter implements Converter<Location, String> {

    @Override
    public String convert(Location location) {
        return location.getId() == null ? "" : location.getId().toString();
    }
}
