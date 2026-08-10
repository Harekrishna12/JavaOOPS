import java.util.regex.Pattern;

public final class Validator {
    private Validator() {
    }

    private static final Pattern MOBILE_PATTERN = Pattern.compile("^[6-9]\\d{9}$");
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    private static final Pattern PAN_PATTERN = Pattern.compile("^[A-Z]{5}[0-9]{4}[A-Z]$");
    private static final Pattern IFSC_PATTERN = Pattern.compile("^[A-Z]{4}0[A-Z0-9]{6}$");
    private static final Pattern AMOUNT_PATTERN = Pattern.compile("^[1-9][0-9]*$");

    public static boolean isValidMobile(String input) {
        if (input == null) {
            return false;
        }
        return MOBILE_PATTERN.matcher(input.trim()).matches();
    }

    public static boolean isValidEmail(String input) {
        if (input == null) {
            return false;
        }
        return EMAIL_PATTERN.matcher(input.trim()).matches();
    }

    public static boolean isValidPan(String input) {
        if (input == null) {
            return false;
        }
        return PAN_PATTERN.matcher(input.trim().toUpperCase()).matches();
    }

    public static boolean isValidIfsc(String input) {
        if (input == null) {
            return false;
        }
        return IFSC_PATTERN.matcher(input.trim().toUpperCase()).matches();
    }

    public static boolean isValidAmount(String input) {
        if (input == null) {
            return false;
        }
        return AMOUNT_PATTERN.matcher(input.trim()).matches();
    }
}
