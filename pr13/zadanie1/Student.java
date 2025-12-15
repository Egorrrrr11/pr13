package ru.mirea.egor.pr13.zadanie1;

public class Student implements Comparable<Student> {
    private int iDNumber;
    private String name;
    private double gpa; // Средний балл

    public Student(int iDNumber, String name, double gpa) {
        this.iDNumber = iDNumber;
        this.name = name;
        this.gpa = gpa;
    }


    public int getIDNumber() {
        return iDNumber;
    }

    public String getName() {
        return name;
    }

    public double getGPA() {
        return gpa;
    }

    // Реализация compareTo для естественного порядка: по iDNumber
    @Override
    public int compareTo(Student other) {
        return Integer.compare(this.iDNumber, other.iDNumber);
    }

    // Метод toString для удобного вывода
    @Override
    public String toString() {
        return "Student{" +
                "iDNumber=" + iDNumber +
                ", name='" + name + '\'' +
                ", gpa=" + gpa +
                '}';
    }
}