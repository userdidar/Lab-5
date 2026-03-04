package validators;

import exceptions.ValidationException;
import interfaces.IValidator;
import models.Coordinates;
import models.Country;
import models.Person;

// validators.PersonValidator.java
public class PersonValidator implements IValidator<Person> {
    @Override
    public void validate(Person person) throws ValidationException {
        if (person == null) {
            throw new ValidationException("models.Person cannot be null");
        }

        validateName(person.getName());
        validateHeight(person.getHeight());
        validateNationality(person.getNationality());
        validateCoordinates(person.getCoordinates());
    }

    private void validateName(String name) throws ValidationException {
        if (name == null || name.trim().isEmpty()) {
            throw new ValidationException("Name cannot be empty");
        }
    }

    private void validateHeight(int height) throws ValidationException {
        if (height <= 0) {
            throw new ValidationException("Height must be > 0");
        }
    }

    private void validateNationality(Country nationality) throws ValidationException {
        if (nationality == null) {
            throw new ValidationException("Nationality cannot be null");
        }
    }

    private void validateCoordinates(Coordinates coordinates) throws ValidationException {
        if (coordinates == null) {
            throw new ValidationException("models.Coordinates cannot be null");
        }
        // models.Coordinates validator will handle its own validation
    }
}