import java.util.Scanner;

public class practice11 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter your Salary: ");
        int salary = input.nextInt();
		System.out.println("Enter the number of years worked: ");
		int years = input.nextInt();
	
        if (years > 5) {
            System.out.println("The bonus for this year: " + salary*1.05);
        } else {
			System.out.println("There is no bonus for you this year");

        }

        input.close();
    }
}