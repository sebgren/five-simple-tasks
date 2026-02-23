package task;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class EmailMasker {

    /**
     * Remove all digits from a string
     * Trim it
     * If input is not a string (or any error occurs), return empty string
     * @return Cleaned up string
     */
    public String mask_email(final String input_str) {
        Pattern pattern = Pattern.compile("(?<=.).*(?=@)");
        Matcher matcher = pattern.matcher(input_str);
        if (matcher.find()) {
            return matcher.replaceFirst("***");
        }
        return "Invalid Input";
    }
}
