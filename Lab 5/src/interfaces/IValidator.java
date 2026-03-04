package interfaces;

import exceptions.ValidationException;
import models.Person;

public interface IValidator<T> {
    void validate(T object) throws ValidationException;
}