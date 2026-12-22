package com.example.assignmenttwo;

import java.util.ArrayList;
import java.util.Collections;

/**
 * Singleton that holds the best five scores. Everything that needs the
 * leaderboard goes through Leaderboard.getInstance().
 */
public class Leaderboard {

    private static Leaderboard leaderboardInstance;
    private final ArrayList<Player> leaderboard;
    private static final int MAX_LEADERBOARD_SIZE = 5;

    private Leaderboard() {
        leaderboard = new ArrayList<>();
    }

    public static Leaderboard getInstance() {
        if (leaderboardInstance == null) {
            leaderboardInstance = new Leaderboard();
        }
        return leaderboardInstance;
    }

    /**
     * Adds the new player to the board, sorts it from the highest score to the
     * lowest and drops anything below the top five.
     */
    public void updateLeaderboard(Player newPlayer) {
        leaderboard.add(newPlayer);
        Collections.sort(leaderboard,
                (first, second) -> Integer.compare(second.getPlayerScore(), first.getPlayerScore()));
        while (leaderboard.size() > MAX_LEADERBOARD_SIZE) {
            leaderboard.remove(leaderboard.size() - 1);
        }
    }

    public ArrayList<Player> getLeaderboard() {
        return leaderboard;
    }
}