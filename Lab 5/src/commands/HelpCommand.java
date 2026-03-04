package commands;

import interfaces.ICollectionManager;
import interfaces.IFileManager;

import java.util.Scanner;

public class HelpCommand extends Command {

    public HelpCommand(ICollectionManager collectionManager, IFileManager fileManager) {
        super("help", "показать справку", 0, collectionManager, fileManager);
    }

    @Override
    public void execute(String arg, Scanner scanner) {
        System.out.println("\n=== Доступные команды ===");
        System.out.println("help                  - показать справку");
        System.out.println("info                  - информация о коллекции");
        System.out.println("show                  - показать все элементы");
        System.out.println("add                   - добавить новый элемент");
        System.out.println("update <id>           - обновить элемент по ID");
        System.out.println("remove_by_id <id>     - удалить элемент по ID");
        System.out.println("clear                 - очистить коллекцию");
        System.out.println("save                  - сохранить в файл");
        System.out.println("execute_script <file> - выполнить скрипт");
        System.out.println("exit                  - выход из программы");
        System.out.println("add_if_max            - добавить если больше макс");
        System.out.println("add_if_min            - добавить если меньше мин");
        System.out.println("remove_greater        - удалить большие элементы");
        System.out.println("average_of_height     - средний рост");
        System.out.println("group_counting_by_id  - группировка по ID");
        System.out.println("print_descending      - вывод в порядке убывания");
    }
}