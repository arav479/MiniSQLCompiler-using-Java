import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class Parse {
    
    void findOperation(String query){
        String operation="";
        Pattern pattern = Pattern.compile(
            "\\b(SELECT|INSERT|UPDATE|DELETE|CREATE|ALTER|DROP|TRUNCATE|GRANT|REVOKE)\\b",
             Pattern.CASE_INSENSITIVE
            );
        Matcher matcher = pattern.matcher(query);
        
        while(matcher.find()){
            operation = matcher.group(1).toUpperCase();
            System.out.println(operation);   
        }    
    }
    int countTableColumns(String query){
        Pattern pattern = Pattern.compile("\\((.*?)\\)");
        Matcher matcher = pattern.matcher(query);
        if (matcher.find()) {
            String contentInsideParentheses = matcher.group(1).trim();
            if (contentInsideParentheses.isEmpty()) {
                return 0;
            }
            int commaCount = 0;
            for (char c : contentInsideParentheses.toCharArray()) {
                if (c == ',') {
                    commaCount++;
                }
            }
            return commaCount + 1;
        }
        return 0; 
    }
}

