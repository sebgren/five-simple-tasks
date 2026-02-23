package task;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PasswordValidator {
    /**
     * Patterns in order:
     * Special character
     * Digit
     * Uppercase letter
     */
    private List<Pattern> patterns = List.of(
        Pattern.compile("([^\\w\\d\\s])"),
        Pattern.compile("\\d"),
        Pattern.compile("[A-Z]")
    );

    public Boolean is_strong_password(final String password) {
        Matcher matcher;
        if (password.length() < 7) {
            return false;
        }

        //Match password against each pattern
        for (Pattern pattern : patterns) {
            matcher = pattern.matcher(password);
            if (!matcher.find()) {
                return false;
            }
        }
        return true;
    }
}
