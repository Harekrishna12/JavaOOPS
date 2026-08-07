public class Driver{
    public static void main(String[] args) {
        String[] passwords = {"abc", "abcdefgh", "Abcdefgh", "Abcd1234", "Abcd1234!"};

        for (String pass : passwords) {
            System.out.println("Password: " + pass);
            System.out.println("Length >= 8: " + PasswordChecker.hasMinimumLength(pass));
            System.out.println("Contains uppercase: " + PasswordChecker.hasUppercase(pass));
            System.out.println("Contains digit: " + PasswordChecker.hasDigit(pass));
            System.out.println("Contains special character: " + PasswordChecker.hasSpecialCharacter(pass));
            System.out.println("Strength: " + PasswordChecker.strength(pass));
            System.out.println();
        }
    }
}
