package parser;
import lexer.TokenType;
import lexer.Token;
import lexer.lexer;
import java.util.List;
public class Parser {
    String Query;
    public Parser(String Query){
        this.Query = Query;
        lexer l =new lexer(Query);
        List<Token> tokens=l.tokenize();
        new CreateStatement(tokens).parse();
    }   
}
class test{
    public static void main(String[] args) {
        Parser p = new Parser("CREATE TABLE Students(Sno NUMBER,Marks Number);");
    }
}