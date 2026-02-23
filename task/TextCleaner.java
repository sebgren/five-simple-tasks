package task;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TextCleaner {

    /**
     * Remove all digits from a string
     * Trim it
     * If input is not a string (or any error occurs), return empty string
     * @return Cleaned up string
     */
    public String clean_text(final String input_str) {
        try {
            Pattern pattern = Pattern.compile("\\d+");
            Matcher matcher = pattern.matcher(input_str.trim());
            return matcher.replaceAll("");
        } catch (Exception e) {
            return "";
        }

    }
}
