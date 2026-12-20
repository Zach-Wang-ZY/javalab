package com.example.container.integration;

import com.example.container.BasicContainerOperation;
import com.example.container.CachingContainerOperation;
import com.example.container.ContainerOperation;
import com.example.container.LoggingContainerOperation;
import com.example.container.OrderedContainer;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ContainerIntegrationTest {

    @Test
    void fullPipelineShouldWork() {
        ContainerOperation base = new BasicContainerOperation();
        ContainerOperation logging = new LoggingContainerOperation(base);
        ContainerOperation caching = new CachingContainerOperation(logging);

        OrderedContainer a = new OrderedContainer(new double[]{1, 2, 3});
        OrderedContainer b = new OrderedContainer(new double[]{4, 5, 6});

        OrderedContainer sum = caching.add(a, b);
        assertEquals(5.0, sum.get(0));
        assertEquals(9.0, sum.get(2));

        OrderedContainer scaled = caching.multiplyScalar(sum, 2.0);
        assertEquals(10.0, scaled.get(0));
        assertEquals(18.0, scaled.get(2));

        OrderedContainer diff = caching.subtract(b, a);
        assertEquals(3.0, diff.get(0));
        assertEquals(3.0, diff.get(2));
    }
}
