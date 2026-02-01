package lab;

import java.util.Scanner;
import java.util.ArrayList;

public class Arraylist2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        ArrayList<Integer> grades = new ArrayList<>();

        System.out.print("PL: ");
        grades.add(sc.nextInt());

        System.out.print("PT: ");
        grades.add(sc.nextInt());

        System.out.print("Math: ");
        grades.add(sc.nextInt());

        System.out.print("Calculus: ");
        grades.add(sc.nextInt());

        int sum = 0;
        for (int i = 0; i < grades.size(); i++) {
            sum += grades.get(i);
        }

        double avg = (double) sum / grades.size();

        System.out.println("Student: " + name);
        System.out.println("Average: " + avg);
    }
}
