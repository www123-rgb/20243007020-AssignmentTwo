package com.example.assignmenttwo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Home screen of Whack-a-Mole. "Play Game" opens the game and "Leaderboard"
 * opens the high score table.
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    /** Called by the "Play Game" button. */
    public void onClickPlay(View view) {
        startActivity(new Intent(this, GameActivity.class));
    }

    /** Called by the "Leaderboard" button. */
    public void onClickLeaderboard(View view) {
        startActivity(new Intent(this, LeaderboardActivity.class));
    }
}