package commands;

import interfaces.ICollectionManager;
import interfaces.IFileManager;
import models.Person;

import java.util.Scanner;

public class ShowCommand extends Command {

    public ShowCommand(ICollectionManager collectionManager, IFileManager fileManager) {
        super("show", "показать все элементы", 0, collectionManager, fileManager);
    }

    @Override
    public void execute(String arg, Scanner scanner) {
        if (collectionManager.getCollection().isEmpty()) {
            System.out.println("Коллекция пуста");
            return;
        }

        System.out.println("\n=== Элементы коллекции ===");
        for (Person p : collectionManager.getCollection()) {
            System.out.println(p);
        }
    }
}