package validators;

import exceptions.ValidationException;
import interfaces.IValidator;
import models.Coordinates;

// validators.CoordinatesValidator.java
public class CoordinatesValidator implements IValidator<Coordinates> {
    private static final int MAX_Y = 44;

    @Override
    public void validate(Coordinates coordinates) throws ValidationException {
        if (coordinates == null) {
            throw new ValidationException("models.Coordinates cannot be null");
        }

        if (coordinates.getY() > MAX_Y) {
            throw new ValidationException("Y coordinate must be ≤ " + MAX_Y);
        }
    }
}