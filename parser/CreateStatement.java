package parser;
import lexer.Token;
import lexer.TokenType;
import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;

public class CreateStatement extends Statement{
    public CreateStatement(List<Token> tokens) {
        super(tokens);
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
            

            columns.add(new Column(columnName,dataType));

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
        Iterator<Column> iterator = columns.iterator();
        do {
            
             Column value = iterator.next();
             value=iterator.next();
             System.out.println(value.getColumnName().getValue());
             System.out.println(value.getColumnDatatype().getValue());
             
        } while (iterator.hasNext());
        consume(TokenType.RIGHT_PAREN);
        consume(TokenType.SEMICOLON);
        if (!isAtEnd()) {
            throw error("Unexpected token after ';'");
        }
    }    
}
