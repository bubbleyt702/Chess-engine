# ORBIT CHESS

A starter Android APK project for Redmi/Android. It wraps a local HTML chess UI in Android WebView.

## Features in this first build
- Interactive legal chessboard powered by chess.js
- PGN import
- Undo and restart
- Lichess Cloud Evaluation lookup for the current position
- Lichess daily puzzle link

## Important limitations
- Internet is required for cloud evaluation and puzzles.
- This first build does not yet calculate a reliable Brilliant/Great/Best/Inaccuracy/Mistake/Blunder classification for every played move. It displays the top engine move and evaluation for the current position. Full move-by-move classification requires evaluating both sides of every move and adding a classification model.
- The daily puzzle is linked to Lichess rather than played natively inside the app.
- Chess.js is loaded from a CDN, so first launch requires internet.

## Build on GitHub using a phone
1. Create a GitHub account and sign in.
2. Create a new repository named `ORBIT-CHESS`.
3. Upload all files and folders from this ZIP to the repository root. Make sure `.github/workflows/build-apk.yml` is included.
4. Open the repository's **Actions** tab.
5. Select **Build ORBIT CHESS APK** and press **Run workflow** (or push to `main` to trigger it).
6. Wait for the workflow to finish successfully.
7. Open the completed workflow run, scroll to **Artifacts**, and download `ORBIT-CHESS-debug-apk`.
8. Extract the ZIP and install `app-debug.apk` on your phone. Android may ask you to allow installs from your browser or file manager.

## Package
`com.orbit.chess`
