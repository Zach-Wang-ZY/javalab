package com.example.container;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 装饰器：在运算前后记录日志。
 */
public class LoggingContainerOperation implements ContainerOperation {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(LoggingContainerOperation.class);
    private final ContainerOperation delegate;

    public LoggingContainerOperation(ContainerOperation delegate) {
        this.delegate = delegate;
    }

    @Override
    public OrderedContainer add(OrderedContainer a, OrderedContainer b) {
        LOGGER.info("add called");
        OrderedContainer result = delegate.add(a, b);
        LOGGER.info("add finished, size={}", result.size());
        return result;
    }

    @Override
    public OrderedContainer subtract(OrderedContainer a, OrderedContainer b) {
        LOGGER.info("subtract called");
        return delegate.subtract(a, b);
    }

    @Override
    public OrderedContainer multiply(OrderedContainer a, OrderedContainer b) {
        LOGGER.info("multiply called");
        return delegate.multiply(a, b);
    }

    @Override
    public OrderedContainer divide(OrderedContainer a, OrderedContainer b) {
        LOGGER.info("divide called");
        return delegate.divide(a, b);
    }

    @Override
    public OrderedContainer addScalar(OrderedContainer a, double scalar) {
        LOGGER.info("addScalar called, scalar={}", scalar);
        return delegate.addScalar(a, scalar);
    }

    @Override
    public OrderedContainer multiplyScalar(OrderedContainer a, double scalar) {
        LOGGER.info("multiplyScalar called, scalar={}", scalar);
        return delegate.multiplyScalar(a, scalar);
    }
}
