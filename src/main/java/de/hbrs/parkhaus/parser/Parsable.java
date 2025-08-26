package de.hbrs.parkhaus.parser;

interface Parsable<T> {

    /**
     * @param text is a text to parse
     * @return the parsed text.
     */
    T parse(String text);
}
