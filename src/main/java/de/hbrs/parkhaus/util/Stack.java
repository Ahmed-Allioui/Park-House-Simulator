package de.hbrs.parkhaus.util;

public interface Stack<T> {

    /**
     * push adds a new element to the stack
     * @param t ist an object to be pushed to the stack
     */
    void push(T t);

    /**
     * this method moves the actual element in the stack to the left
     * this method returns the same element two times if the right boundary is reached
     */
    T prev();

    /**
     * this method moves the actual element in the stack to the right
     * this method returns the same element two times if the left boundary is reached
     */
    T next();

    /**
     * this method return the number of elements
     */
    int getSize();
}
