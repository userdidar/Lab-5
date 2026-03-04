import interfaces.*;
import managers.*;
import models.Person;
import java.util.LinkedHashSet;

public class Main {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Ошибка: Укажите имя файла!");
            System.out.println("Пример: java Main data.xml");
            return;
        }

        String fileName = args[0];

        // Создаем зависимости
        IFileManager fileManager = new FileManager(fileName);
        ICollectionManager collectionManager = new CollectionManager();
        IScriptManager scriptManager = new ScriptManager();

        // Загружаем коллекцию
        LinkedHashSet<Person> loadedCollection = fileManager.load();
        collectionManager.setCollection(loadedCollection);
        System.out.println("Загружено элементов: " + collectionManager.getCollection().size());

        // Создаем фабрику команд
        CommandFactory commandFactory = new CommandFactory(collectionManager, fileManager, scriptManager);

        // Запускаем обработчик
        CommandHandler handler = new CommandHandler(commandFactory);
        handler.start();
    }
}