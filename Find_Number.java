import java.util.Random;
import java.util.Scanner;

public class Find_Number {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int secretNumber = random.nextInt(100) + 1;
        int guess;
        int attempts = 0;

        System.out.println("Hãy đoán số từ 1 đến 100: ");

        while (true) {
            System.out.println("Số bạn đoán: ");
            guess = scanner.nextInt();
            attempts++;

            if (guess < secretNumber) {
                System.out.println("Số bạn đoán nhỏ hơn!");
            } else if (guess > secretNumber) {
                System.out.println("Số bạn đoán lớn hơn!");
            } else {
                System.out.println("Đúng rồi! Bạn đã đoán đúng sau " + attempts + " lần thử.");
                break;
            }
        }

        scanner.close();

    }
}
