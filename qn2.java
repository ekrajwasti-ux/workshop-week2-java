package workshopweek2;
import java.util.Scanner;
public class qn2 {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	
	System.out.println("Enter the number:");
	int number = sc.nextInt();
	
	System.out.println("Multiplication Table of " + number + ":");

    for (int i = 1; i <= 10; i++) {
        System.out.println(number + " x " + i + " = " + (number * i));
}
    sc.close();
}}
