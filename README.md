Chess Engine

A lightweight Android chess app built with Android WebView. The main interface is maintained in the root "index.html".

Download

"Download Latest APK" (https://github.com/bubbleyt702/Chess-engine/releases/latest)

Version History

Development: v2.0 QoL work is being prepared on the `v2.0-qol-development` branch. It is not released yet.

Version| APK Download
v1.2| "Download" (https://github.com/bubbleyt702/Chess-engine/releases/download/v1.2/Chess-Engine-v1.2.apk)
v1.1| "Download" (https://github.com/bubbleyt702/Chess-engine/releases/download/v1.1/Chess-Engine-v1.1.apk)
v1.0| "Download" (https://github.com/bubbleyt702/Chess-engine/releases/download/v1.0/Chess-Engine-v1.0.apk)

"All Releases" (https://github.com/bubbleyt702/Chess-engine/releases)

Features

- Interactive chessboard with legal moves
- Move history navigation
- Flip board orientation
- Lichess Cloud Evaluation bar
- PGN import and export
- Android share-sheet support
- Green, wood, blue, slate and purple board themes
- Classic SVG, Neo-inspired minimalist, outline and Unicode piece styles
- Optional premoves
- Optional move sounds and vibration feedback
- Board annotation arrows and engine best-move arrows
- Classic and Clean piece styles
- Optional move sounds
- Undo and restart
- Lichess daily puzzle link

Notes and Limitations

- Internet is required for cloud evaluation, puzzles and loading chess.js from its CDN.
- Cloud evaluation is not available for every position.
- Evaluation is displayed from White's perspective.
- Reliable Brilliant, Great, Best, Inaccuracy, Mistake and Blunder classifications are not currently implemented.
- Daily puzzles open on Lichess rather than inside the app.

Automatic Builds

GitHub Actions builds the APK whenever changes are pushed to "main".

To build manually:

1. Open the repository's Actions tab.
2. Select Build Android APK.
3. Press Run workflow.
4. Wait for a successful build.
5. Download the APK from Releases.

Updating the App

For normal interface changes, edit the root "index.html" and commit it to "main".

The build workflow automatically copies it into "app/src/main/assets/index.html".

You no longer need to upload the old project ZIP for ordinary interface updates.

Android-specific changes should be made in the relevant files under "app/" and the Gradle project files.

Android Package

"com.orbit.chess"
