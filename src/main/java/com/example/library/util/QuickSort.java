package com.example.library.util;

/**
 * 快速排序工具类。
 * <p>
 * 提供对 {@code int[]} 的原地升序排序，采用经典 Lomuto 分区方案，
 * 以区间最后一个元素作为 pivot，通过递归实现。
 * </p>
 */
public final class QuickSort {

    /**
     * 私有构造器，禁止实例化。
     */
    private QuickSort() {
        throw new UnsupportedOperationException("工具类不可实例化");
    }

    /**
     * 对给定整数数组进行原地升序排序。
     *
     * @param array 待排序数组；不能为 {@code null}
     * @throws IllegalArgumentException 当 {@code array} 为 {@code null} 时抛出
     */
    public static void sort(int[] array) {
        if (array == null) {
            throw new IllegalArgumentException("待排序数组不能为 null");
        }
        sort(array, 0, array.length - 1);
    }

    /**
     * 递归对 [low, high] 区间进行快速排序（Lomuto 分区）。
     */
    private static void sort(int[] array, int low, int high) {
        if (low >= high) {
            return;
        }
        int pivotIndex = partition(array, low, high);
        sort(array, low, pivotIndex - 1);
        sort(array, pivotIndex + 1, high);
    }

    /**
     * Lomuto 分区：以区间最后一个元素为 pivot。
     *
     * @return pivot 最终所在的下标
     */
    private static int partition(int[] array, int low, int high) {
        int pivot = array[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (array[j] <= pivot) {
                i++;
                swap(array, i, j);
            }
        }
        swap(array, i + 1, high);
        return i + 1;
    }

    private static void swap(int[] array, int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
}
