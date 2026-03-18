package workshopweek2;

import java.util.Scanner;

public class qn5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Do you have a medical cause? (y/n): ");
        char medical = sc.next().charAt(0);

        if (medical == 'y' || medical == 'Y') {
            System.out.println("You are not allowed to sit in the exam.");
        } 
        else if (medical == 'n' || medical == 'N') {
            System.out.println("You can sit in the exam.");
        } 
        else {
            System.out.println("Invalid input.");
        }

        sc.close();
    }
}