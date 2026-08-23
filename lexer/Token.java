package lexer;

public class Token {
    TokenType type;
    String value;

    public Token(TokenType type,String value){
        this.type =type;
        this.value =value;
    }

    TokenType getType(){
        return type;
    }
    String getValue(){
        return value;
    }
}
