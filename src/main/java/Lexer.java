import java.util.ArrayList;
import java.util.List;

/**
 * Класс Лексер преобразует входную строку с выражением в список токенов.
 */
public class Lexer {
    private final String input;
    private int pos = 0; // Текущая позиция в строке

    public Lexer(String input) {
        this.input = input;
    }

    /**
     * Основной метод, который проходит по всей строке.
     * @return список найденных токенов
     */
    public List<Token> tokenize() {
        List<Token> tokens = new ArrayList<>();
        while (pos < input.length()) {
            char current = input.charAt(pos);

            if (Character.isWhitespace(current)) {
                pos++; // Игнорируем пробелы
            } else if (Character.isDigit(current)) {
                tokens.add(readNumber());
            } else if (Character.isLetter(current)) {
                tokens.add(readVariableOrFunction());
            } else if (current == '+') {
                tokens.add(new Token(TokenType.PLUS, "+"));
                pos++;
            } else if (current == '-') {
                tokens.add(new Token(TokenType.MINUS, "-"));
                pos++;
            } else if (current == '*') {
                tokens.add(new Token(TokenType.MUL, "*"));
                pos++;
            } else if (current == '/') {
                tokens.add(new Token(TokenType.DIV, "/"));
                pos++;
            } else if (current == '(') {
                tokens.add(new Token(TokenType.LPAREN, "("));
                pos++;
            } else if (current == ')') {
                tokens.add(new Token(TokenType.RPAREN, ")"));
                pos++;
            } else {
                // Если встретили непонятный символ — это ошибка
                throw new RuntimeException("Неожиданный символ: " + current);
            }
        }
        tokens.add(new Token(TokenType.EOF, "")); // Конец выражения
        return tokens;
    }

    // Вспомогательный метод для чтения чисел (включая точки для 3.14)
    private Token readNumber() {
        StringBuilder sb = new StringBuilder();
        while (pos < input.length() && (Character.isDigit(input.charAt(pos)) || input.charAt(pos) == '.')) {
            sb.append(input.charAt(pos));
            pos++;
        }
        return new Token(TokenType.NUMBER, sb.toString());
    }

    // Вспомогательный метод для чтения переменных (например, "x", "abc")
    private Token readVariableOrFunction() {
        StringBuilder sb = new StringBuilder();
        while (pos < input.length() && Character.isLetterOrDigit(input.charAt(pos))) {
            sb.append(input.charAt(pos));
            pos++;
        }
        return new Token(TokenType.VARIABLE, sb.toString());
    }
}