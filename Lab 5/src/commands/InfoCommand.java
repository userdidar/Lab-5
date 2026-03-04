package commands;

import interfaces.ICollectionManager;
import interfaces.IFileManager;

import java.util.Scanner;

public class InfoCommand extends Command {

    public InfoCommand(ICollectionManager collectionManager, IFileManager fileManager) {
        super("info", "информация о коллекции", 0, collectionManager, fileManager);
    }

    @Override
    public void execute(String arg, Scanner scanner) {
        System.out.println(collectionManager.getInfo());
    }
}