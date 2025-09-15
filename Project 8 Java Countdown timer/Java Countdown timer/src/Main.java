import java.util.Scanner;
import java.util.Timer;
import java.util.TimerTask;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // Java COUNTDOWN TIMER PROGRAM

        Scanner scanner = new Scanner(System.in);
        System.out.print("ENter # of seconds to count from: ");
        int response = scanner.nextInt();


        Timer timer = new Timer();
        TimerTask timerTask = new TimerTask() {

            int cout=response;
            @Override
            public void run() {
                System.out.println(cout);
                cout--;
                if(cout < 0){
                    System.out.println("HAPPY NEW YEAR");
                    timer.cancel();
                }

            }
        };

        timer.schedule(timerTask,0,1000);

    }
}