package com.example.library.util;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class QuickSortTest {

    @Test
    void sortsUnsortedArrayInAscendingOrder() {
        int[] array = {5, 2, 8, 1, 9, 3};
        QuickSort.sort(array);
        assertThat(array).containsExactly(1, 2, 3, 5, 8, 9);
    }

    @Test
    void sortsArrayWithDuplicateElements() {
        int[] array = {4, 2, 4, 1, 2, 3};
        QuickSort.sort(array);
        assertThat(array).containsExactly(1, 2, 2, 3, 4, 4);
    }

    @Test
    void keepsAlreadySortedArrayUnchanged() {
        int[] array = {1, 2, 3, 4, 5};
        QuickSort.sort(array);
        assertThat(array).containsExactly(1, 2, 3, 4, 5);
    }

    @Test
    void sortsReverseSortedArrayInAscendingOrder() {
        int[] array = {5, 4, 3, 2, 1};
        QuickSort.sort(array);
        assertThat(array).containsExactly(1, 2, 3, 4, 5);
    }

    @Test
    void keepsSingleElementArrayUnchanged() {
        int[] array = {42};
        QuickSort.sort(array);
        assertThat(array).containsExactly(42);
    }

    @Test
    void sortsEmptyArrayWithoutThrowing() {
        int[] array = {};
        QuickSort.sort(array);
        assertThat(array).isEmpty();
    }

    @Test
    void sortsArrayWithNegativeNumbers() {
        int[] array = {-3, 7, -1, 0, -8, 5};
        QuickSort.sort(array);
        assertThat(array).containsExactly(-8, -3, -1, 0, 5, 7);
    }

    @Test
    void throwsIllegalArgumentExceptionForNullInput() {
        assertThatThrownBy(() -> QuickSort.sort(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("待排序数组不能为 null");
    }
}
