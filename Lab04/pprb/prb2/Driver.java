import java.util.Scanner;

public class Driver {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] logs = {
            "10:05 alice Hello there",
            "10:06 bob I am in class",
            "badline"
        };

        System.out.print("Enter keyword: ");
        String keyword = input.nextLine();

        StringBuilder report = new StringBuilder();
        int counter = ChatFilter.addMatches(logs, keyword, report);

        System.out.println("Matches: " + counter);
        System.out.print(report);

        input.close();
    }
}
