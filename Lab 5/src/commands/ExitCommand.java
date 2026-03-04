package commands;

import interfaces.ICollectionManager;
import interfaces.IFileManager;

import java.util.Scanner;

public class ExitCommand extends Command {

    public ExitCommand(ICollectionManager collectionManager, IFileManager fileManager) {
        super("exit", "завершить программу", 0, collectionManager, fileManager);
    }

    @Override
    public void execute(String arg, Scanner scanner) {
        System.out.println("Завершение программы...");
        System.out.println("До свидания!");
        System.exit(0);
    }
}