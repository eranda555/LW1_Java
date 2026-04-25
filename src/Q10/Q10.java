package Q10;

import java.util.Scanner;

public class Q10 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a word: ");
        String str = sc.nextLine();

        int mid = str.length() / 2;

        System.out.println("Middle character: " + str.charAt(mid));
    }
}