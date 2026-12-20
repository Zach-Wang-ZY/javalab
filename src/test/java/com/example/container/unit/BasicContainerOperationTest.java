package com.example.container.unit;

import com.example.container.BasicContainerOperation;
import com.example.container.ContainerOperation;
import com.example.container.OrderedContainer;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BasicContainerOperationTest {

    private final ContainerOperation op = new BasicContainerOperation();
    private final OrderedContainer a = new OrderedContainer(new double[]{1, 2, 3});
    private final OrderedContainer b = new OrderedContainer(new double[]{4, 5, 6});

    @Test
    void addShouldWork() {
        OrderedContainer r = op.add(a, b);
        assertEquals(5.0, r.get(0));
        assertEquals(7.0, r.get(1));
        assertEquals(9.0, r.get(2));
    }

    @Test
    void subtractShouldWork() {
        OrderedContainer r = op.subtract(b, a);
        assertEquals(3.0, r.get(0));
        assertEquals(3.0, r.get(1));
        assertEquals(3.0, r.get(2));
    }

    @Test
    void multiplyShouldWork() {
        OrderedContainer r = op.multiply(a, b);
        assertEquals(4.0, r.get(0));
        assertEquals(10.0, r.get(1));
        assertEquals(18.0, r.get(2));
    }

    @Test
    void divideShouldWork() {
        OrderedContainer r = op.divide(b, a);
        assertEquals(4.0, r.get(0));
        assertEquals(2.5, r.get(1));
        assertEquals(2.0, r.get(2));
    }

    @Test
    void divideByZeroShouldThrow() {
        OrderedContainer zero = new OrderedContainer(new double[]{1, 0, 3});
        assertThrows(IllegalArgumentException.class, () -> op.divide(a, zero));
    }

    @Test
    void sizeMismatchShouldThrow() {
        OrderedContainer small = new OrderedContainer(new double[]{1});
        assertThrows(IllegalArgumentException.class, () -> op.add(a, small));
    }

    @Test
    void nullShouldThrow() {
        assertThrows(IllegalArgumentException.class, () -> op.add(null, b));
        assertThrows(IllegalArgumentException.class, () -> op.addScalar(null, 2.0));
    }

    @Test
    void scalarOperationsShouldWork() {
        OrderedContainer r1 = op.addScalar(a, 10.0);
        assertEquals(11.0, r1.get(0));
        assertEquals(13.0, r1.get(2));

        OrderedContainer r2 = op.multiplyScalar(a, 2.0);
        assertEquals(2.0, r2.get(0));
        assertEquals(6.0, r2.get(2));
    }
}
