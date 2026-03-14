import java.util.ArrayList;
import java.util.Scanner;

public class VotingSystem {

    private Candidate[] candidates;
    private Voter[] voters;

    public VotingSystem() {
        Scanner sc = new Scanner(System.in);

        // Input number of candidates
        System.out.print("Enter number of candidates: ");
        int n = Integer.parseInt(sc.nextLine());
        candidates = new Candidate[n];

        // Input candidate names
        for (int i = 0; i < n; i++) {
            System.out.print("Enter candidate " + (i + 1) + " name: ");
            String name = sc.nextLine();
            candidates[i] = new Candidate(name);
        }

        // Example alphanumeric voter IDs
        voters = new Voter[5]; 
        voters[0] = new Voter("voter001");
        voters[1] = new Voter("abc123");
        voters[2] = new Voter("xyz123");
        voters[3] = new Voter("user2026");
        voters[4] = new Voter("voter99");
        
    }

    // Cast vote
    public void castVote(Scanner sc) {
        System.out.print("Enter Voter ID: ");
        String id = sc.nextLine();

        Voter currentVoter = null;
        for (Voter v : voters) {
            if (v.getVoterId().equals(id)) {
                currentVoter = v;
                break;
            }
        }

        if (currentVoter == null) {
            System.out.println("Invalid Voter ID!");
            return;
        }

        if (currentVoter.isHasVoted()) {
            System.out.println("You have already voted!");
            return;
        }

        // Display candidates
        System.out.println("\nCandidates:");
        for (int i = 0; i < candidates.length; i++) {
            System.out.println((i + 1) + ". " + candidates[i].getName());
        }

        int choice = -1;
        while (true) {
            System.out.print("Choose candidate number: ");
            String input = sc.nextLine();
            if (!input.matches("\\d+")) {
                System.out.println("Invalid input! Only numbers allowed.");
                continue;
            }

            choice = Integer.parseInt(input);
            if (choice >= 1 && choice <= candidates.length) {
                break;
            } else {
                System.out.println("Invalid candidate number!");
            }
        }

        candidates[choice - 1].addVote();
        currentVoter.setHasVoted(true);
        System.out.println("Vote cast successfully!");
    }

    // Show results
    public void showResults() {
        System.out.println("\nVoting Results:");
        for (Candidate c : candidates) {
            System.out.println(c.getName() + " : " + c.getVotes() + " votes");
        }
        declareWinner();
    }

    // Declare winner with tie handling
    private void declareWinner() {
        ArrayList<String> winners = new ArrayList<>();
        int maxVotes = 0;

        for (Candidate c : candidates) {
            if (c.getVotes() > maxVotes) {
                maxVotes = c.getVotes();
                winners.clear();
                winners.add(c.getName());
            } else if (c.getVotes() == maxVotes) {
                winners.add(c.getName());
            }
        }

        if (winners.size() > 1) {
            System.out.println("Election Result: Tie between " + String.join(", ", winners));
        } else {
            System.out.println("Winner is: " + winners.get(0));
        }
    }

    // Show voter data
    public void showVoterData() {
        System.out.println("\nVoter Details:");
        for (Voter v : voters) {
            System.out.println("Voter ID: " + v.getVoterId() + " | Has Voted: " + v.isHasVoted());
        }
    }
}