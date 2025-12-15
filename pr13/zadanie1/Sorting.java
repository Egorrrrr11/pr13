package ru.mirea.egor.pr13.zadanie1;

public class Sorting {
    public static void insertionSort(Comparable[] list) {
        for (int i = 1; i < list.length; i++) {
            Comparable key = list[i];
            int j = i - 1;

            // Перемещаем элементы list[0..i-1], которые больше key, на одну позицию вправо
            while (j >= 0 && list[j].compareTo(key) > 0) {
                list[j + 1] = list[j];
                j = j - 1;
            }
            list[j + 1] = key;
        }
    }
}