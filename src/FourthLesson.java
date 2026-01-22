import java.util.Random;
import java.util.Scanner;

public class FourthLesson {
    void main() {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();
        int num = 0;
        int sum = 0;

        for(int i = 1; i <= 300; i++) {
            if (i % 3 == 0 && i % 5 == 0 &&  i % 4 == 0) {
                sum += i;
            }
        }

    }
    public static void a(int n) {
        for(int i = 1; i <= 300; i++) {

        }

    }
}
