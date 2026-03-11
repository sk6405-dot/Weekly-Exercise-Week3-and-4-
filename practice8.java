import java.util.Scanner;
public class practice8{
	public static void main(){
		int number1, number2, number3;
		Scanner input = new Scanner(System.in);
		System.out.println("Enter first number: ");
		number1 = input.nextInt();
		System.out.println("Enter Second number: ");
		number2 = input.nextInt();
		System.out.println("Enter third number: ");
		number3 = input.nextInt();
		boolean firstLargest = (number1 > number2) && (number1 > number3);
        boolean secondLargest = (number2 > number1) && (number2 > number3);
        boolean thirdLargest = (number3 > number1) && (number3 > number2);

        System.out.println("Is the first number the largest? " + firstLargest);
        System.out.println("Is the second number the largest? " + secondLargest);
        System.out.println("Is the third number the largest? " + thirdLargest);
		input.close();
	}
}
	