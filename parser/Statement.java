package parser;
import java.util.List;
import lexer.Token;
import lexer.TokenType;
import java.util.ArrayList;

class Column{
    public final Token name;
    public final Token dataType;
    public ArrayList<Column> columns = new ArrayList<>();


    public Column(Token name, Token dataType){
        this.name = name;
        this.dataType = dataType;
    }
    Token getColumnName(){
        return name;
    }
    Token getColumnDatatype(){
        return dataType;
    }
}
abstract class Statement {
    protected List<Token> tokens;
    protected int current =0;  

    protected Statement(List<Token> tokens) {
        this.tokens = tokens;
    }

    protected Token consumeDataType() {
        if (isAtEnd()) {
            throw error("Expected a data type after column name");
        }

        Token token = peek();
        if (token.getType() == TokenType.INT
                || token.getType() == TokenType.NUMBER
                || token.getType() == TokenType.VARCHAR
                || token.getType() == TokenType.DATE
                || token.getType() == TokenType.BOOLEAN
                // Custom user-defined types are lexed as identifiers.
                || token.getType() == TokenType.IDENTIFIER) {
            return advance();
        }
        throw error("Expected a data type but found " + token.getType());
    }

    protected Token consume(TokenType expectedType) {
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

    protected boolean match(TokenType type) {
        if (!check(type)) {
            return false;
        }
        current++;
        return true;
    }
    protected boolean check(TokenType type) {
        return !isAtEnd() && peek().getType() == type;
    }
    protected boolean isAtEnd() {
        return current >= tokens.size();
    }
    protected Token peek() {
        return tokens.get(current);
    }
    protected Token advance() {
        if (isAtEnd()) {
            throw error("Unexpected end of statement");
        }
        return tokens.get(current++);
    }

    protected RuntimeException error(String message) {
        String location = isAtEnd()
                ? " at end of statement"
                : " near '" + peek().getValue() + "'";
        return new RuntimeException(message + location);
    }
     public abstract void parse();
}
