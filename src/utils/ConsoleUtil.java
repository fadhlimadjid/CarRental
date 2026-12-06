package utils;

import java.util.Scanner;

public class ConsoleUtil {

    private final Scanner scanner;

    public ConsoleUtil(Scanner scanner) {
        if (scanner == null) {
            throw new IllegalArgumentException("Scanner cannot be null.");
        }

        this.scanner = scanner;
    }

    public static void PrintWithSpacing(String content) {
        System.out.print("  " + content);
    }

    public static void PrintlnWithSpacing(String content) {
        System.out.println("  " + content);
    }

    public String readLine() {
        return scanner.nextLine().trim();
    }

    public void pause(String message) {
        PrintWithSpacing(message);
        scanner.nextLine();
    }
}
