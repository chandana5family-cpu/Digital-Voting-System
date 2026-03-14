import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        VotingSystem vs = new VotingSystem();

        while (true) {
            System.out.println("\n===============================");
            System.out.println("      DIGITAL VOTING SYSTEM    ");
            System.out.println("===============================");
            System.out.println("1. Cast Vote");
            System.out.println("2. View Results");
            System.out.println("3. Show Voter Data");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            String choiceInput = sc.nextLine();
            int choice = -1;
            if (choiceInput.matches("\\d+")) {
                choice = Integer.parseInt(choiceInput);
            }

            switch (choice) {
                case 1:
                    vs.castVote(sc);
                    break;
                case 2:
                    vs.showResults();
                    break;
                case 3:
                    vs.showVoterData();
                    break;
                case 4:
                    System.out.println("Exiting...");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice! Please enter 1-4.");
            }
        }
    }
}