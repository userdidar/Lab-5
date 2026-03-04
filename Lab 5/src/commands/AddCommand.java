package commands;// commands.AddCommand.java (рефакторинг)
import exceptions.ValidationException;
import interfaces.ICollectionManager;
import interfaces.IFileManager;
import models.Person;
import utils.PersonInputHelper;
import validators.PersonValidator;

import java.util.Scanner;

public class AddCommand extends Command {
    private PersonInputHelper inputHelper;

    public AddCommand(ICollectionManager collectionManager, IFileManager fileManager) {
        super("add", "добавить человека", 0, collectionManager, fileManager);
        this.inputHelper = new PersonInputHelper();
    }

    @Override
    public void execute(String arg, Scanner scanner) {
        Person p = inputHelper.readPerson(scanner, "=== Добавление нового человека ===");
        if (p != null) {
            try {

                PersonValidator validator = new PersonValidator();
                validator.validate(p);

                Person added = collectionManager.add(p);
                System.out.println("Добавлен человек с ID: " + added.getId());
            } catch (ValidationException e) {
                System.out.println("Ошибка валидации: " + e.getMessage());
            }
        }
    }
}