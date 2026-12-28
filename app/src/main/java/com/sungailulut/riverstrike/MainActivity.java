package com.sungailulut.riverstrike;

import android.app.Activity;
import android.os.Build;
import android.view.DisplayCutout;
import android.view.WindowInsets;
import android.webkit.WebViewClient;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.webkit.WebView;

public class MainActivity extends Activity {
    private WebView web;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        if (Build.VERSION.SDK_INT >= 28) {   // pakai juga area di samping poni kamera
            WindowManager.LayoutParams atur = getWindow().getAttributes();
            atur.layoutInDisplayCutoutMode = WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_SHORT_EDGES;
            getWindow().setAttributes(atur);
        }
        web = new WebView(this);
        web.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageFinished(WebView v, String url) { kirimPoni(); }
        });
        web.getSettings().setJavaScriptEnabled(true);
        web.getSettings().setDomStorageEnabled(true);          // simpan skor, core, upgrade
        web.getSettings().setMediaPlaybackRequiresUserGesture(false);
        web.getSettings().setTextZoom(100);
        setContentView(web);
        web.loadUrl("file:///android_asset/index.html");
    }

    private void kirimPoni() {
        if (Build.VERSION.SDK_INT < 28) return;
        WindowInsets tepi = getWindow().getDecorView().getRootWindowInsets();
        DisplayCutout poni = tepi == null ? null : tepi.getDisplayCutout();
        if (poni == null) return;
        float atas = poni.getSafeInsetTop() / getResources().getDisplayMetrics().density;
        web.evaluateJavascript("window.atasAman=" + atas, null);
    }

    private void layarPenuh() {
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                | View.SYSTEM_UI_FLAG_FULLSCREEN | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                | View.SYSTEM_UI_FLAG_LAYOUT_STABLE | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION);
    }

    @Override
    public void onWindowFocusChanged(boolean focus) {
        super.onWindowFocusChanged(focus);
        if (focus) {
            layarPenuh();
            kirimPoni();
        }
    }

    @Override
    protected void onPause() {
        web.evaluateJavascript("window.jedaGame&&window.jedaGame()", null);
        web.onPause();
        super.onPause();
    }

    @Override
    protected void onResume() {
        super.onResume();
        web.onResume();
    }

    @Override
    @SuppressWarnings("deprecation")
    public void onBackPressed() {
        web.evaluateJavascript("!!(window.tombolKembali&&window.tombolKembali())", dipakai -> {
            if (!"true".equals(dipakai)) finish();
        });
    }

    @Override
    protected void onDestroy() {
        web.destroy();
        super.onDestroy();
    }
}
