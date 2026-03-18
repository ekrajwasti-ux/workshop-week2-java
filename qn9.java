package workshopweek2;

import java.util.Scanner;

public class qn9 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        int sum = 0;
        int count = 1; 
        int num = 2;   

        while (count <= n) {
            sum += num;
            num += 2;  
            count++;
        }

        System.out.println("Sum of first " + n + " even numbers is: " + sum);
        sc.close();
    }
}