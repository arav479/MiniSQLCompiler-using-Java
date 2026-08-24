package parser;
import lexer.Token;
import lexer.TokenType;
import java.util.List;
public class CreateStatement {

    private final List<Token> tokens;
    private int current = 0;

    public CreateStatement(List<Token> tokens) {
        if (tokens == null) {
            throw new IllegalArgumentException("Tokens cannot be null");
        }
        this.tokens = tokens;
    }

    public void parse() {
        consume(TokenType.CREATE);
        consume(TokenType.TABLE);
        Token tableName = consume(TokenType.IDENTIFIER);

        System.out.println("Table Name: " + tableName.getValue());
        consume(TokenType.LEFT_PAREN);

        if (check(TokenType.RIGHT_PAREN)) {
            throw error("A CREATE TABLE statement needs at least one column");
        }
        while (true) {
            Token columnName = consume(TokenType.IDENTIFIER);
            Token dataType = consumeDataType();
            System.out.println("Column: " + columnName.getValue()
                    + " -> " + dataType.getValue());
            if (match(TokenType.LEFT_PAREN)) {
                consume(TokenType.NUMBER_LITERAL);
                consume(TokenType.RIGHT_PAREN);
            }
            if (match(TokenType.COMMA)) {
                if (check(TokenType.RIGHT_PAREN)) {
                    throw error("Expected a column definition after ','");
                }
                continue;
            }
            if (check(TokenType.RIGHT_PAREN)) {
                break;
            }
            throw error("Expected ',' or ')' after column definition");
        }
        consume(TokenType.RIGHT_PAREN);
        consume(TokenType.SEMICOLON);
        if (!isAtEnd()) {
            throw error("Unexpected token after ';'");
        }
    }

    private Token consumeDataType() {
        if (isAtEnd()) {
            throw error("Expected a data type after column name");
        }

        Token token = peek();
        if (token.getType() == TokenType.INT
                || token.getType() == TokenType.NUMBER
                || token.getType() == TokenType.VARCHAR
                || token.getType() == TokenType.DOUBLE
                || token.getType() == TokenType.BOOLEAN
                // Custom user-defined types are lexed as identifiers.
                || token.getType() == TokenType.IDENTIFIER) {
            return advance();
        }
        throw error("Expected a data type but found " + token.getType());
    }

    private Token consume(TokenType expectedType) {
        if (isAtEnd()) {
            throw error("Expected " + expectedType + " but reached the end of the statement");
        }

        Token token = peek();
        if (token.getType() != expectedType) {
            throw error("Expected " + expectedType + " but found " + token.getType());
        }
        current++;
        return token;
    }

    private boolean match(TokenType type) {
        if (!check(type)) {
            return false;
        }
        current++;
        return true;
    }

    private boolean check(TokenType type) {
        return !isAtEnd() && peek().getType() == type;
    }

    private boolean isAtEnd() {
        return current >= tokens.size();
    }

    private Token peek() {
        return tokens.get(current);
    }

    private Token advance() {
        if (isAtEnd()) {
            throw error("Unexpected end of statement");
        }
        return tokens.get(current++);
    }

    private RuntimeException error(String message) {
        String location = isAtEnd()
                ? " at end of statement"
                : " near '" + peek().getValue() + "'";
        return new RuntimeException(message + location);
    }
}
