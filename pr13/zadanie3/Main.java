package ru.mirea.egor.pr13.zadanie3;

public class Main {
    public static void main(String[] args) {
        Student[] students1 = {
                new Student("Василий", 3.3),
                new Student("Андрей", 4.4)
        };

        Student[] students2 = {
                new Student("Степан", 3.1),
                new Student("Лидия", 3.9)
        };

        // Объединение двух списков
        Student[] mergedStudents = new Student[students1.length + students2.length];
        System.arraycopy(students1, 0, mergedStudents, 0, students1.length);
        System.arraycopy(students2, 0, mergedStudents, students1.length, students2.length);

        System.out.println("Before sorting:");
        for (Student student : mergedStudents) {
            System.out.println(student);
        }

        // Сортировка объединенного списка
        Student[] sortedStudents = MergeSort.mergeSort(mergedStudents);

        System.out.println("\nAfter sorting by name:");
        for (Student student : sortedStudents) {
            System.out.println(student);
        }
    }
}