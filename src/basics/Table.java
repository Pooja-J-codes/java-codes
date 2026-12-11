package basics;

import java.util.Scanner;

public class Table {

	public static void product(int n) {
		if (n < 0) {
			System.out.println("Invalid Number");
			return;
		}
		for (int i = 1; i <= 10; i++) {
			int num= n * i ;
			System.out.println(n +" * "+ i +" = "+num);
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number: ");
		int n = sc.nextInt();
		product(n);
	}
}
