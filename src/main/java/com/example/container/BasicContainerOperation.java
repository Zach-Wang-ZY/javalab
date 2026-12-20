package com.example.container;

/**
 * 容器运算的基础实现。
 */
public class BasicContainerOperation implements ContainerOperation {

    @Override
    public OrderedContainer add(OrderedContainer a, OrderedContainer b) {
        validatePair(a, b);
        double[] result = new double[a.size()];
        for (int i = 0; i < a.size(); i++) {
            result[i] = a.get(i) + b.get(i);
        }
        return new OrderedContainer(result);
    }

    @Override
    public OrderedContainer subtract(OrderedContainer a, OrderedContainer b) {
        validatePair(a, b);
        double[] result = new double[a.size()];
        for (int i = 0; i < a.size(); i++) {
            result[i] = a.get(i) - b.get(i);
        }
        return new OrderedContainer(result);
    }

    @Override
    public OrderedContainer multiply(OrderedContainer a, OrderedContainer b) {
        validatePair(a, b);
        double[] result = new double[a.size()];
        for (int i = 0; i < a.size(); i++) {
            result[i] = a.get(i) * b.get(i);
        }
        return new OrderedContainer(result);
    }

    @Override
    public OrderedContainer divide(OrderedContainer a, OrderedContainer b) {
        validatePair(a, b);
        double[] result = new double[a.size()];
        for (int i = 0; i < a.size(); i++) {
            if (b.get(i) == 0.0) {
                throw new IllegalArgumentException("Division by zero at index " + i);
            }
            result[i] = a.get(i) / b.get(i);
        }
        return new OrderedContainer(result);
    }

    @Override
    public OrderedContainer addScalar(OrderedContainer a, double scalar) {
        if (a == null) {
            throw new IllegalArgumentException("Container must not be null");
        }
        double[] result = new double[a.size()];
        for (int i = 0; i < a.size(); i++) {
            result[i] = a.get(i) + scalar;
        }
        return new OrderedContainer(result);
    }

    @Override
    public OrderedContainer multiplyScalar(OrderedContainer a, double scalar) {
        if (a == null) {
            throw new IllegalArgumentException("Container must not be null");
        }
        double[] result = new double[a.size()];
        for (int i = 0; i < a.size(); i++) {
            result[i] = a.get(i) * scalar;
        }
        return new OrderedContainer(result);
    }

    private void validatePair(OrderedContainer a, OrderedContainer b) {
        if (a == null || b == null) {
            throw new IllegalArgumentException("Containers must not be null");
        }
        if (a.size() != b.size()) {
            throw new IllegalArgumentException("Container sizes must match");
        }
    }
}
