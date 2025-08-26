package de.hbrs.parkhaus.Multiton;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ClientCategoryTest {

    @Test
    void getInstance() {
        assertEquals("Frau", ClientCategory.getInstance("Frau").getName());
        assertEquals("Mann", ClientCategory.getInstance("Mann").getName());
        assertEquals("Family", ClientCategory.getInstance("Family").getName());
    }
}