package dev.carv.neetcode.arrays;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class StaticArray {

    public static void main(String[] args) {

        int[] array = new int[] {7, 8, 6, 4, 1, 2, 3, 5, 9};
        int length =  array.length;

        printArray(array, length);
        length = removeEnd(array, length);
        printArray(array, length);
        length = removeMiddle(array, 5, length);
        printArray(array, length);
        length = removeMiddle(array, 3, length);
        printArray(array, length);
        length = insertEnd(array, 80, length);
        printArray(array, length);

    }

    private static int removeEnd(int[] array, int length) {
        if (length > 0) {
            array[length - 1] = 0;
            length--;
        }
        return length;
    }

    private static int removeMiddle(int[] arr, int i, int length) {
        for (int index = i + 1; index < length; index++) {
            arr[index - 1] = arr[index];
        }
        return --length;
    }

    private static int insertEnd(int[] arr, int n, int length) {
        if (length < arr.length) {
            arr[length] = n;
        }
        return ++length;
    }

    private static void printArray(int[] array, int length) {
        System.out.println("[ " +
            IntStream.range(0, length)
                .mapToObj(v -> String.valueOf(array[v]))
                .collect(Collectors.joining(", "))
            + " ]");
    }
}
