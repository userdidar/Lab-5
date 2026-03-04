package managers;

import commands.*;
import interfaces.*;

import java.util.HashMap;
import java.util.Map;

public class CommandFactory {
    private Map<String, Command> commands = new HashMap<>();
    private ICollectionManager collectionManager;
    private IFileManager fileManager;
    private IScriptManager scriptManager;

    public CommandFactory(ICollectionManager collectionManager,
                          IFileManager fileManager,
                          IScriptManager scriptManager) {
        this.collectionManager = collectionManager;
        this.fileManager = fileManager;
        this.scriptManager = scriptManager;
        initializeCommands();
    }

    private void initializeCommands() {
        registerCommand("help", new HelpCommand(collectionManager, fileManager));
        registerCommand("info", new InfoCommand(collectionManager, fileManager));
        registerCommand("show", new ShowCommand(collectionManager, fileManager));
        registerCommand("add", new AddCommand(collectionManager, fileManager));
        registerCommand("update", new UpdateCommand(collectionManager, fileManager));
        registerCommand("remove_by_id", new RemoveByIdCommand(collectionManager, fileManager));
        registerCommand("clear", new ClearCommand(collectionManager, fileManager));
        registerCommand("save", new SaveCommand(collectionManager, fileManager));
        registerCommand("execute_script", new ExecuteScriptCommand(collectionManager, fileManager, scriptManager));
        registerCommand("exit", new ExitCommand(collectionManager, fileManager));
        registerCommand("add_if_max", new AddIfMaxCommand(collectionManager, fileManager));
        registerCommand("add_if_min", new AddIfMinCommand(collectionManager, fileManager));
        registerCommand("remove_greater", new RemoveGreaterCommand(collectionManager, fileManager));
        registerCommand("average_of_height", new AverageOfHeightCommand(collectionManager, fileManager));
        registerCommand("group_counting_by_id", new GroupCountingByIdCommand(collectionManager, fileManager));
        registerCommand("print_descending", new PrintDescendingCommand(collectionManager, fileManager));
    }

    public void registerCommand(String name, Command command) {
        commands.put(name.toLowerCase(), command);
    }

    public Command getCommand(String name) {
        return commands.get(name.toLowerCase());
    }

    public Map<String, Command> getAllCommands() {
        return new HashMap<>(commands);
    }
}