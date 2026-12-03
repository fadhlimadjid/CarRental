import handlers.MenuHandler;
import java.util.Scanner;
import utils.ConsoleUtil;

public class Main {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            ConsoleUtil console = new ConsoleUtil(scanner);

            MenuHandler menuHandler = new MenuHandler(console);
            menuHandler.run();
        }
    }
}
