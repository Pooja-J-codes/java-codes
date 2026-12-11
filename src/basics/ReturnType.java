package basics;

import java.util.Scanner;

public class ReturnType {
	
	public static int calculateProduct(int a, int b)
	{
		System.out.println("Starting the calculateProduct method");
		int product = a*b;
		return product;
	}
	public static void main(String[] args) {
		System.out.println("Starting the main method");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the value of a:");
		int a=sc.nextInt();
		System.out.println("Enter the value of b:");
		int b=sc.nextInt();
		
		int product = calculateProduct(a, b);
		System.out.println("The product of two numbers is: "+product);
	}

}
