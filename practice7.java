import java.util.Scanner;
public class practice7{
 public static void main(String[] args){
  int number = 0;
  Scanner input = new Scanner(System.in);
  number = input.nextInt();
  if(number%5==0){
	  System.out.println("Is the number " + number + " divisible by 5? Yes.");
  }
  else{
  System.out.println("Is the number " + number + " divisible by 5? No.");
  }

 }
}
  