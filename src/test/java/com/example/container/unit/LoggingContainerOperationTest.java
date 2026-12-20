package com.example.container.unit;

import com.example.container.ContainerOperation;
import com.example.container.LoggingContainerOperation;
import com.example.container.OrderedContainer;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LoggingContainerOperationTest {

    @Test
    void addShouldDelegate() {
        ContainerOperation mock = mock(ContainerOperation.class);
        OrderedContainer a = new OrderedContainer(new double[]{1});
        OrderedContainer b = new OrderedContainer(new double[]{2});
        OrderedContainer expected = new OrderedContainer(new double[]{3});
        when(mock.add(a, b)).thenReturn(expected);

        ContainerOperation op = new LoggingContainerOperation(mock);
        assertSame(expected, op.add(a, b));
        verify(mock).add(a, b);
    }

    @Test
    void allOperationsShouldDelegate() {
        ContainerOperation mock = mock(ContainerOperation.class);
        OrderedContainer a = new OrderedContainer(new double[]{1});
        OrderedContainer b = new OrderedContainer(new double[]{2});
        ContainerOperation op = new LoggingContainerOperation(mock);

        op.subtract(a, b);
        op.multiply(a, b);
        op.divide(a, b);
        op.addScalar(a, 1.0);
        op.multiplyScalar(a, 2.0);

        verify(mock).subtract(a, b);
        verify(mock).multiply(a, b);
        verify(mock).divide(a, b);
        verify(mock).addScalar(a, 1.0);
        verify(mock).multiplyScalar(a, 2.0);
    }
}
