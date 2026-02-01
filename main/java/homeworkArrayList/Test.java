package homeworkArrayList;

class Student {
    // Глобальная переменная (поле класса)
    String name;

    // Статическая переменная (общая для всех студентов)
    static String school = "Школа №1";

    // Статическая финальная переменная (константа класса)
    static final int MAX_STUDENTS = 30;

    // Метод
    void showInfo() {
        // Локальная переменная
        int id = 1;

        System.out.println("Имя студента: " + name);
        System.out.println("Школа: " + school);
        System.out.println("ID студента: " + id);
        System.out.println("Максимальное количество студентов: " + MAX_STUDENTS);
    }
}

public class Test {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "Анна";

        Student s2 = new Student();
    }
}
