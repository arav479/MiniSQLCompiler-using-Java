package parser;
import lexer.Token;
import lexer.TokenType;
import java.util.List;
public class InsertStatement extends Statement{

    public InsertStatement(List<Token> tokens){
        super(tokens);
    }
    @Override
    public void parse(){
            consume(TokenType.INSERT);
            consume(TokenType.INTO);
            Token tablename = consume(TokenType.IDENTIFIER);
            consume(TokenType.LEFT_PAREN);
            if (check(TokenType.RIGHT_PAREN)) {
                throw error("A values are missing to insert");
            }
            while(true){
                Token 

                
            }

        }
    }

