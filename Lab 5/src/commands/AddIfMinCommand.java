package commands;

import interfaces.ICollectionManager;
import interfaces.IFileManager;
import models.Person;
import utils.PersonInputHelper;

import java.util.Optional;
import java.util.Scanner;

public class AddIfMinCommand extends Command {

    public AddIfMinCommand(ICollectionManager collectionManager, IFileManager fileManager) {
        super("add_if_min", "добавить элемент, если он меньше минимального", 0, collectionManager, fileManager);
    }

    @Override
    public void execute(String arg, Scanner scanner) {
        Optional<Person> minPerson = collectionManager.getMin();
        PersonInputHelper helper = new PersonInputHelper();

        if (minPerson.isEmpty()) {
            System.out.println("Коллекция пуста. Элемент будет добавлен.");
            Person p = helper.readPerson(scanner, "=== Добавление нового человека ===");
            if (p != null) {
                Person added = collectionManager.add(p);
                System.out.println("Добавлен человек с ID: " + added.getId());
            }
            return;
        }

        System.out.println("Минимальный элемент в коллекции (ID=" + minPerson.get().getId() +
                ", рост=" + minPerson.get().getHeight() + ")");

        Person p = helper.readPerson(scanner, "=== Добавление нового человека (add_if_min) ===");
        if (p != null) {
            if (p.compareTo(minPerson.get()) < 0) {
                Person added = collectionManager.add(p);
                System.out.println("Элемент добавлен с ID: " + added.getId());
            } else {
                System.out.println("Элемент не добавлен: он не меньше минимального");
            }
        }
    }
}