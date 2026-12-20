package com.example.container;

import java.util.HashMap;
import java.util.Map;

/**
 * 装饰器：缓存标量运算结果。
 */
public class CachingContainerOperation implements ContainerOperation {

    private final ContainerOperation delegate;
    private final Map<String, OrderedContainer> cache = new HashMap<>();

    public CachingContainerOperation(ContainerOperation delegate) {
        this.delegate = delegate;
    }

    @Override
    public OrderedContainer add(OrderedContainer a, OrderedContainer b) {
        return delegate.add(a, b);
    }

    @Override
    public OrderedContainer subtract(OrderedContainer a, OrderedContainer b) {
        return delegate.subtract(a, b);
    }

    @Override
    public OrderedContainer multiply(OrderedContainer a, OrderedContainer b) {
        return delegate.multiply(a, b);
    }

    @Override
    public OrderedContainer divide(OrderedContainer a, OrderedContainer b) {
        return delegate.divide(a, b);
    }

    @Override
    public OrderedContainer addScalar(OrderedContainer a, double scalar) {
        String key = "addScalar:" + System.identityHashCode(a) + ":" + scalar;
        if (cache.containsKey(key)) {
            return cache.get(key);
        }
        OrderedContainer result = delegate.addScalar(a, scalar);
        cache.put(key, result);
        return result;
    }

    @Override
    public OrderedContainer multiplyScalar(OrderedContainer a, double scalar) {
        String key = "multiplyScalar:" + System.identityHashCode(a) + ":" + scalar;
        if (cache.containsKey(key)) {
            return cache.get(key);
        }
        OrderedContainer result = delegate.multiplyScalar(a, scalar);
        cache.put(key, result);
        return result;
    }
}
