import java.util.*;

class Player {
    private int playerId;
    private String playerName;
    private int runs;
    private String playerType;
    private String matchType;

    // Parameterized Constructor
    public Player(int playerId, String playerName, int runs, String playerType, String matchType) {
        this.playerId = playerId;
        this.playerName = playerName;
        this.runs = runs;
        this.playerType = playerType;
        this.matchType = matchType;
    }

    // Getters and Setters
    public int getPlayerId() {
        return playerId;
    }

    public void setPlayerId(int playerId) {
        this.playerId = playerId;
    }

    public String getPlayerName() {
        return playerName;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public int getRuns() {
        return runs;
    }

    public void setRuns(int runs) {
        this.runs = runs;
    }

    public String getPlayerType() {
        return playerType;
    }

    public void setPlayerType(String playerType) {
        this.playerType = playerType;
    }

    public String getMatchType() {
        return matchType;
    }

    public void setMatchType(String matchType) {
        this.matchType = matchType;
    }
}

public class Solution {

    public static int findPlayerWithLowestRuns(Player[] players, String playerType) {
        int min = Integer.MAX_VALUE;
        boolean found = false;

        for (Player p : players) {
            if (p.getPlayerType().equalsIgnoreCase(playerType)) {
                if (p.getRuns() < min) {
                    min = p.getRuns();
                    found = true;
                }
            }
        }

        if (found) return min;
        return 0;
    }

    public static Player[] findPlayerByMatchType(Player[] players, String matchType) {
        List<Player> list = new ArrayList<>();

        for (Player p : players) {
            if (p.getMatchType().equalsIgnoreCase(matchType)) {
                list.add(p);
            }
        }

        if (list.size() == 0) return null;

        // sort in descending order of playerId
        Collections.sort(list, new Comparator<Player>() {
            public int compare(Player a, Player b) {
                return b.getPlayerId() - a.getPlayerId();
            }
        });

        return list.toArray(new Player[list.size()]);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Player[] players = new Player[4];

        for (int i = 0; i < 4; i++) {
            int id = sc.nextInt();
            sc.nextLine(); // consume newline
            String name = sc.nextLine();
            int runs = sc.nextInt();
            sc.nextLine();
            String playerType = sc.nextLine();
            String matchType = sc.nextLine();

            players[i] = new Player(id, name, runs, playerType, matchType);
        }

        String searchPlayerType = sc.nextLine();
        String searchMatchType = sc.nextLine();

        // Method 1
        int result1 = findPlayerWithLowestRuns(players, searchPlayerType);
        if (result1 > 0) {
            System.out.println(result1);
        } else {
            System.out.println("No such player");
        }

        // Method 2
        Player[] result2 = findPlayerByMatchType(players, searchMatchType);
        if (result2 != null) {
            for (Player p : result2) {
                System.out.println(p.getPlayerId());
            }
        } else {
            System.out.println("No Player with given matchType");
        }
    }
}