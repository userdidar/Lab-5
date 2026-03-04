package commands;

import interfaces.ICollectionManager;
import interfaces.IFileManager;

import java.util.Scanner;

public abstract class Command {
    private String name;
    private String description;
    private int arguments;
    protected ICollectionManager collectionManager;
    protected IFileManager fileManager;

    public Command(String name, String description, int arguments,
                   ICollectionManager collectionManager, IFileManager fileManager) {
        this.name = name;
        this.description = description;
        this.arguments = arguments;
        this.collectionManager = collectionManager;
        this.fileManager = fileManager;
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public int getArguments() { return arguments; }

    // ЭТОТ МЕТОД ДОЛЖЕН БЫТЬ ТАКИМ
    public abstract void execute(String arg, Scanner scanner);

    @Override
    public String toString() {
        return String.format("%s - %s", name, description);
    }
}