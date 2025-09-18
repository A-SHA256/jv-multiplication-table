import java.util.Scanner;

public class Input {
    private final Scanner scanner = new Scanner(System.in);
    public int getInput() {
        while (true) {
            System.out.print("Enter a number between 1 and 10: ");
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input");
                scanner.next();
                continue;
            }
            return scanner.nextInt();
        }
    }
}
