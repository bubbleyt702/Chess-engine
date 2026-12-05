# Chess Engine

An Android chess app built from the repository's root `index.html` and packaged with Android WebView.

## Download

**[Download the latest Chess Engine APK](https://github.com/bubbleyt702/Chess-engine/releases/latest)**

Every successful build from the `main` branch publishes a new versioned release. Previous versions remain available on the Releases page.

## Features

- Interactive chessboard with legal moves
- Move history navigation: select a move or use Previous / Next
- Flip board orientation
- Evaluation bar using Lichess Cloud Evaluation
- PGN import, export, and Android share-sheet support
- Board themes: Classic, Slate, and Emerald
- Piece font styles: Classic and Clean
- Optional move sounds
- Undo and restart
- Lichess daily puzzle link

## Notes and limitations

- The five quality-of-life features above are included together in the v1.2 update.
- Internet is required for cloud evaluation, puzzles, and loading chess.js from its CDN.
- Cloud evaluations are not available for every position.
- The evaluation bar reflects the returned cloud evaluation from White's perspective.
- The app does not yet calculate reliable move-by-move Brilliant, Great, Best, Inaccuracy, Mistake, or Blunder classifications.
- Daily puzzles open on Lichess rather than being played natively inside the app.

## Automatic builds

GitHub Actions builds the APK whenever changes are pushed to `main`.

To build manually:

1. Open the repository.
2. Go to **Actions**.
3. Select **Build Chess Engine APK**.
4. Press **Run workflow**.
5. Wait for a successful build.
6. Open **Releases** and download the newest APK.

## Editing the app

Edit the root `index.html`. The build workflow automatically copies it to `app/src/main/assets/index.html` before building.

You do not need to upload or replace `ORBIT-CHESS-GitHub-Project.zip` for future interface changes. The Android project files now live directly in the repository.

## Android package

`com.orbit.chess`
