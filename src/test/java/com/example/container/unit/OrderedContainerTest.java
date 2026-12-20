package com.example.container.unit;

import com.example.container.OrderedContainer;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class OrderedContainerTest {

    @Test
    void constructorShouldSortElements() {
        OrderedContainer c = new OrderedContainer(new double[]{3, 1, 2});
        assertEquals(1.0, c.get(0));
        assertEquals(2.0, c.get(1));
        assertEquals(3.0, c.get(2));
    }

    @Test
    void addShouldKeepOrder() {
        OrderedContainer c = new OrderedContainer();
        c.add(5);
        c.add(1);
        c.add(3);
        assertEquals(3, c.size());
        assertEquals(1.0, c.get(0));
        assertEquals(5.0, c.get(2));
    }

    @Test
    void nullArrayShouldThrow() {
        assertThrows(IllegalArgumentException.class, () -> new OrderedContainer(null));
    }

    @Test
    void isEmptyShouldWork() {
        OrderedContainer c = new OrderedContainer();
        assertTrue(c.isEmpty());
        c.add(1);
        assertFalse(c.isEmpty());
    }

    @Test
    void toListShouldBeUnmodifiable() {
        OrderedContainer c = new OrderedContainer(new double[]{1, 2});
        assertThrows(UnsupportedOperationException.class, () -> c.toList().add(3.0));
    }
}
