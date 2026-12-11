import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public final class StudentSorts {
    private StudentSorts() { }

    /** Сортировка вставками по естественному порядку (ID), на месте. */
    public static <T extends Comparable<? super T>> void insertionSort(T[] items) {
        for (int i = 1; i < items.length; i++) {
            T value = items[i];
            int j = i - 1;
            while (j >= 0 && items[j].compareTo(value) > 0) {
                items[j + 1] = items[j];
                j--;
            }
            items[j + 1] = value;
        }
    }

    /** Быстрая сортировка с переданным компаратором, на месте. */
    public static <T> void quickSort(T[] items, Comparator<? super T> comparator) {
        Objects.requireNonNull(comparator);
        quickSort(items, 0, items.length - 1, comparator);
    }

    private static <T> void quickSort(T[] a, int left, int right, Comparator<? super T> cmp) {
        while (left < right) {
            int i = left, j = right;
            T pivot = a[left + (right - left) / 2];
            while (i <= j) {
                while (cmp.compare(a[i], pivot) < 0) i++;
                while (cmp.compare(a[j], pivot) > 0) j--;
                if (i <= j) {
                    T tmp = a[i]; a[i] = a[j]; a[j] = tmp;
                    i++; j--;
                }
            }
            // Сначала меньшая часть: глубина стека не растёт линейно.
            if (j - left < right - i) {
                if (left < j) quickSort(a, left, j, cmp);
                left = i;
            } else {
                if (i < right) quickSort(a, i, right, cmp);
                right = j;
            }
        }
    }

    /** Объединение двух произвольных списков и сортировка слиянием по ID. */
    public static List<Student> mergeStudentLists(List<Student> first, List<Student> second) {
        Student[] result = new Student[first.size() + second.size()];
        int index = 0;
        for (Student student : first) result[index++] = student;
        for (Student student : second) result[index++] = student;
        Student[] buffer = new Student[result.length];
        mergeSort(result, buffer, 0, result.length);
        return Arrays.asList(result);
    }

    private static void mergeSort(Student[] a, Student[] buffer, int from, int to) {
        if (to - from <= 1) return;
        int mid = from + (to - from) / 2;
        mergeSort(a, buffer, from, mid);
        mergeSort(a, buffer, mid, to);
        int i = from, j = mid;
        for (int k = from; k < to; k++) {
            if (j == to || (i < mid && a[i].compareTo(a[j]) <= 0)) {
                buffer[k] = a[i++];
            } else {
                buffer[k] = a[j++];
            }
        }
        System.arraycopy(buffer, from, a, from, to - from);
    }
}
