package com.example.assignmenttwo;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

/** Placeholder for the end of game screen. */
public class PlayerActivity extends AppCompatActivity {

    /** Extra used by GameLogic to pass the score that was just achieved. */
    public static final String EXTRA_FINAL_SCORE = "finalScore";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);
    }
}
