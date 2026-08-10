public final class StatementFormatter {
    private StatementFormatter() {
    }

    public static String buildStatement(Account account) {
        if (account == null) {
            throw new IllegalArgumentException("Account cannot be null.");
        }

        StringBuilder builder = new StringBuilder();
        builder.append("MiniBank Account Statement\n");
        builder.append("========================\n");
        builder.append("Account Number : ").append(account.getAccountNumber()).append("\n");
        builder.append("Owner Name     : ").append(account.getOwnerName()).append("\n");
        builder.append("Balance        : ").append(account.getBalance()).append("\n");
        builder.append("Status         : ").append(account.isActive() ? "Active" : "Inactive");
        return builder.toString();
    }
}
