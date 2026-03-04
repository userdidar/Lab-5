package managers;

import commands.Command;

import java.util.*;

public class CommandHandler {
    private CommandFactory commandFactory;
    private Scanner scanner;
    private boolean running = true;

    public CommandHandler(CommandFactory commandFactory) {
        this.commandFactory = commandFactory;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("=== Система управления коллекцией ===");
        System.out.println("Введите 'help' для списка команд");

        while (running) {
            try {
                System.out.print("\n> ");
                String line = scanner.nextLine().trim();

                if (line.isEmpty()) continue;

                String[] parts = line.split(" ", 2);
                String commandName = parts[0].toLowerCase();
                String arg = parts.length > 1 ? parts[1] : "";

                executeCommand(commandName, arg);

            } catch (NoSuchElementException e) {
                break;
            }
        }
    }

    private void executeCommand(String commandName, String arg) {
        Command command = commandFactory.getCommand(commandName);

        if (command == null) {
            System.out.println("Неизвестная команда. Введите 'help'");
            return;
        }

        if (command.getArguments() > 0 && arg.isEmpty()) {
            System.out.println("Ошибка: команда " + commandName + " требует аргумент");
            return;
        }
        if (command.getArguments() == 0 && !arg.isEmpty()) {
            System.out.println("Ошибка: команда " + commandName + " не принимает аргументы");
            return;
        }

        try {
            command.execute(arg, scanner);
        } catch (Exception e) {
            System.err.println("Ошибка при выполнении команды: " + e.getMessage());
            e.printStackTrace();
        }

        if (commandName.equals("exit")) {
            running = false;
        }
    }
}