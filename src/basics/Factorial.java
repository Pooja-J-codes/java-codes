package basics;

import java.util.Scanner;

public class Factorial {
	
		public static void printFactorial(int n) {
		if(n<0)
		{
			System.out.println("Invalid Number");
			return;
		}
		int factorialNum=1;
		for(int i=n;i>=1;i--)
		{
			factorialNum = factorialNum*i;
		}
		System.out.println("The factorialof the number is :"+ factorialNum);
       return;
}
	 public static void main(String[] args)
	 {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter the number to find factorial:");
		int n =sc.nextInt();
	      printFactorial(n);
	 }

}
