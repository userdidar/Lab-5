package commands;

import interfaces.ICollectionManager;
import interfaces.IFileManager;
import models.Person;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PrintDescendingCommand extends Command {

    public PrintDescendingCommand(ICollectionManager collectionManager, IFileManager fileManager) {
        super("print_descending", "вывести элементы в порядке убывания", 0, collectionManager, fileManager);
    }

    @Override
    public void execute(String arg, Scanner scanner) {
        if (collectionManager.getCollection().isEmpty()) {
            System.out.println("Коллекция пуста");
            return;
        }

        List<Person> sorted = new ArrayList<>(collectionManager.getCollection());
        sorted.sort((p1, p2) -> p2.compareTo(p1)); // Убывание

        System.out.println("\n=== Элементы в порядке убывания ===");
        for (Person p : sorted) {
            System.out.println(p);
        }
    }
}