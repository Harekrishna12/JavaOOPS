public final class CommandParser {
    private CommandParser() {
    }

    public static Command parse(String line) {
        if (line == null || line.trim().isEmpty()) {
            throw new IllegalArgumentException("Command cannot be empty.");
        }

        String[] parts = line.trim().split("\\s+");
        if (parts.length != 3) {
            throw new IllegalArgumentException("Invalid command format. Expected: TYPE ACCOUNT AMOUNT");
        }

        TransactionType type;
        try {
            type = TransactionType.valueOf(parts[0].trim().toUpperCase());
        } catch (IllegalArgumentException exception) {
            throw new IllegalArgumentException("Unknown transaction type: " + parts[0], exception);
        }

        String accountNumber = parts[1].trim();
        String amountText = parts[2].trim();

        if (!Validator.isValidAmount(amountText)) {
            throw new IllegalArgumentException("Amount must be a positive whole number.");
        }

        long amount = Long.parseLong(amountText);
        return new Command(type, accountNumber, amount);
    }
}
