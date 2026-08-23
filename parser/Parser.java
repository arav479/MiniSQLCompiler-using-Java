package parser;
import lexer.TokenType;
import lexer.Token;
import lexer.lexer;
public class Parser {
    String Query;
    public Parser(String Query){
        this.Query = Query;
        lexer l =new lexer(Query);
        l.tokenize();
    }   
}
class test{
    public static void main(String[] args) {
        Parser p = new Parser("CREATE TABLE Students(Sno NUMBER,Name VARCHAR(20));");
        
    }
}