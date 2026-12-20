package com.example.container.regression;

import com.example.container.BasicContainerOperation;
import com.example.container.ContainerOperation;
import com.example.container.OrderedContainer;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RegressionTestSuite {

    private final ContainerOperation op = new BasicContainerOperation();

    @Test
    void emptyContainerOperationsShouldNotCrash() {
        OrderedContainer empty = new OrderedContainer();
        assertEquals(0, op.add(empty, empty).size());
        assertEquals(0, op.subtract(empty, empty).size());
        assertEquals(0, op.multiply(empty, empty).size());
        assertEquals(0, op.divide(empty, empty).size());
    }

    @Test
    void negativeScalarShouldWork() {
        OrderedContainer a = new OrderedContainer(new double[]{1, 2});
        OrderedContainer r = op.multiplyScalar(a, -1.0);
        assertEquals(-1.0, r.get(0));
        assertEquals(-2.0, r.get(1));
    }

    @Test
    void duplicateElementsShouldBePreserved() {
        OrderedContainer a = new OrderedContainer(new double[]{2, 2, 1});
        assertEquals(3, a.size());
        assertEquals(1.0, a.get(0));
        assertEquals(2.0, a.get(2));
    }
}
