import java.util.Scanner;

public class Input {
    private final Scanner scanner;
    public Input() {
        scanner = new Scanner(System.in);
    }
    public String getValidString(String message) {
        String input;
        while (true) {
            System.out.print(message + ": ");
            input = scanner.nextLine().trim();
            if(input.isEmpty()) System.out.println("Input must not be empty!");
            else break;
        }
        return input;
    }
    public int getInt(String message, int min, int max) {
        int n;
        while (true) {
            System.out.print(message + ": ");
            if (scanner.hasNextInt()) {
                n = scanner.nextInt();
                if(n <= max && n >= min) break;
                else System.out.printf("Number must be between %d and %d!\n", min, max);
            } else {
                scanner.nextLine();
                System.out.println("Must be a number!");
            }
        }
        if(scanner.hasNextLine()) scanner.nextLine();
        return n;
    }
    public void close() {
        scanner.close();
    }
}