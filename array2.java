
import java.util.Arrays;
import java.util.Comparator;

class Array2 {

    public static void rankPlayers(String[] players, int[] scores) {

        if (players.length != scores.length) {
            throw new IllegalArgumentException("Array lengths must be equal");
        }

        Integer[] indexes = new Integer[players.length];

        
        for (int i = 0; i < players.length; i++) {
            indexes[i] = i;
        }

        
        Arrays.sort(indexes, new Comparator<Integer>() {

            public int compare(Integer a, Integer b) {

                int result = Integer.compare(scores[b], scores[a]);

                
                if (result == 0) {
                    return players[a].compareToIgnoreCase(players[b]);
                }

                return result;
            }
        });

        
        String[] sortedPlayers = new String[players.length];

        for (int i = 0; i < indexes.length; i++) {
            sortedPlayers[i] = players[indexes[i]];
        }

      
        System.arraycopy(sortedPlayers, 0, players, 0, players.length);
    }

    public static void main(String[] args) {

        String[] players = {"Naveen", "Arun", "bala", "Kumar"};

        int[] scores = {90, 80, 90, 70};

        rankPlayers(players, scores);

        System.out.println("Player Rankings:");

        for (int i = 0; i < players.length; i++) {
            System.out.println(players[i] + " - " + scoresForPlayer(i, players, scores));
        }
    
    public static int scoresForPlayer(int rank, String[] players, int[] scores) {
    
        return 0;
    }
}
