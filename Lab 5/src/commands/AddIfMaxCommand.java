package commands;

import interfaces.ICollectionManager;
import interfaces.IFileManager;
import models.Person;
import utils.PersonInputHelper;

import java.util.Optional;
import java.util.Scanner;

public class AddIfMaxCommand extends Command {

    public AddIfMaxCommand(ICollectionManager collectionManager, IFileManager fileManager) {
        super("add_if_max", "добавить элемент, если он больше максимального", 0, collectionManager, fileManager);
    }

    @Override
    public void execute(String arg, Scanner scanner) {
        Optional<Person> maxPerson = collectionManager.getMax();
        PersonInputHelper helper = new PersonInputHelper();

        if (maxPerson.isEmpty()) {
            System.out.println("Коллекция пуста. Элемент будет добавлен.");
            Person p = helper.readPerson(scanner, "=== Добавление нового человека ===");
            if (p != null) {
                Person added = collectionManager.add(p);
                System.out.println("Добавлен человек с ID: " + added.getId());
            }
            return;
        }

        System.out.println("Максимальный элемент в коллекции (ID=" + maxPerson.get().getId() +
                ", рост=" + maxPerson.get().getHeight() + ")");

        Person p = helper.readPerson(scanner, "=== Добавление нового человека (add_if_max) ===");
        if (p != null) {
            if (p.compareTo(maxPerson.get()) > 0) {
                Person added = collectionManager.add(p);
                System.out.println("Элемент добавлен с ID: " + added.getId());
            } else {
                System.out.println("Элемент не добавлен: он не превышает максимальный");
            }
        }
    }
}