package commands;

import interfaces.ICollectionManager;
import interfaces.IFileManager;
import models.Person;
import utils.PersonInputHelper;

import java.util.Optional;
import java.util.Scanner;

public class UpdateCommand extends Command {

    public UpdateCommand(ICollectionManager collectionManager, IFileManager fileManager) {
        super("update", "обновить по ID", 1, collectionManager, fileManager);
    }

    @Override
    public void execute(String arg, Scanner scanner) {
        try {
            int id = Integer.parseInt(arg.trim());
            Optional<Person> existingPerson = collectionManager.getById(id);

            if (existingPerson.isEmpty()) {
                System.out.println("Человек с ID " + id + " не найден");
                return;
            }

            System.out.println("Изменяем человека с ID " + id);
            System.out.println("Текущие данные: " + existingPerson.get());
            System.out.println("---");

            PersonInputHelper helper = new PersonInputHelper();
            Person p = helper.readPerson(scanner, "=== Введите новые данные человека ===");

            if (p != null && collectionManager.update(id, p)) {
                System.out.println("Человек с ID " + id + " успешно обновлен");
            }
        } catch (NumberFormatException e) {
            System.out.println("Неверный формат ID");
        }
    }
}