/**
 * Перечисление типов лексем, которые могут встретиться в математическом выражении
 */
public enum TokenType {
    NUMBER,
    PLUS,
    MINUS,
    MUL,
    DIV,
    LPAREN,
    RPAREN,
    VARIABLE, // Имя переменной (например, x)
    EOF       // Конец выражения (End Of File)
}
