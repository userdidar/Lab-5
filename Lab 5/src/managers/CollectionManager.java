package managers;// managers.CollectionManager.java
import interfaces.ICollectionManager;
import models.Person;

import java.time.LocalDateTime;
import java.util.LinkedHashSet;
import java.util.Optional;

public class CollectionManager implements ICollectionManager {
    private LocalDateTime initDate;
    private LinkedHashSet<Person> collection;
    private int nextId = 1;

    public CollectionManager() {
        this.collection = new LinkedHashSet<>();
        this.initDate = LocalDateTime.now();
    }

    @Override
    public Person add(Person person) {
        person.setId(nextId++);
        collection.add(person);
        return person;
    }

    @Override
    public Optional<Person> getById(int id) {
        return collection.stream()
                .filter(p -> p.getId() == id)
                .findFirst();
    }

    @Override
    public boolean update(int id, Person newPerson) {
        Optional<Person> oldPerson = getById(id);
        if (oldPerson.isPresent()) {
            collection.remove(oldPerson.get());
            newPerson.setId(id);
            collection.add(newPerson);
            return true;
        }
        return false;
    }

    @Override
    public boolean removeById(int id) {
        return collection.removeIf(p -> p.getId() == id);
    }

    @Override
    public void clear() {
        collection.clear();
        nextId = 1;
    }

    @Override
    public LinkedHashSet<Person> getCollection() {
        return collection;
    }

    @Override
    public void setCollection(LinkedHashSet<Person> collection) {
        this.collection = collection;
        nextId = collection.stream()
                .mapToInt(Person::getId)
                .max()
                .orElse(0) + 1;
    }

    @Override
    public String getInfo() {
        return "Тип: " + collection.getClass().getSimpleName() +
                "\nДата создания: " + initDate +
                "\nКоличество элементов: " + collection.size() +
                "\nСледующий ID: " + nextId;
    }

    @Override
    public Optional<Person> getMax() {
        return collection.stream().max(Person::compareTo);
    }

    @Override
    public Optional<Person> getMin() {
        return collection.stream().min(Person::compareTo);
    }

    @Override
    public double getAverageHeight() {
        return collection.stream()
                .mapToDouble(Person::getHeight)
                .average()
                .orElse(0.0);
    }

    @Override
    public void printDescending() {
        collection.stream()
                .sorted((p1, p2) -> p2.compareTo(p1))
                .forEach(System.out::println);
    }
}