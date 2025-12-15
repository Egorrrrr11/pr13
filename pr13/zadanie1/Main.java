package ru.mirea.egor.pr13.zadanie1;

public class Main {
    public static void main(String[] args) {
        // Создаем массив студентов
        Student[] students = {
                new Student(303, "Васильев", 3.3),
                new Student(202, "Хлебников", 4.4),
                new Student(404, "Малышева", 4.2)
        };

        System.out.println("До сортировки:");
        for (Student s : students) {
            System.out.println(s);
        }

        // Сортируем по iDNumber (естественный порядок)
        Sorting.insertionSort(students);

        System.out.println("\nПосле сортировки вставками по iDNumber:");
        for (Student s : students) {
            System.out.println(s);
        }
    }
}
