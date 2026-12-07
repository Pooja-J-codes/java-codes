package basics;

import java.util.Scanner;

public class UserInput {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

		int a = sc.nextInt();
		int b = sc.nextInt();
		int sum = a + b;
		int diff = a - b;
		int mul = a * b;
		float div = a / b;
		System.out.println(sum);
		System.out.println(diff);
		System.out.println(mul);
		System.out.println(div);

	}

}

