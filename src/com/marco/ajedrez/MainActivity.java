package com.marco.ajedrez;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

/**
 * Minimal "kiosk" home launcher.
 * It registers as the device HOME, and whenever it comes to the
 * foreground (on boot, or when the Home button is pressed) it
 * immediately relaunches the chess app. The result: the phone always
 * bounces back to chess.
 */
public class MainActivity extends Activity {

    private static final String CHESS_PACKAGE = "com.jetstartgames.chess";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        launchChess();
    }

    @Override
    protected void onResume() {
        super.onResume();
        launchChess();
    }

    private void launchChess() {
        Intent intent = getPackageManager().getLaunchIntentForPackage(CHESS_PACKAGE);
        if (intent != null) {
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
        }
        // If chess isn't installed, do nothing and just show a black screen.
    }
}
