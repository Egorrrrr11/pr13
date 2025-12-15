package ru.mirea.egor.pr13.zadanie2;

public class Main {
    public static void main(String[] args) {
        Student[] students = {
                new Student("Александр", 3.3),
                new Student("Bладимир", 3.9),
                new Student("Василиса", 2.8),
                new Student("Денис", 4.0)
        };

        System.out.println("Before sorting:");
        for (Student student : students) {
            System.out.println(student);
        }

        SortingStudentsByGPA comparator = new SortingStudentsByGPA();
        QuickSort.quickSort(students, comparator);

        System.out.println("\nAfter sorting by GPA:");
        for (Student student : students) {
            System.out.println(student);
        }
    }
}