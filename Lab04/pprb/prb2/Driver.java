import java.util.Scanner;

public class Driver {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] logs = {
            "10:56 tirth Hello bro",
            "13:06 kavya I am in class come fast",
            "17:50 hareii i have to go home as fast as possible",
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
