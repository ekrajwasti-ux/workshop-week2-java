package workshopweek2;
import java.util.Scanner;
public class qn1 {
public static void main(String[] args) {
	
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the length:");
	int length = sc.nextInt();
	
	System.out.println("Enter the bredth:");
	int breadth = sc.nextInt();
	
	if(length==breadth) {
		System.out.println("It is square");
	}
	else {
		System.out.println("It is rectangle");
	}
	sc.close();
}
}