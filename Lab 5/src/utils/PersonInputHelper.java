package utils;

import models.*;

import java.util.Scanner;

public class PersonInputHelper {

    public Person readPerson(Scanner scanner, String prompt) {
        try {
            System.out.println(prompt);

            // Имя
            String name;
            do {
                System.out.print("Имя: ");
                name = scanner.nextLine().trim();
                if (name.isEmpty()) System.out.println("Имя не может быть пустым");
            } while (name.isEmpty());

            // Координата X
            long x;
            do {
                try {
                    System.out.print("Координата X (целое число): ");
                    x = Long.parseLong(scanner.nextLine().trim());
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Введите число");
                }
            } while (true);

            // Координата Y
            int y;
            do {
                try {
                    System.out.print("Координата Y (целое число ≤ 44): ");
                    y = Integer.parseInt(scanner.nextLine().trim());
                    if (y > 44) {
                        System.out.println("Y должен быть ≤ 44");
                    } else {
                        break;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Введите число");
                }
            } while (true);

            Coordinates coords = new Coordinates(x, y);

            // Рост
            int height;
            do {
                try {
                    System.out.print("Рост (целое число > 0): ");
                    height = Integer.parseInt(scanner.nextLine().trim());
                    if (height <= 0) {
                        System.out.println("Рост должен быть > 0");
                    } else {
                        break;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Введите число");
                }
            } while (true);

            // Цвет глаз
            System.out.println("Доступные цвета: GREEN, RED, YELLOW, WHITE");
            System.out.print("Цвет глаз (Enter - пропустить): ");
            String eyeStr = scanner.nextLine().trim();
            Color eyeColor = null;
            if (!eyeStr.isEmpty()) {
                try {
                    eyeColor = Color.valueOf(eyeStr.toUpperCase());
                } catch (IllegalArgumentException e) {
                    System.out.println("Неверный цвет, будет null");
                }
            }

            // Цвет волос
            System.out.println("Доступные цвета: GREEN, RED, YELLOW, WHITE");
            System.out.print("Цвет волос (Enter - пропустить): ");
            String hairStr = scanner.nextLine().trim();
            Color hairColor = null;
            if (!hairStr.isEmpty()) {
                try {
                    hairColor = Color.valueOf(hairStr.toUpperCase());
                } catch (IllegalArgumentException e) {
                    System.out.println("Неверный цвет, будет null");
                }
            }

            // Национальность
            Country nationality = null;
            System.out.println("Доступные страны: RUSSIA, FRANCE, ITALY, SOUTH_KOREA");
            do {
                try {
                    System.out.print("Национальность: ");
                    String countryStr = scanner.nextLine().trim().toUpperCase();
                    nationality = Country.valueOf(countryStr);
                    break;
                } catch (IllegalArgumentException e) {
                    System.out.println("Неверная страна");
                }
            } while (true);

            // Локация
            Location location = null;
            System.out.print("Добавить локацию? (y/n): ");
            String ans = scanner.nextLine().trim().toLowerCase();
            if (ans.equals("y") || ans.equals("yes")) {
                float locX;
                do {
                    try {
                        System.out.print("Локация X (дробное число): ");
                        locX = Float.parseFloat(scanner.nextLine().trim());
                        break;
                    } catch (NumberFormatException e) {
                        System.out.println("Введите число");
                    }
                } while (true);

                Double locY;
                do {
                    try {
                        System.out.print("Локация Y (дробное число, обязательно): ");
                        String yStr = scanner.nextLine().trim();
                        if (yStr.isEmpty()) {
                            System.out.println("Y не может быть пустым");
                            continue;
                        }
                        locY = Double.parseDouble(yStr);
                        break;
                    } catch (NumberFormatException e) {
                        System.out.println("Введите число");
                    }
                } while (true);

                Long locZ;
                do {
                    try {
                        System.out.print("Локация Z (целое число, обязательно): ");
                        String zStr = scanner.nextLine().trim();
                        if (zStr.isEmpty()) {
                            System.out.println("Z не может быть пустым");
                            continue;
                        }
                        locZ = Long.parseLong(zStr);
                        break;
                    } catch (NumberFormatException e) {
                        System.out.println("Введите число");
                    }
                } while (true);

                location = new Location(locX, locY, locZ);
            }

            return new Person(name, coords, height, eyeColor, hairColor, nationality, location);

        } catch (Exception e) {
            System.out.println("Ошибка ввода: " + e.getMessage());
            return null;
        }
    }
}