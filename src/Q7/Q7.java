package Q7;

import javax.swing.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Q7 {
    public static void main(String[] args) {

        LocalTime now = LocalTime.now();

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("hh:mm:ss a");

        String time = now.format(formatter);

        JFrame frame = new JFrame();

        frame.setSize(300, 200);
        frame.setTitle(time);
        frame.setVisible(true);
    }
}