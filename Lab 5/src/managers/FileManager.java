package managers;

import interfaces.IFileManager;
import interfaces.IDataParser;
import models.Person;
import utils.XmlPersonParser;
import exceptions.ParserException;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashSet;
import java.util.Scanner;

public class FileManager implements IFileManager {
    private String fileName;
    private IDataParser<Person> parser;

    public FileManager(String fileName) {
        this.fileName = fileName;
        this.parser = new XmlPersonParser();
    }

    @Override
    public LinkedHashSet<Person> load() {
        LinkedHashSet<Person> collection = new LinkedHashSet<>();

        try (Scanner scanner = new Scanner(new File(fileName), "UTF-8")) {
            StringBuilder xml = new StringBuilder();
            while (scanner.hasNextLine()) {
                xml.append(scanner.nextLine()).append("\n");
            }

            String[] persons = xml.toString().split("</person>");

            for (String personXml : persons) {
                if (personXml.contains("<id>")) {
                    try {
                        Person person = parser.fromXml(personXml);
                        collection.add(person);
                    } catch (ParserException e) {
                        System.out.println("Ошибка при чтении человека: " + e.getMessage());
                    }
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден. Будет создана новая коллекция.");
        }
        return collection;
    }

    @Override
    public void save(LinkedHashSet<Person> collection) throws IOException {
        try (OutputStreamWriter writer = new OutputStreamWriter(
                new FileOutputStream(fileName), StandardCharsets.UTF_8)) {

            writer.write("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
            writer.write("<persons>\n");

            for (Person person : collection) {
                writer.write(parser.toXml(person));
            }

            writer.write("</persons>");
        }
    }
}