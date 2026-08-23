package parser;
import lexer.Token;
import lexer.TokenType;
import java.util.List;
public class CreateStatement {

    private final List<Token> tokens;
    private int current = 0;

    public CreateStatement(List<Token> tokens) {
        this.tokens = tokens;
    }

    public void parse() {
        consume(TokenType.CREATE);
        consume(TokenType.TABLE);
        Token tableName = consume(TokenType.IDENTIFIER);

        System.out.println(
                "Table Name: " + tableName.getValue()
        );
        consume(TokenType.LEFT_PAREN);
        Token columnName = consume(TokenType.IDENTIFIER);
        Token dataType = advance();
        System.out.println(
                "Column: " +
                columnName.getValue() +
                " -> " +
                dataType.getValue()
        );
        consume(TokenType.RIGHT_PAREN);
        consume(TokenType.SEMICOLON);
    }
    private Token consume(TokenType expectedType) {
        Token token = tokens.get(current);
        if (token.getType() != expectedType) {
            throw new RuntimeException(
                    "Expected " + expectedType +
                    " but found " + token.getType()
            );
        }
        current++;
        return token;
    }
    private Token advance() {
        return tokens.get(current++);
    }
}