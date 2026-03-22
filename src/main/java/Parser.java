import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.HashMap;

/**
 * Класс Парсер отвечает за грамматический разбор токенов и вычисление значения.
 */
public class Parser {
    private final List<Token> tokens;
    private int pos = 0;
    private final Map<String, Double> variables = new HashMap<>();
    private final Scanner scanner = new Scanner(System.in);

    public Parser(List<Token> tokens) {
        this.tokens = tokens;
    }

    /**
     * Запуск процесса вычисления.
     * @return итоговый результат выражения
     */
    public double parse() {
        return expression();
    }

    // Вспомогательный метод для получения текущего токена
    private Token peek() {
        return tokens.get(pos);
    }

    // Переход к следующему токену
    private Token eat(TokenType type) {
        Token token = peek();
        if (token.type != type) {
            throw new RuntimeException("Ожидался тип " + type + ", но найден " + token.type);
        }
        pos++;
        return token;
    }

    /**
     * Обработка сложения и вычитания (самый низкий приоритет)
     */
    private double expression() {
        double left = term();
        while (peek().type == TokenType.PLUS || peek().type == TokenType.MINUS) {
            TokenType type = peek().type;
            pos++; // Пропускаем знак
            double right = term();
            if (type == TokenType.PLUS) left += right;
            else left -= right;
        }
        return left;
    }

    /**
     * Обработка умножения и деления
     */
    private double term() {
        double left = factor();
        while (peek().type == TokenType.MUL || peek().type == TokenType.DIV) {
            TokenType type = peek().type;
            pos++; // Пропускаем знак
            double right = factor();
            if (type == TokenType.MUL) left *= right;
            else {
                if (right == 0) throw new RuntimeException("Ошибка: Деление на ноль!");
                left /= right;
            }
        }
        return left;
    }

    /**
     * Обработка чисел, скобок и переменных (самый высокий приоритет)
     */
    private double factor() {
        Token token = peek();
        if (token.type == TokenType.NUMBER) {
            eat(TokenType.NUMBER);
            return Double.parseDouble(token.value);
        } else if (token.type == TokenType.VARIABLE) {
            eat(TokenType.VARIABLE);
            return getVariableValue(token.value);
        } else if (token.type == TokenType.LPAREN) {
            eat(TokenType.LPAREN);
            double result = expression(); // Рекурсивно вычисляем то, что в скобках
            eat(TokenType.RPAREN);
            return result;
        } else if (token.type == TokenType.MINUS) {
            // Обработка унарного минуса (например, -5)
            eat(TokenType.MINUS);
            return -factor();
        }
        throw new RuntimeException("Неожиданный токен: " + token.value);
    }

    /**
     * Метод для работы с переменными. Если переменная встретилась впервые, запрашивает её у пользователя.
     */
    private double getVariableValue(String name) {
        if (!variables.containsKey(name)) {
            System.out.print("Введите значение для переменной '" + name + "': ");
            double value = scanner.nextDouble();
            variables.put(name, value);
        }
        return variables.get(name);
    }
}