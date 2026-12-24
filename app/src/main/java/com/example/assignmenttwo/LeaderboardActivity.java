package com.example.assignmenttwo;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

/**
 * Shows the top five scores. The five rows are already in the XML layout; this
 * activity fills them from the Leaderboard and leaves unused rows blank.
 */
public class LeaderboardActivity extends AppCompatActivity {

    private static final int[] AVATAR_IDS = {
            R.id.iv_leaderboard_avatar1, R.id.iv_leaderboard_avatar2,
            R.id.iv_leaderboard_avatar3, R.id.iv_leaderboard_avatar4,
            R.id.iv_leaderboard_avatar5
    };
    private static final int[] NAME_IDS = {
            R.id.tv_leaderboard_name1, R.id.tv_leaderboard_name2,
            R.id.tv_leaderboard_name3, R.id.tv_leaderboard_name4,
            R.id.tv_leaderboard_name5
    };
    private static final int[] SCORE_IDS = {
            R.id.tv_leaderboard_score1, R.id.tv_leaderboard_score2,
            R.id.tv_leaderboard_score3, R.id.tv_leaderboard_score4,
            R.id.tv_leaderboard_score5
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);

        ArrayList<Player> players = Leaderboard.getInstance().getLeaderboard();

        for (int i = 0; i < AVATAR_IDS.length; i++) {
            ImageView avatar = findViewById(AVATAR_IDS[i]);
            TextView name = findViewById(NAME_IDS[i]);
            TextView score = findViewById(SCORE_IDS[i]);

            if (i < players.size()) {
                Player player = players.get(i);
                avatar.setImageDrawable(player.getPlayerAvatar());
                name.setText(player.getPlayerName() + " scored:");
                score.setText(String.valueOf(player.getPlayerScore()));
            } else {
                // Nobody has reached this place on the board yet.
                avatar.setImageDrawable(null);
                name.setText("");
                score.setText("");
            }
        }
    }
}