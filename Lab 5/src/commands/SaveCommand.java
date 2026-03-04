package commands;

import interfaces.ICollectionManager;
import interfaces.IFileManager;

import java.io.IOException;
import java.util.Scanner;

public class SaveCommand extends Command {

    public SaveCommand(ICollectionManager collectionManager, IFileManager fileManager) {
        super("save", "сохранить коллекцию в файл", 0, collectionManager, fileManager);
    }

    @Override
    public void execute(String arg, Scanner scanner) {
        try {
            fileManager.save(collectionManager.getCollection());
            System.out.println("Коллекция успешно сохранена в файл");
        } catch (IOException e) {
            System.out.println("Ошибка при сохранении файла: " + e.getMessage());
        }
    }
}