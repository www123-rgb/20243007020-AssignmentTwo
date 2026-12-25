package com.example.assignmenttwo;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Random;

/**
 * Runs one game of Whack-a-Mole: a 30 second countdown, a mole that keeps
 * popping up in a random hole, and the scoring when the player taps it.
 */
public class GameLogic {

    private static final long MOLE_DISPLAY_TIME = 800;
    private static final long GAME_DURATION = 30000;

    private int currentScore;
    private int timeRemaining;
    private int currentMoleIndex;
    private final Handler moleHandler;
    private Runnable moleRunnable;
    private CountDownTimer gameTimer;
    private final Random random;
    private final ArrayList<Mole> moles;
    private final TextView scoreTextView;
    private final TextView timerTextView;
    private boolean isGameRunning;
    private final Context context;

    public GameLogic(Context context, ArrayList<ImageView> moleViews, TextView scoreText,
                     TextView timerText) {
        this.context = context;
        this.scoreTextView = scoreText;
        this.timerTextView = timerText;
        this.random = new Random();
        this.moleHandler = new Handler(Looper.getMainLooper());
        this.moles = new ArrayList<>();
        this.currentMoleIndex = -1;

        for (int i = 0; i < moleViews.size(); i++) {
            Mole mole = new Mole(i, moleViews.get(i));
            mole.getImageView().setOnClickListener(view -> {
                if (isGameRunning && mole.isVisible()) {
                    currentScore++;
                    updateScoreText();
                    hideMole();
                }
            });
            moles.add(mole);
        }
    }

    /** Resets the score and starts both the countdown and the mole loop. */
    public void startGame() {
        currentScore = 0;
        timeRemaining = (int) (GAME_DURATION / 1000);
        currentMoleIndex = -1;
        isGameRunning = true;
        updateScoreText();
        timerTextView.setText("Timer: " + timeRemaining);
        startTimer();
        startMoleLoop();
    }

    /** Starts the 30 second countdown. When it finishes the game is over. */
    public void startTimer() {
        gameTimer = new CountDownTimer(GAME_DURATION, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeRemaining = (int) (millisUntilFinished / 1000);
                timerTextView.setText("Timer: " + timeRemaining);
            }

            @Override
            public void onFinish() {
                timeRemaining = 0;
                timerTextView.setText("Timer: 0");
                isGameRunning = false;
                stopMoleLoop();
                if (!((Activity) context).isFinishing()) {
                    Intent intent = new Intent(context, PlayerActivity.class);
                    intent.putExtra(PlayerActivity.EXTRA_FINAL_SCORE, currentScore);
                    context.startActivity(intent);
                }
            }
        };
        gameTimer.start();
    }

    /** Shows a mole in a new random hole every MOLE_DISPLAY_TIME milliseconds. */
    private void startMoleLoop() {
        moleRunnable = new Runnable() {
            @Override
            public void run() {
                if (!isGameRunning || ((Activity) context).isFinishing()) {
                    return;
                }
                hideMole();
                showMole(random.nextInt(moles.size()));
                moleHandler.postDelayed(this, MOLE_DISPLAY_TIME);
            }
        };
        moleHandler.post(moleRunnable);
    }

    /** Stops any mole that is still scheduled from appearing. */
    private void stopMoleLoop() {
        moleHandler.removeCallbacks(moleRunnable);
        hideMole();
    }

    private void showMole(int index) {
        currentMoleIndex = index;
        moles.get(index).setVisible(true);
    }

    private void hideMole() {
        if (currentMoleIndex >= 0) {
            moles.get(currentMoleIndex).setVisible(false);
            currentMoleIndex = -1;
        }
    }

    private void updateScoreText() {
        scoreTextView.setText("Score: " + currentScore);
    }
}