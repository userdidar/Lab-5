package commands;

import interfaces.ICollectionManager;
import interfaces.IFileManager;

import java.util.Scanner;

public class AverageOfHeightCommand extends Command {

    public AverageOfHeightCommand(ICollectionManager collectionManager, IFileManager fileManager) {
        super("average_of_height", "среднее значение роста", 0, collectionManager, fileManager);
    }

    @Override
    public void execute(String arg, Scanner scanner) {
        if (collectionManager.getCollection().isEmpty()) {
            System.out.println("Коллекция пуста");
            return;
        }

        double average = collectionManager.getAverageHeight();
        System.out.printf("Средний рост: %.2f%n", average);
    }
}