
import java.util.Arrays;
import java.util.Comparator;

class Main {

    static void rankPlayers(String[] players, int[] scores) {

        if (players.length != scores.length) {
            throw new IllegalArgumentException("Invalid arrays");
        }

        Integer[] index = new Integer[players.length];

        for (int i = 0; i < index.length; i++) {
            index[i] = i;
        }

        Arrays.sort(index, (a, b) -> {
            int result = Integer.compare(scores[b], scores[a]);

            if (result == 0) {
                return players[a].compareToIgnoreCase(players[b]);
            }

            return result;
        });

        String[] sorted = new String[players.length];
        int[] sortedScores = new int[scores.length];

        for (int i = 0; i < index.length; i++) {
            sorted[i] = players[index[i]];
            sortedScores[i] = scores[index[i]];
        }

        System.arraycopy(sorted, 0, players, 0, players.length);
    }

    public static void main(String[] args) {

        String[] players = {"Rahul", "ajay", "Kumar", "Bala", "Arun"};
        int[] scores = {90, 95, 90, 85, 95};

        rankPlayers(players, scores);

        for (int i = 0; i < players.length; i++) {
            System.out.println(players[i]);
        }
    }
}
