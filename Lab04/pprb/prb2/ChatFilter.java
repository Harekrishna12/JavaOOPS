public class ChatFilter {
    public static int addMatches(String[] logs, String keyword, StringBuilder report) {
        int counter = 0;

        for (String line : logs) {
            String[] parts = line.split(" ", 3);

            if (parts.length < 3) {
                continue;
            }

            String time = parts[0];
            String user = parts[1];
            String message = parts[2];

            if (message.toLowerCase().contains(keyword.toLowerCase())) {
                counter++;
                report.append(time).append(" ").append(user).append(": ").append(message).append("\n");
            }
        }

        return counter;
    }
}
