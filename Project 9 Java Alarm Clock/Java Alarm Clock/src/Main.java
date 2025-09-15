import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // JAVA ALARM CLOCK

        Scanner scanner = new Scanner(System.in);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        LocalTime alarmTime = null;
        String filePath = "/Users/ae/Desktop/Software Development/Projects/Project 9 Java Alarm Clock/Overboard - The Grey Room _ Golden Palms.wav";

        while(alarmTime == null){

            try {

                System.out.print("Enter alarm time (HH:mm:ss): ");
                String inputTime = scanner.nextLine();
                alarmTime = LocalTime.parse(inputTime, formatter);
                System.out.println("Alarm set for " + alarmTime);

            }catch (DateTimeParseException e){
                System.out.println("Invalid time format. Please use HH:mm:ss ");
            }


        }

        AlarmClock alarmClock = new AlarmClock(alarmTime, filePath, scanner); // Running on a seperat thread
        Thread alarmClockThread = new Thread(alarmClock);
        alarmClockThread.start();







    }
}