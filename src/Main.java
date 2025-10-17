import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Input input = new Input();
        Settings settings = Settings.load("settings.ser");
        boolean run = true;
        do {
            System.out.println("--- Settings ---");
            System.out.println("0) Exit");
            System.out.printf("1) Set Language (%s)\n", settings.getLanguage());
            System.out.printf("2) Set Theme (%s)\n", settings.getTheme());
            System.out.printf("3) Set Volume (%d)\n", settings.getVolume());
            switch (input.getValidString("Choice").charAt(0)) {
                case '0' -> run = false;
                case '1' -> settings.setLanguage(input.getValidString("Language Name"));
                case '2' -> settings.setTheme(input.getValidString("Theme Name"));
                case '3' -> settings.setVolume(input.getInt("Volume", 0, 100));
                default -> System.out.println("Invalid command");
            }
        } while (run);
        System.out.println("Goodbye!");
        input.close();
        settings.save();
    }
}
