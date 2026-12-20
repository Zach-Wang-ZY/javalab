package com.example.container;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 一维有序容器：内部元素始终按升序排列，允许重复元素。
 */
public class OrderedContainer {

    private final List<Double> elements = new ArrayList<>();

    /**
     * 构造空容器。
     */
    public OrderedContainer() {
    }

    /**
     * 用给定元素构造容器，构造后自动排序。
     *
     * @param values 初始元素
     * @throws IllegalArgumentException 当 values 为 null 时抛出
     */
    public OrderedContainer(double[] values) {
        if (values == null) {
            throw new IllegalArgumentException("values must not be null");
        }
        for (double v : values) {
            elements.add(v);
        }
        Collections.sort(elements);
    }

    /**
     * 添加一个元素，保持有序。
     *
     * @param value 元素值
     */
    public void add(double value) {
        elements.add(value);
        Collections.sort(elements);
    }

    /**
     * 返回元素个数。
     *
     * @return 容器大小
     */
    public int size() {
        return elements.size();
    }

    /**
     * 获取指定索引的元素。
     *
     * @param index 索引
     * @return 元素值
     * @throws IndexOutOfBoundsException 索引越界时抛出
     */
    public double get(int index) {
        return elements.get(index);
    }

    /**
     * 返回内部元素的不可变视图。
     *
     * @return 有序元素列表
     */
    public List<Double> toList() {
        return Collections.unmodifiableList(elements);
    }

    /**
     * 判断容器是否为空。
     *
     * @return 为空返回 true
     */
    public boolean isEmpty() {
        return elements.isEmpty();
    }

    @Override
    public String toString() {
        return elements.toString();
    }
}
