package com.example.container;

/**
 * 演示入口：串联基础运算、日志装饰器、缓存装饰器，便于在 VS Code 中调试。
 */
public class Main {

    public static void main(String[] args) {
        // 1. 构造基础实现
        ContainerOperation base = new BasicContainerOperation();

        // 2. 叠加日志装饰器
        ContainerOperation logging = new LoggingContainerOperation(base);

        // 3. 再叠加缓存装饰器（最外层）
        ContainerOperation caching = new CachingContainerOperation(logging);

        // 4. 准备测试数据
        OrderedContainer a = new OrderedContainer(new double[]{1, 2, 3});
        OrderedContainer b = new OrderedContainer(new double[]{4, 5, 6});

        System.out.println("a = " + a);
        System.out.println("b = " + b);

        // 5. 执行运算（可在此行打断点，单步进入装饰器链）
        OrderedContainer sum = caching.add(a, b);
        System.out.println("a + b = " + sum);

        OrderedContainer diff = caching.subtract(b, a);
        System.out.println("b - a = " + diff);

        OrderedContainer product = caching.multiply(a, b);
        System.out.println("a * b = " + product);

        OrderedContainer quotient = caching.divide(b, a);
        System.out.println("b / a = " + quotient);

        // 6. 标量运算（缓存装饰器会缓存第一次结果）
        OrderedContainer scaled1 = caching.multiplyScalar(sum, 2.0);
        OrderedContainer scaled2 = caching.multiplyScalar(sum, 2.0);
        System.out.println("sum * 2 (first)  = " + scaled1);
        System.out.println("sum * 2 (cached) = " + scaled2);

        // 7. 演示异常路径
        try {
            OrderedContainer zero = new OrderedContainer(new double[]{1, 0, 3});
            caching.divide(a, zero);
        } catch (IllegalArgumentException e) {
            System.out.println("Expected error: " + e.getMessage());
        }
    }
}