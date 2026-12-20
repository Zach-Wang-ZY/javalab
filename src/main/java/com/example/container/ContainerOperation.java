package com.example.container;

/**
 * 一维有序容器运算接口：支持加、减、乘、除。
 */
public interface ContainerOperation {

    /**
     * 两个容器逐元素相加（按索引对齐，长度必须相同）。
     *
     * @param a 第一个容器
     * @param b 第二个容器
     * @return 结果容器
     * @throws IllegalArgumentException 当容器为 null 或长度不一致时抛出
     */
    OrderedContainer add(OrderedContainer a, OrderedContainer b);

    /**
     * 两个容器逐元素相减（a - b）。
     *
     * @param a 被减容器
     * @param b 减数容器
     * @return 结果容器
     * @throws IllegalArgumentException 当容器为 null 或长度不一致时抛出
     */
    OrderedContainer subtract(OrderedContainer a, OrderedContainer b);

    /**
     * 两个容器逐元素相乘。
     *
     * @param a 第一个容器
     * @param b 第二个容器
     * @return 结果容器
     * @throws IllegalArgumentException 当容器为 null 或长度不一致时抛出
     */
    OrderedContainer multiply(OrderedContainer a, OrderedContainer b);

    /**
     * 两个容器逐元素相除（a / b）。
     *
     * @param a 被除容器
     * @param b 除数容器
     * @return 结果容器
     * @throws IllegalArgumentException 当容器为 null、长度不一致或除数为 0 时抛出
     */
    OrderedContainer divide(OrderedContainer a, OrderedContainer b);

    /**
     * 容器与标量相加。
     *
     * @param a 容器
     * @param scalar 标量
     * @return 结果容器
     * @throws IllegalArgumentException 当容器为 null 时抛出
     */
    OrderedContainer addScalar(OrderedContainer a, double scalar);

    /**
     * 容器与标量相乘。
     *
     * @param a 容器
     * @param scalar 标量
     * @return 结果容器
     * @throws IllegalArgumentException 当容器为 null 时抛出
     */
    OrderedContainer multiplyScalar(OrderedContainer a, double scalar);
}
