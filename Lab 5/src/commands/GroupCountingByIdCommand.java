package commands;

import interfaces.ICollectionManager;
import interfaces.IFileManager;
import models.Person;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class GroupCountingByIdCommand extends Command {

    public GroupCountingByIdCommand(ICollectionManager collectionManager, IFileManager fileManager) {
        super("group_counting_by_id", "группировка по ID", 0, collectionManager, fileManager);
    }

    @Override
    public void execute(String arg, Scanner scanner) {
        if (collectionManager.getCollection().isEmpty()) {
            System.out.println("Коллекция пуста");
            return;
        }

        Map<Integer, Integer> groups = new HashMap<>();

        for (Person p : collectionManager.getCollection()) {
            int id = p.getId();
            groups.put(id, groups.getOrDefault(id, 0) + 1);
        }

        System.out.println("\n=== Группировка по ID ===");
        for (Map.Entry<Integer, Integer> entry : groups.entrySet()) {
            System.out.println("ID " + entry.getKey() + ": " + entry.getValue() + " элементов");
        }
    }
}