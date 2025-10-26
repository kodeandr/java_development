import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int start = scanner.nextInt();
        int end = scanner.nextInt();
        boolean divisorFound = false;

        for (int i = start; i <= end && !divisorFound; i++) {
            if (i % 5 == 0) {
                System.out.println(i);
                divisorFound = true;
            }
        }

        if (!divisorFound) {
            System.out.println("Делитель не найден");
        }

        scanner.close();
    }
}