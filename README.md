
# Chess Engine

An Android chess app project built with GitHub Actions.

## Download

**[Download the latest Chess Engine APK](https://github.com/bubbleyt702/Chess-engine/releases/latest)**

Every successful build from the main branch publishes a new versioned release.

Version history:
- v1.0
- v1.1
- v1.2
- And so on.

Previous versions remain available on the Releases page.

## Features

- Interactive chessboard with legal moves
- PGN import
- Undo and restart
- Lichess Cloud Evaluation
- Lichess daily puzzle link

## Current limitations

- Internet is required for cloud evaluation and puzzles.
- Chess.js is loaded from a CDN.
- Move-by-move Brilliant, Great, Best, Inaccuracy, Mistake and Blunder classification is not implemented yet.
- Daily puzzles open on Lichess rather than inside the app.

## Automatic builds

GitHub Actions automatically builds the APK whenever changes are pushed to main.

To build manually:

1. Open the repository.
2. Go to Actions.
3. Select Build Chess Engine APK.
4. Press Run workflow.
5. Wait for a successful build.
6. Open Releases.
7. Download the APK from the newest release.

## Project ZIP

The workflow expects:

`ORBIT-CHESS-GitHub-Project.zip`

in the repository root.

The ZIP must contain the Android project inside `ORBIT-CHESS/`.

## Android package

`com.orbit.chess`
