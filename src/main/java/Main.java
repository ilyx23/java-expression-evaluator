import java.util.List;
import java.util.Scanner;

/**
 * Главный класс для взаимодействия с пользователем.
 */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Поддерживаются: числа, переменные, скобки, операции +, -, *, /");
        System.out.println("Введите выражение (или 'exit' для выхода):");

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("exit")) {
                break;
            }

            if (input.trim().isEmpty()) {
                continue;
            }

            try {
                // 1. Лексический анализ
                Lexer lexer = new Lexer(input);
                List<Token> tokens = lexer.tokenize();

                // 2. Парсинг и вычисление
                Parser parser = new Parser(tokens);
                double result = parser.parse();

                // 3. Вывод результата
                if (result % 1 == 0) {
                    System.out.println("Результат: " + (long) result);
                } else {
                    System.out.println("Результат: " + result);
                }

            } catch (Exception e) {
                System.err.println("Ошибка: " + e.getMessage());
            }
        }
        scanner.close();
        System.out.println("Программа завершена.");
    }
}