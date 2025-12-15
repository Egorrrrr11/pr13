package ru.mirea.egor.pr13.zadanie4;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Student[] students = {
                new Student("Андрей", 3.6),
                new Student("Владимир", 4.3),
                new Student("Степан", 3.3),
                new Student("Дарья", 3.9)
        };

        System.out.println("Before sorting:");
        for (Student student : students) {
            System.out.println(student);
        }

        Arrays.sort(students);

        System.out.println("\nAfter sorting by GPA:");
        for (Student student : students) {
            System.out.println(student);
        }
    }
}