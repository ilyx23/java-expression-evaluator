import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Тесты для проверки правильности работы Лексера.
 */
public class LexerTest {

    @Test
    void testTokenizeSimpleExpression() {
        Lexer lexer = new Lexer("2 + 3 * x");
        List<Token> tokens = lexer.tokenize();

        // Проверяем количество (2, +, 3, *, x + EOF = 6 токенов)
        assertEquals(6, tokens.size());

        // Проверяем типы по порядку
        assertEquals(TokenType.NUMBER, tokens.get(0).type);
        assertEquals(TokenType.PLUS, tokens.get(1).type);
        assertEquals(TokenType.NUMBER, tokens.get(2).type);
        assertEquals(TokenType.MUL, tokens.get(3).type);
        assertEquals(TokenType.VARIABLE, tokens.get(4).type);
        assertEquals(TokenType.EOF, tokens.get(5).type);
    }

    @Test
    void testInvalidCharacter() {
        Lexer lexer = new Lexer("2 @ 3");
        // Проверяем, что на символ @ лексер выбросит ошибку
        assertThrows(RuntimeException.class, lexer::tokenize);
    }
}