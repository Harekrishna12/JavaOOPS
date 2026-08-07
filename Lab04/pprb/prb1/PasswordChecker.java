public class PasswordChecker{
    public static boolean hasMinimumLength(String password) {
            return password.length() >= 8;
    }

    public static boolean hasUppercase(String password) {
            return password.matches(".*[A-Z].*");
    }

    public static boolean hasDigit(String password) {
            return password.matches(".*\\d.*");
    }

    public static boolean hasSpecialCharacter(String password) {
            return password.matches(".*[^A-Za-z0-9].*");
    }

    public static String strength(String password) {
        int count = 0;

        if (hasMinimumLength(password)) {
            count++;
        }
        if (hasUppercase(password)) {
            count++;
        }
        if (hasDigit(password)) {
            count++;
        }
        if (hasSpecialCharacter(password)) {
            count++;
        }

        if (count == 4) {
            return "Strong";
        }
        if (count >= 2) {
            return "Medium";
        }
        return "Weak";
    }
}
