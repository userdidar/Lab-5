package interfaces;// interfaces.ICollectionManager.java
import java.util.LinkedHashSet;
import java.util.Optional;
import models.Person;

public interface ICollectionManager {
    Person add(Person person);
    Optional<Person> getById(int id);
    boolean update(int id, Person newPerson);
    boolean removeById(int id);
    void clear();
    LinkedHashSet<Person> getCollection();
    void setCollection(LinkedHashSet<Person> collection);
    String getInfo();
    Optional<Person> getMax();
    Optional<Person> getMin();
    double getAverageHeight();
    void printDescending();
}