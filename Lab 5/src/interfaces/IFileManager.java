package interfaces;// interfaces.IFileManager.java
import java.io.IOException;
import java.util.LinkedHashSet;
import models.Person;


public interface IFileManager {
    LinkedHashSet<Person> load();
    void save(LinkedHashSet<Person> collection) throws IOException;
}