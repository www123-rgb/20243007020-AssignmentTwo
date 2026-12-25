# COMPX202 / Y05853 - Assignment Two

Whack-a-Mole: an Android version of the arcade game. A mole pops up in a
random hole every 0.8 seconds for 30 seconds; tapping it while it is showing
scores a point. When the timer runs out the player enters a name, picks an
avatar colour and the score goes onto a top-five leaderboard.

Built with Android Studio (Empty Views Activity, Java, minimum API 24).

## How it is put together

| Piece | Where |
|---|---|
| Home layout | `res/layout/activity_main.xml` |
| Game layout | `res/layout/activity_game.xml` |
| End of game layout | `res/layout/activity_player.xml` |
| Leaderboard layout | `res/layout/activity_leaderboard.xml` |
| One hole (index, image, visibility) | `Mole.java` |
| One finished game (name, avatar, score) | `Player.java` |
| Top five scores, kept in memory | `Leaderboard.java` (singleton) |
| Timer, mole loop and scoring | `GameLogic.java` |
| Avatar images | `res/drawable/img_grey_mole.png` ... `img_pink_mole.png` |

## Screens

- **MainActivity** - banner image, a Play Game button and a Leaderboard button.
- **GameActivity** - logo and timer/score row above a 3x3 grid of holes. It
  builds a `GameLogic` with the nine hole views and starts the game.
- **PlayerActivity** - shows the score that was just achieved, an `EditText`
  for the name, a `RadioGroup` of six avatar colours and a Submit button.
  Submitting adds a `Player` to the leaderboard.
- **LeaderboardActivity** - five rows filled from `Leaderboard`, highest score
  first. Rows with no player yet are left blank.

GameActivity and PlayerActivity are marked `android:noHistory="true"` in the
manifest, so leaving them removes them from the back stack.

## Game play

`GameLogic` uses a `Handler` to show a mole in a random hole every
`MOLE_DISPLAY_TIME` (800 ms), a `CountDownTimer` for the 30 second round and
`Mole.setVisible` to swap the hole image between `img_without_mole` and
`img_with_mole`. Each hole's click listener only scores when that mole is
currently visible, so a mole can be hit once. When the countdown finishes the
mole loop is stopped and PlayerActivity is opened with the score.

## History

The repository is committed part by part (A-I), one feature per commit, so
the history shows how the app was built up.