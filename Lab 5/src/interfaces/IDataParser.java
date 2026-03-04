package interfaces;

import exceptions.ParserException;
import models.Person;

public interface IDataParser<T> {
    T fromXml(String xml) throws ParserException;
    String toXml(T object);
}