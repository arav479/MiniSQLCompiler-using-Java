package lexer;

public enum TokenType {

    // Keywords
    CREATE,
    TABLE,
    INSERT,
    INTO,
    VALUES,
    SELECT,
    FROM,
    WHERE,
    UPDATE,
    SET,
    DELETE,

    // Data types
    INT,
    NUMBER,
    VARCHAR,
    DOUBLE,
    BOOLEAN,
    DATE,

    // Literals
    IDENTIFIER,
    NUMBER_LITERAL,
    STRING,

    // Operators
    EQUAL,
    GREATER,
    LESS,
    GREATER_EQUAL,
    LESS_EQUAL,
    NOT_EQUAL,

    // Symbols
    LEFT_PAREN,
    RIGHT_PAREN,
    COMMA,
    SEMICOLON,

    EOF
}
