import javax.sound.sampled.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.time.LocalTime;
import java.util.Scanner;

public class AlarmClock implements Runnable {

    private final LocalTime alarmTime;
    private final String filePath;
    private final Scanner scanner;

    AlarmClock(LocalTime alarmTime, String filePath, Scanner scanner) {
        this.alarmTime = alarmTime;
        this.filePath = filePath;
        this.scanner = scanner;
    }


    @Override
    public void run() {

        while (LocalTime.now().isBefore(alarmTime)) {

            try {
                Thread.sleep(1000);
                LocalTime now = LocalTime.now();
                System.out.printf("\r%02d:%02d:%02d", now.getHour(), now.getMinute(), now.getSecond()); // \r help to update in place
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted");
            }


        }

        System.out.println("\n* ALARM NOICES *");
        playSound(filePath);

    }

    private void playSound(String filePath) {

        File file = new File(filePath);
        try (AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(file);){

            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            clip.start();

            System.out.print("Press enter to stop the alarm now...");
            scanner.nextLine();
            clip.stop();


            scanner.close();




        } catch (UnsupportedAudioFileException e) {
            System.out.println("Unsupported Audio File format");
        } catch (IOException e) {
            System.out.println("Error reading Audio File");
        } catch (LineUnavailableException e) {
            System.out.println("Audio is Unavailable");
        }
    }




}