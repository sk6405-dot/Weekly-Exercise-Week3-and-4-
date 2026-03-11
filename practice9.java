import java.util.Scanner;
public class practice9{
	public static void main(){
		int age;
		Scanner input = new Scanner(System.in);
		System.out.println("Enter your age: ");
		age = input.nextInt();
		if(age>18){
			System.out.println("The person's age is " + age + " and can vote.");
		}
		else{
			System.out.println("The person's age is " + age + " and cannot vote.");
		}
		input.close();
	}
}
	