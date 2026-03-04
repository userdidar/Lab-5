package commands;

import interfaces.ICollectionManager;
import interfaces.IFileManager;

import java.util.Scanner;

public class ClearCommand extends Command {

    public ClearCommand(ICollectionManager collectionManager, IFileManager fileManager) {
        super("clear", "очистить коллекцию", 0, collectionManager, fileManager);
    }

    @Override
    public void execute(String arg, Scanner scanner) {
        System.out.print("Вы уверены, что хотите очистить коллекцию? (y/n): ");
        String answer = scanner.nextLine().trim().toLowerCase();

        if (answer.equals("y") || answer.equals("yes")) {
            collectionManager.clear();
            System.out.println("Коллекция очищена");
        } else {
            System.out.println("Операция отменена");
        }
    }
}