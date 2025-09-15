import javax.sound.sampled.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // AUDIO player with Java (.wav. .au, .aiff)

        String filePath = "/Users/ae/Desktop/Software Development/Projects/Project 6 Java Audio player/Overboard - The Grey Room _ Golden Palms.wav";
        File file = new File(filePath);

        try(Scanner scanner = new Scanner(System.in);
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(file)
        ){

            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            String response = "";
            while(!response.equals("Q")){
                System.out.println("P = Play");
                System.out.println("S = Stop");
                System.out.println("R = Reset");
                System.out.println("Q = Quit");
                System.out.print("Enter your choice: ");
                response = scanner.nextLine().toUpperCase();

                switch(response){
                    case "P" -> clip.start();
                    case "S" -> clip.stop();
                    case "R" -> clip.setMicrosecondPosition(0);
                    case "Q" -> clip.close();
                    default -> System.out.println("Invalid choice");
                }



            }

        }
        catch (FileNotFoundException e) {
            System.out.println("File not found");
        }
        catch (LineUnavailableException e) {
            System.err.println("Unable to access Audio resource");
        }

        catch (UnsupportedAudioFileException e){
            System.out.println("Audio file is not supported");
        }
        catch (IOException e){

            System.out.println("Something went wrong");

        }
        finally{
            System.out.println("BYE!!");
        }


    }
}