package workshopweek2;

import java.util.Scanner;

public class qn8 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        float physics = sc.nextFloat();
        float chemistry = sc.nextFloat();
        float biology = sc.nextFloat();
        float math = sc.nextFloat();
        float computer = sc.nextFloat();

        float total = physics + chemistry + biology + math + computer;
        float percentage = (total / 500) * 100;

        System.out.println("Percentage: " + percentage + "%");

        if (percentage >= 90) {
            System.out.println("Grade: A");
        } 
        else if (percentage >= 80) {
            System.out.println("Grade: B");
        } 
        else if (percentage >= 70) {
            System.out.println("Grade: C");
        } 
        else if (percentage >= 60) {
            System.out.println("Grade: D");
        } 
        else if (percentage >= 40) {
            System.out.println("Grade: E");
        } 
        else {
            System.out.println("Grade: F");
        }

        sc.close();
    }
}