import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class FindHexValues {
    public static void main(String[] args) {
        String text = "Values: 0x12, 0XABC, and 0xG";

        Pattern pattern = Pattern.compile("0[xX][0-9a-fA-F]+");
        Matcher matcher = pattern.matcher(text);

        while (matcher.find()) {
            System.out.println(matcher.group());
        }
    }
}