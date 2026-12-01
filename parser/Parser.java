package parser;
import lexer.TokenType;
import lexer.Token;
import lexer.lexer;
import java.util.List;
import parser.Statement;;
public class Parser {
    String Query;
    public Parser(String Query){
        this.Query = Query;
        lexer l =new lexer(Query);
        List<Token> tokens=l.tokenize();
        CreateStatement createStmt = new CreateStatement(tokens);
        createStmt.parse();
        for (Column column : createStmt.columns) {
            System.out.println(column.getColumnName().getValue());
            System.out.println(column.getColumnDatatype().getValue());
            }
    }   
}
class test{
    public static void main(String[] args) {
        Parser p = new Parser("CREATE TABLE Students(Sno NUMBER,Marks Number);");
    }
}