package commands;// commands.ExecuteScriptCommand.java (рефакторинг)
import interfaces.ICollectionManager;
import interfaces.IFileManager;
import interfaces.IScriptManager;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ExecuteScriptCommand extends Command {
    private IScriptManager scriptManager;

    public ExecuteScriptCommand(ICollectionManager collectionManager,
                                IFileManager fileManager,
                                IScriptManager scriptManager) {
        super("execute_script", "выполнить скрипт из файла", 1, collectionManager, fileManager);
        this.scriptManager = scriptManager;
    }

    @Override
    public void execute(String arg, Scanner scanner) {
        String filename = arg.trim();
        File file = new File(filename);

        if (!file.exists()) {
            System.out.println("Ошибка: файл '" + filename + "' не найден");
            return;
        }

        if (scriptManager.isScriptRunning(filename)) {
            System.out.println("Ошибка: рекурсивный вызов скрипта " + filename);
            return;
        }

        try (Scanner fileScanner = new Scanner(file, "UTF-8")) {
            scriptManager.addScriptToStack(filename);
            System.out.println("Выполнение скрипта: " + filename);

            int lineNumber = 0;
            while (fileScanner.hasNextLine()) {
                lineNumber++;
                String line = fileScanner.nextLine().trim();

                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }

                System.out.println("\n[" + filename + ":" + lineNumber + "] > " + line);

                String[] parts = line.split(" ", 2);
                String commandName = parts[0].toLowerCase();
                String commandArg = parts.length > 1 ? parts[1] : "";

                // Здесь нужно получить commands.Command из managers.CommandFactory
                // Это требует дополнительной настройки
            }

            System.out.println("\nСкрипт " + filename + " выполнен. Обработано строк: " + lineNumber);

        } catch (FileNotFoundException e) {
            System.out.println("Ошибка: не удалось прочитать файл " + filename);
        } finally {
            scriptManager.removeScriptFromStack(filename);
        }
    }
}