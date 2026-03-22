/**
 * Класс, представляющий отдельную лексему (токен).
 * Хранит информацию о типе токена и его текстовом значении.
 */
public class Token {
    public TokenType type;
    public String value;

    /**
     * Конструктор для создания токена.
     * @param type тип лексемы
     * @param value строковое представление
     */
    public Token(TokenType type, String value) {
        this.type = type;
        this.value = value;
    }

    @Override
    public String toString() {
        return "Token{" + type + ": '" + value + "'}";
    }
}