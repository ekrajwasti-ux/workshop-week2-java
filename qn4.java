package workshopweek2;
import java.util.Scanner;

public class qn4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter age of Person 1: ");
        int age1 = sc.nextInt();

        System.out.print("Enter age of Person 2: ");
        int age2 = sc.nextInt();

        System.out.print("Enter age of Person 3: ");
        int age3 = sc.nextInt();

        int oldest, youngest;

        
        if (age1 >= age2 && age1 >= age3) {
            oldest = age1;
        } else if (age2 >= age1 && age2 >= age3) {
            oldest = age2;
        } else {
            oldest = age3;
        }

        
        if (age1 <= age2 && age1 <= age3) {
            youngest = age1;
        } else if (age2 <= age1 && age2 <= age3) {
            youngest = age2;
        } else {
            youngest = age3;
        }

        System.out.println("Oldest age: " + oldest);
        System.out.println("Youngest age: " + youngest);

        sc.close();
    }
}