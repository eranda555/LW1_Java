package Q8;

import java.util.Scanner;

public class Q8 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence with '!': ");
        String input = sc.nextLine();

        if (input.contains("!")) {
            String[] parts = input.split("!");

            System.out.println("First part: " + parts[0].trim());
            System.out.println("Second part: " + parts[1].trim());
        } else {
            System.out.println("Invalid input! Please include '!'");
        }
    }
}