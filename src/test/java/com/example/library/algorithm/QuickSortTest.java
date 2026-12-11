package com.example.library.algorithm;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;

import java.util.Arrays;
import java.util.Random;

import org.junit.jupiter.api.Test;

/**
 * {@link QuickSort} 的单元测试。
 */
class QuickSortTest {

    @Test
    void shouldNotThrowWhenArrayIsNull() {
        assertThatCode(() -> QuickSort.sort(null)).doesNotThrowAnyException();
    }

    @Test
    void shouldKeepEmptyArrayUnchanged() {
        int[] actual = {};

        QuickSort.sort(actual);

        assertThat(actual).isEmpty();
    }

    @Test
    void shouldKeepSingleElementArrayUnchanged() {
        int[] actual = {42};

        QuickSort.sort(actual);

        assertThat(actual).containsExactly(42);
    }

    @Test
    void shouldSortAlreadyAscendingArray() {
        int[] actual = {-5, -2, 0, 1, 3, 8, 13};

        QuickSort.sort(actual);

        assertThat(actual).containsExactly(-5, -2, 0, 1, 3, 8, 13).isSorted();
    }

    @Test
    void shouldSortDescendingArray() {
        int[] actual = {9, 7, 5, 3, 1, -1};

        QuickSort.sort(actual);

        assertThat(actual).containsExactly(-1, 1, 3, 5, 7, 9).isSorted();
    }

    @Test
    void shouldSortArrayWithManyDuplicates() {
        int[] actual = {5, 5, 3, 5, 1, 5, 3};

        QuickSort.sort(actual);

        assertThat(actual).containsExactly(1, 3, 3, 5, 5, 5, 5).isSorted();
    }

    @Test
    void shouldSortArrayWithNegativesAndZero() {
        int[] actual = {0, -1, 5, -10, 3, -1, 0, 7, -3};

        QuickSort.sort(actual);

        assertThat(actual).containsExactly(-10, -3, -1, -1, 0, 0, 3, 5, 7).isSorted();
    }

    @Test
    void shouldMatchArraysSortForRandomArrayAndSortInPlace() {
        Random random = new Random(42);
        int[] actual = new int[1000];
        for (int i = 0; i < actual.length; i++) {
            actual[i] = random.nextInt(2001) - 1000;
        }
        int[] expected = Arrays.copyOf(actual, actual.length);
        Arrays.sort(expected);
        int[] sameReference = actual;

        QuickSort.sort(actual);

        // 原地排序：仍是同一个数组对象，且内容与 Arrays.sort 一致
        assertThat(actual).isSameAs(sameReference);
        assertThat(actual).containsExactly(expected).isSorted();
    }

    @Test
    void shouldSortLargeAscendingArrayWithoutStackOverflow() {
        // 已升序的大数组是经典最坏输入，用于验证三点取中与栈深度优化
        int[] actual = new int[50_000];
        for (int i = 0; i < actual.length; i++) {
            actual[i] = i;
        }

        QuickSort.sort(actual);

        assertThat(actual).isSorted();
        assertThat(actual[0]).isZero();
        assertThat(actual[actual.length - 1]).isEqualTo(49_999);
    }
}
