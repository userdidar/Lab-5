package commands;

import interfaces.ICollectionManager;
import interfaces.IFileManager;

import java.util.Scanner;

public class RemoveByIdCommand extends Command {

    public RemoveByIdCommand(ICollectionManager collectionManager, IFileManager fileManager) {
        super("remove_by_id", "удалить элемент по ID", 1, collectionManager, fileManager);
    }

    @Override
    public void execute(String arg, Scanner scanner) {
        try {
            int id = Integer.parseInt(arg.trim());

            if (collectionManager.removeById(id)) {
                System.out.println("Элемент с ID " + id + " успешно удален");
            } else {
                System.out.println("Элемент с ID " + id + " не найден");
            }
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: ID должен быть целым числом");
        }
    }
}