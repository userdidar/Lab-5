package validators;

import exceptions.ValidationException;
import interfaces.IValidator;
import models.Location;

// validators.LocationValidator.java
public class LocationValidator implements IValidator<Location> {
    @Override
    public void validate(Location location) throws ValidationException {
        if (location == null) return; // models.Location is optional

        if (location.getY() == null) {
            throw new ValidationException("models.Location Y cannot be null");
        }

        if (location.getZ() == null) {
            throw new ValidationException("models.Location Z cannot be null");
        }
    }
}