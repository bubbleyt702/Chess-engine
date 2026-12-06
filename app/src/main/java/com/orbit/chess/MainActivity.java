package com.orbit.chess;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.content.Context;
import android.media.AudioManager;
import android.media.ToneGenerator;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class MainActivity extends Activity {
    private ToneGenerator moveTone;
    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        moveTone = new ToneGenerator(AudioManager.STREAM_MUSIC, 75);
        WebView web = new WebView(this);
        web.setBackgroundColor(0xFF10131B);
        WebSettings settings = web.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(true);
        web.addJavascriptInterface(new ShareBridge(), "Android");
        web.setWebViewClient(new WebViewClient());
        web.setWebChromeClient(new WebChromeClient());
        setContentView(web);
        web.loadUrl("file:///android_asset/index.html");
    }

    private final class ShareBridge {
        @JavascriptInterface
        public void sharePgn(String pgn) {
            runOnUiThread(() -> {
                Intent send = new Intent(Intent.ACTION_SEND);
                send.setType("text/plain");
                send.putExtra(Intent.EXTRA_SUBJECT, "Chess Engine game (PGN)");
                send.putExtra(Intent.EXTRA_TEXT, pgn);
                startActivity(Intent.createChooser(send, "Share PGN"));
            });
        }

        @JavascriptInterface
        public void playMoveSound() {
            runOnUiThread(() -> {
                if (moveTone != null) moveTone.startTone(ToneGenerator.TONE_PROP_BEEP2, 85);
            });
        }

        @JavascriptInterface
        public void vibrate() {
            runOnUiThread(() -> {
                Vibrator vibrator = (Vibrator) getSystemService(Context.VIBRATOR_SERVICE);
                if (vibrator != null && vibrator.hasVibrator()) {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                        vibrator.vibrate(VibrationEffect.createOneShot(35, 180));
                    } else {
                        vibrator.vibrate(35);
                    }
                }
            });
        }
    }

    @Override protected void onDestroy() {
        if (moveTone != null) { moveTone.release(); moveTone = null; }
        super.onDestroy();
    }

    @Override public void onBackPressed() {
        super.onBackPressed();
    }
}
