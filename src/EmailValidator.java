import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class EmailValidator {
    private boolean isValidEmail;

    private boolean isValidEmail(String email, String domain) {
        String regex = "^[a-zA-Z0-9_]+@" + domain + "$";

        Pattern pattern = Pattern.compile(regex);

        Matcher matcher = pattern.matcher(email);

        return matcher.matches();
    }

    public void validateEmail(String email) {
        String domain1 = "gmail.com";
        String domain2 = "yahoo.com";
        String domain3 = "example.com";
        String domain4 = "hotmail.com";

        isValidEmail = isValidEmail(email, domain1) ||
                isValidEmail(email, domain2) ||
                isValidEmail(email, domain3) ||
                isValidEmail(email, domain4);
    }

    public boolean getIsValidEmail() {
        return isValidEmail;
    }
}
