package commands;

import interfaces.ICollectionManager;
import interfaces.IFileManager;
import models.Person;
import utils.PersonInputHelper;

import java.util.Scanner;

public class RemoveGreaterCommand extends Command {

    public RemoveGreaterCommand(ICollectionManager collectionManager, IFileManager fileManager) {
        super("remove_greater", "удалить элементы, превышающие заданный", 0, collectionManager, fileManager);
    }

    @Override
    public void execute(String arg, Scanner scanner) {
        if (collectionManager.getCollection().isEmpty()) {
            System.out.println("Коллекция пуста");
            return;
        }

        System.out.println("Введите элемент для сравнения:");
        PersonInputHelper helper = new PersonInputHelper();
        Person p = helper.readPerson(scanner, "=== Ввод эталонного элемента ===");

        if (p == null) {
            System.out.println("Ошибка создания элемента");
            return;
        }

        int initialSize = collectionManager.getCollection().size();

        // Создаем копию для итерации
        Object[] persons = collectionManager.getCollection().toArray();
        for (Object obj : persons) {
            Person person = (Person) obj;
            if (person.compareTo(p) > 0) {
                collectionManager.removeById(person.getId());
            }
        }

        int removedCount = initialSize - collectionManager.getCollection().size();
        System.out.println("Удалено элементов: " + removedCount);
    }
}