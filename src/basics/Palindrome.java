package basics;

import java.util.Scanner;

public class Palindrome {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a word: ");
		String word = sc.nextLine();
		String reversed = new StringBuilder(word).reverse().toString();
		System.out.println(word.equalsIgnoreCase(reversed) ? "Palindrome" : "Not a palindrome");
		sc.close();
		
	}
}
		
	/*	or
		String word = sc.nextLine().toLowerCase();

        int left = 0, right = word.length() - 1;
        boolean palindrome = true;

        while (left < right) {
            if (word.charAt(left) != word.charAt(right)) {
                palindrome = false;
                break;
            }
            left++;
            right--;
        }

        System.out.println(palindrome ? "Palindrome" : "Not a palindrome");
        sc.close();
	*/
