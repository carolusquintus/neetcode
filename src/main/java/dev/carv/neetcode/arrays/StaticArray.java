package dev.carv.neetcode.arrays;

import java.util.Arrays;
import java.util.Objects;
import java.util.stream.Collectors;

public class StaticArray {

    public static void main(String[] args) {

        int[] array = new int[] {7, 8, 6, 4, 1, 2, 3, 5, 9};

        printArray(array);
        removeEnd(array);
        printArray(array);

    }

    private static void removeEnd(int[] array) {
        if (array.length > 0) {
            array[array.length - 1] = 0;
        }
    }

    private static void printArray(int[] array) {
        System.out.println("[ " +
            Arrays.stream(array).mapToObj(Objects::toString).collect(Collectors.joining(", ")) +
            " ]");
    }
}
