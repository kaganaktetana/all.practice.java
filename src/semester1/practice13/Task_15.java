package semester1.practice13;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Task_15 {
    public static void main(String[] args) {

        ArrayList<String> ballots = new ArrayList<>();

        ballots.add("Анна");
        ballots.add("Олег");
        ballots.add("Марія");
        ballots.add("Анна");
        ballots.add("Олег");
        ballots.add("Анна");
        ballots.add("Іван");
        ballots.add("Марія");
        ballots.add("Анна");
        ballots.add("Олег");
        ballots.add("Марія");
        ballots.add("Анна");

        HashMap<String, Integer> tally = new HashMap<>();

        for (String candidate : ballots) {
            tally.put(candidate, tally.getOrDefault(candidate, 0) + 1);
        }

        String winner = "";
        int maxVotes = 0;

        System.out.println("Результати голосування:");

        for (Map.Entry<String, Integer> entry : tally.entrySet()) {

            String candidate = entry.getKey();
            int votes = entry.getValue();

            double percent = (double) votes / ballots.size() * 100;

            System.out.printf("%s: %d голосів (%.2f%%)%n",
                    candidate, votes, percent);

            if (votes > maxVotes) {
                maxVotes = votes;
                winner = candidate;
            }
        }

        System.out.println("\nПереможець: " + winner);
        System.out.println("Кількість голосів: " + maxVotes);
    }
}
