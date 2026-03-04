package utils;// utils.XmlPersonParser.java
import exceptions.ParserException;
import interfaces.IDataParser;
import models.*;

import java.time.ZonedDateTime;

public class XmlPersonParser implements IDataParser<Person> {
    @Override
    public Person fromXml(String xml) throws ParserException {
        try {
            int id = Integer.parseInt(extractTagValue(xml, "id"));
            String name = extractTagValue(xml, "name");

            String coordsXml = extractTagContent(xml, "coordinates");
            long x = Long.parseLong(extractTagValue(coordsXml, "x"));
            int y = Integer.parseInt(extractTagValue(coordsXml, "y"));
            Coordinates coords = new Coordinates(x, y);

            String dateStr = extractTagValue(xml, "creationDate");
            ZonedDateTime date = ZonedDateTime.parse(dateStr);

            int height = Integer.parseInt(extractTagValue(xml, "height"));

            String eyeStr = extractTagValue(xml, "eyeColor");
            Color eyeColor = eyeStr.equals("null") ? null : Color.valueOf(eyeStr);

            String hairStr = extractTagValue(xml, "hairColor");
            Color hairColor = hairStr.equals("null") ? null : Color.valueOf(hairStr);

            Country nationality = Country.valueOf(extractTagValue(xml, "nationality"));

            String locXml = extractTagContent(xml, "location");
            Location location = parseLocation(locXml);

            return new Person(id, name, coords, date, height, eyeColor, hairColor, nationality, location);

        } catch (Exception e) {
            throw new ParserException("Failed to parse person from XML", e);
        }
    }

    @Override
    public String toXml(Person person) {
        StringBuilder xml = new StringBuilder();
        xml.append("  <person>\n");
        xml.append("    <id>").append(person.getId()).append("</id>\n");
        xml.append("    <name>").append(person.getName()).append("</name>\n");
        xml.append("    <coordinates>\n");
        xml.append("      <x>").append(person.getCoordinates().getX()).append("</x>\n");
        xml.append("      <y>").append(person.getCoordinates().getY()).append("</y>\n");
        xml.append("    </coordinates>\n");
        xml.append("    <creationDate>").append(person.getCreationDate()).append("</creationDate>\n");
        xml.append("    <height>").append(person.getHeight()).append("</height>\n");
        xml.append("    <eyeColor>").append(person.getEyeColor() == null ? "null" : person.getEyeColor()).append("</eyeColor>\n");
        xml.append("    <hairColor>").append(person.getHairColor() == null ? "null" : person.getHairColor()).append("</hairColor>\n");
        xml.append("    <nationality>").append(person.getNationality()).append("</nationality>\n");

        if (person.getLocation() != null) {
            xml.append("    <location>\n");
            xml.append("      <x>").append(person.getLocation().getX()).append("</x>\n");
            xml.append("      <y>").append(person.getLocation().getY()).append("</y>\n");
            xml.append("      <z>").append(person.getLocation().getZ()).append("</z>\n");
            xml.append("    </location>\n");
        } else {
            xml.append("    <location></location>\n");
        }

        xml.append("  </person>\n");
        return xml.toString();
    }

    private Location parseLocation(String locXml) {
        if (locXml.trim().isEmpty()) return null;

        float locX = Float.parseFloat(extractTagValue(locXml, "x"));
        Double locY = Double.parseDouble(extractTagValue(locXml, "y"));
        Long locZ = Long.parseLong(extractTagValue(locXml, "z"));
        return new Location(locX, locY, locZ);
    }

    private String extractTagValue(String xml, String tag) {
        String open = "<" + tag + ">";
        String close = "</" + tag + ">";
        int start = xml.indexOf(open);
        if (start == -1) return "";
        start += open.length();
        int end = xml.indexOf(close, start);
        if (end == -1) return "";
        return xml.substring(start, end).trim();
    }

    private String extractTagContent(String xml, String tag) {
        String open = "<" + tag + ">";
        String close = "</" + tag + ">";
        int start = xml.indexOf(open);
        if (start == -1) return "";
        start += open.length();
        int end = xml.indexOf(close, start);
        if (end == -1) return "";
        return xml.substring(start, end).trim();
    }
}