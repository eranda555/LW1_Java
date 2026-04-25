package Q2;

import javax.swing.*;
import java.util.Scanner;
import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the first name: ");
        String first = sc.nextLine();

        System.out.print("Enter the last name: ");
        String last = sc.nextLine();

        JFrame frame = new JFrame();
        frame.setSize(400,300);
        frame.setTitle(first+" "+last);
        frame.setVisible(true);

    }
}
