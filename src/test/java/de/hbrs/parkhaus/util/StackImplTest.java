package de.hbrs.parkhaus.util;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StackImplTest {

    private final int[] intArray = new int[]{ 1,2,3,4,5,6,7,8,9,10 };
    private Stack<Integer> stack;
    @BeforeEach
    void setUp() {
        stack= new StackImpl<>();
    }

    @Test
    @DisplayName("check if size is correct after push ")
    void test_push_size() {
        for (int i : intArray) {
            stack.push(i);
        }
        assertEquals(10, stack.getSize());
    }

    @Test
    void test_next_empty_stack() {
        assertNull(stack.next());
        assertEquals(0,stack.getSize());
    }

    @Test
    @DisplayName("check next_right_boundary_stack ")
    void test_next_right_boundary_stack() {
        for (int i : intArray) {
            stack.push(i);
        }
        assertEquals(intArray[intArray.length-1], stack.next());
        assertNull(stack.next());
        assertEquals(intArray[intArray.length-1], stack.prev());
    }

    @Test
    @DisplayName("check prev_empty_stack should be null ")
    void test_prev_empty_stack() {
        assertNull(stack.prev());
    }

    @Test
    @DisplayName("check prev ")
    void test_prev() {
        for (int i : intArray) {
            stack.push(i);
        }
        for (int i=intArray.length-1; i>=0;i--) {
            assertEquals(intArray[i], stack.prev());
        }
    }

    @Test
    @DisplayName("check prev_left_boundary ")
    void test_prev_left_boundary() {

        stack.push(intArray[0]);
        assertEquals(intArray[0], stack.prev());
        assertNull(stack.prev());
        assertNull(stack.prev());
        assertEquals(intArray[0], stack.next());
    }
}