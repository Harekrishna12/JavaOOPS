import java.util.Scanner;

public class Driver {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] logs = {
            "10:05 tirth Hello bro",
            "10:06 kavya I am in class come fast",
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
