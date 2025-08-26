package de.hbrs.parkhaus.parser;

public class Parser {

    /**
     * @param text test to parse
     * @return parse String to Integer and return 0 as default value
     */
    public static Integer parseInt(String text) {
        return parse(text, Integer::parseInt, 0);
    }

    /**
     * @param text test to parse
     * @return parse String to Long and return 0 as default value
     */
    public static Long parseLong(String text) {
        return parse(text, Long::parseLong, 0L);
    }

    /**
     * generic helper method
     * @param text test to parse
     * @param parsable for lambda function
     * @param defValue default value if there is an exception
     * @param <T> genetic type
     * @return parsed or default value
     */
    private static <T> T parse(String text, Parsable<T> parsable, T defValue) {
        T parsed = defValue;
        try {
            parsed = parsable.parse(text);
        } catch (NumberFormatException ignored) {}
        return parsed;
    }
}
