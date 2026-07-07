import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        LocalTime localTime = null;
        String filePath = "Two Things - Anno Domini Beats.wav";

        while (localTime == null) {
            try {
                System.out.print("Enter alarm time (HH:MM:SS): ");
                String time = scanner.nextLine();

                localTime = LocalTime.parse(time, formatter);
                System.out.println("Alarm set for " + localTime);

            } catch (DateTimeParseException e) {
                System.out.println("Invalid format");
            }
        }

        AlarmClock alarmClock = new AlarmClock(localTime, filePath, scanner);
        Thread alarmThread = new Thread(alarmClock);
        alarmThread.start();


    }
}
