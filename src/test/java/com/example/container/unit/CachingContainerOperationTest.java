package com.example.container.unit;

import com.example.container.CachingContainerOperation;
import com.example.container.ContainerOperation;
import com.example.container.OrderedContainer;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CachingContainerOperationTest {

    @Test
    void addScalarShouldCache() {
        ContainerOperation mock = mock(ContainerOperation.class);
        OrderedContainer a = new OrderedContainer(new double[]{1});
        OrderedContainer expected = new OrderedContainer(new double[]{2});
        when(mock.addScalar(a, 1.0)).thenReturn(expected);

        ContainerOperation op = new CachingContainerOperation(mock);
        OrderedContainer r1 = op.addScalar(a, 1.0);
        OrderedContainer r2 = op.addScalar(a, 1.0);

        assertSame(expected, r1);
        assertSame(expected, r2);
        verify(mock, times(1)).addScalar(a, 1.0);
    }

    @Test
    void multiplyScalarShouldCache() {
        ContainerOperation mock = mock(ContainerOperation.class);
        OrderedContainer a = new OrderedContainer(new double[]{1});
        OrderedContainer expected = new OrderedContainer(new double[]{2});
        when(mock.multiplyScalar(a, 2.0)).thenReturn(expected);

        ContainerOperation op = new CachingContainerOperation(mock);
        assertSame(expected, op.multiplyScalar(a, 2.0));
        assertSame(expected, op.multiplyScalar(a, 2.0));
        verify(mock, times(1)).multiplyScalar(a, 2.0);
    }

    @Test
    void binaryOperationsShouldNotBeCached() {
        ContainerOperation mock = mock(ContainerOperation.class);
        OrderedContainer a = new OrderedContainer(new double[]{1});
        OrderedContainer b = new OrderedContainer(new double[]{2});
        ContainerOperation op = new CachingContainerOperation(mock);

        op.add(a, b);
        op.add(a, b);
        op.subtract(a, b);
        op.multiply(a, b);
        op.divide(a, b);

        verify(mock, times(2)).add(a, b);
        verify(mock, times(1)).subtract(a, b);
        verify(mock, times(1)).multiply(a, b);
        verify(mock, times(1)).divide(a, b);
    }
}
