package de.hbrs.parkhaus.util;

public class StackImpl<T> implements Stack<T> {

    private Node<T> actual;
    private boolean leftBoundary, rightBoundary;



    private int size=0;
    public StackImpl() {
        leftBoundary = rightBoundary = false;
    }

    @Override
    public void push(T t) {
        size++;
        if(actual == null) {
            actual = new Node<>(t);
            return;
        }
        actual.next = new Node<>(t, actual);
        actual = actual.next;

    }

    @Override
    public T prev() {
        if(actual == null | leftBoundary) return null;
        T value = actual.value;
        if(actual.prev == null) leftBoundary = true;    // left boundary reached
        else if(rightBoundary) rightBoundary = false;   // return last element two time if right boundary reached already
        else actual = actual.prev;
        return value;
    }

    @Override
    public T next() {
        if(actual == null | rightBoundary) return null;
        if(actual.next == null) rightBoundary = true;   // right boundary reached
        else if(leftBoundary) leftBoundary = false;     // return first element two times if left boundary reached already
        else actual = actual.next;
        return actual.value;
    }

    static class Node<T> {
        T value;
        Node<T> next;
        Node<T> prev;

        public Node(T value, Node<T> next, Node<T> prev) {
            this.value = value;
            this.next = next;
            this.prev = prev;
        }

        public Node(T value) {
            this(value, null, null);
        }

        public Node(T value, Node<T> prev) {
            this(value, null, prev);
        }
    }
    public int getSize() {
        return size;
    }
}
