package com.example.assignmenttwo;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

/**
 * End of game screen. Shows the score the player has just finished with and
 * lets them enter a name and choose an avatar colour before submitting.
 */
public class PlayerActivity extends AppCompatActivity {

    /** Extra used by GameLogic to pass the score that was just achieved. */
    public static final String EXTRA_FINAL_SCORE = "finalScore";

    /** Avatar images in the same order as the radio buttons in the layout. */
    private static final int[] AVATAR_DRAWABLES = {
            R.drawable.img_grey_mole,
            R.drawable.img_blue_mole,
            R.drawable.img_orange_mole,
            R.drawable.img_green_mole,
            R.drawable.img_purple_mole,
            R.drawable.img_pink_mole
    };

    private TextView tv_playerscore;
    private EditText et_playername;
    private RadioGroup rg_avatar;
    private int finalScore;
    private Leaderboard leaderboardInstance;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

        tv_playerscore = findViewById(R.id.tv_playerscore);
        et_playername = findViewById(R.id.et_playername);
        rg_avatar = findViewById(R.id.rg_avatar);

        finalScore = getIntent().getIntExtra(EXTRA_FINAL_SCORE, 0);
        tv_playerscore.setText("Score: " + finalScore);

        leaderboardInstance = Leaderboard.getInstance();
    }

    /**
     * Called by the Submit button. Adds the player to the leaderboard and opens
     * the leaderboard screen.
     */
    public void onclickSubmit(View view) {
        String playerName = et_playername.getText().toString().trim();
        int checkedRadioId = rg_avatar.getCheckedRadioButtonId();

        if (playerName.isEmpty()) {
            Toast.makeText(this, "Please enter your name", Toast.LENGTH_SHORT).show();
            return;
        }
        if (checkedRadioId == -1) {
            Toast.makeText(this, "Please choose an avatar colour", Toast.LENGTH_SHORT).show();
            return;
        }

        int colourIndex = rg_avatar.indexOfChild(findViewById(checkedRadioId));
        Drawable avatar = ContextCompat.getDrawable(this, AVATAR_DRAWABLES[colourIndex]);

        leaderboardInstance.updateLeaderboard(new Player(playerName, avatar, finalScore));
        startActivity(new Intent(this, LeaderboardActivity.class));
    }
}