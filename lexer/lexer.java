package lexer;
import java.util.regex.*;
import java.util.ArrayList;
import java.util.List;
public class lexer {

    private String query;
    public List<Token> tokenizedArray = new ArrayList<>();
    public lexer(String query) {
         this.query=query;
    }
    public List<Token> tokenize() {
        Pattern pattern = Pattern.compile(
        "'[^']*'" +                         // strings: 'hello world'
        "|>=|<=|!=" +                       // two-character operators first
        "|[(),;=<>]" +                      // symbols/operators
        "|\\d+" +                           // numbers
        "|[a-zA-Z_][a-zA-Z0-9_]*"           // words / identifiers
    );

    Matcher matcher = pattern.matcher(query);

    while (matcher.find()) {
        String word = matcher.group();
        TokenType type = identifyToken(word);
        Token token = new Token(type, word);
        System.out.println(type);
        tokenizedArray.add(token);
    }
    return tokenizedArray;

    }
    private TokenType identifyToken(String word) {
        switch (word.toUpperCase()) {
        case "CREATE":
            return TokenType.CREATE;
        case "TABLE":
            return TokenType.TABLE;

        case "INSERT":
            return TokenType.INSERT;

        case "INTO":
            return TokenType.INTO;

        case "VALUES":
            return TokenType.VALUES;

        case "SELECT":
            return TokenType.SELECT;

        case "FROM":
            return TokenType.FROM;

        case "WHERE":
            return TokenType.WHERE;

        case "UPDATE":
            return TokenType.UPDATE;

        case "SET":
            return TokenType.SET;

        case "DELETE":
            return TokenType.DELETE;
        case "INT":
            return TokenType.INT;

        case "NUMBER":
            return TokenType.NUMBER;

        case "VARCHAR":
            return TokenType.VARCHAR;

        case "DOUBLE":
            return TokenType.DOUBLE;

        case "BOOLEAN":
            return TokenType.BOOLEAN;
        case "DATE":
            return TokenType.DATE;
    }
    switch (word) {

        case "=":
            return TokenType.EQUAL;

        case ">":
            return TokenType.GREATER;

        case "<":
            return TokenType.LESS;

        case ">=":
            return TokenType.GREATER_EQUAL;

        case "<=":
            return TokenType.LESS_EQUAL;

        case "!=":
            return TokenType.NOT_EQUAL;
        case "(":
            return TokenType.LEFT_PAREN;

        case ")":
            return TokenType.RIGHT_PAREN;

        case ",":
            return TokenType.COMMA;

        case ";":
            return TokenType.SEMICOLON;
    }
    if (word.matches("\\d+")) {
        return TokenType.NUMBER_LITERAL;
    }
    if (word.matches("[a-zA-Z_][a-zA-Z0-9_]*")) {
        return TokenType.IDENTIFIER;
    }
    throw new RuntimeException(
        "Unknown token: " + word
    );
}
    }
