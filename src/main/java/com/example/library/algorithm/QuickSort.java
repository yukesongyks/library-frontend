package com.example.library.algorithm;

/**
 * 快速排序工具类。
 *
 * <p>特性：</p>
 * <ul>
 *     <li>原地排序，不分配与元素个数同阶的辅助数组；</li>
 *     <li>三路划分（小于 / 等于 / 大于枢轴），大量重复元素时退化为 O(n)；</li>
 *     <li>枢轴采用「三点取中」（首、中、尾三元素的中位数），避免已排序 / 逆序输入退化；</li>
 *     <li>每次先递归较小一侧、循环处理较大一侧（尾递归消除），栈深度保持 O(log n)。</li>
 * </ul>
 */
public final class QuickSort {

    /**
     * 工具类，禁止实例化。
     */
    private QuickSort() {
    }

    /**
     * 对数组做原地升序排序。
     *
     * @param array 待排序数组；为 {@code null} 或长度小于 2 时直接返回
     */
    public static void sort(int[] array) {
        if (array == null || array.length < 2) {
            return;
        }
        quickSort(array, 0, array.length - 1);
    }

    /**
     * 对 {@code array[left..right]} 闭区间做快速排序。
     *
     * <p>循环替代对较大一侧的递归，保证递归深度为 O(log n)。</p>
     */
    private static void quickSort(int[] array, int left, int right) {
        while (left < right) {
            // 枢轴值取首、中、尾三元素的中位数，避免最坏划分
            int pivot = medianOfThree(array, left, right);

            // 三路划分的边界：
            // [left, lt)     小于枢轴
            // [lt, i)        等于枢轴
            // (gt, right]    大于枢轴
            int lt = left;
            int i = left;
            int gt = right;
            while (i <= gt) {
                if (array[i] < pivot) {
                    swap(array, lt++, i++);
                } else if (array[i] > pivot) {
                    // 从右端换入的元素尚未比较，因此 i 不前进
                    swap(array, i, gt--);
                } else {
                    i++;
                }
            }

            // 划分结束后：[left, lt-1] < pivot，[lt, gt] == pivot，[gt+1, right] > pivot
            int leftSize = lt - left;
            int rightSize = right - gt;
            if (leftSize < rightSize) {
                // 先递归处理较小的一侧，较大的一侧交给下一轮循环
                quickSort(array, left, lt - 1);
                left = gt + 1;
            } else {
                quickSort(array, gt + 1, right);
                right = lt - 1;
            }
        }
    }

    /**
     * 三点取中：返回首、中、尾三个元素的中位数（仅取值，不移动元素）。
     */
    private static int medianOfThree(int[] array, int left, int right) {
        int mid = left + (right - left) / 2;
        int first = array[left];
        int middle = array[mid];
        int last = array[right];
        if (first < middle) {
            return middle < last ? middle : (first < last ? last : first);
        } else {
            return first < last ? first : (middle < last ? last : middle);
        }
    }

    /**
     * 交换两个下标处的元素；下标相同时直接返回，避免多余写入。
     */
    private static void swap(int[] array, int i, int j) {
        if (i == j) {
            return;
        }
        int tmp = array[i];
        array[i] = array[j];
        array[j] = tmp;
    }
}
