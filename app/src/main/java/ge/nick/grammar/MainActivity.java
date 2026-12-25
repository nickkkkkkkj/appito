package ge.nick.grammar;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;

public class MainActivity extends Activity {
    private WebView web;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        web = new WebView(this);
        web.setBackgroundColor(getResources().getColor(R.color.bg));
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);   // localStorage: history and drafts
        s.setAllowFileAccess(true);
        web.addJavascriptInterface(new ThemeBridge(), "AndroidTheme");
        web.setWebViewClient(new android.webkit.WebViewClient() {
            @Override
            @SuppressWarnings("deprecation")
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                if (url.startsWith("file:")) return false;
                if (url.startsWith("https:") || url.startsWith("mailto:")) {
                    try {
                        startActivity(new android.content.Intent(android.content.Intent.ACTION_VIEW, android.net.Uri.parse(url)));
                    } catch (android.content.ActivityNotFoundException e) {
                        android.widget.Toast.makeText(MainActivity.this, "შესაბამისი აპლიკაცია ვერ მოიძებნა", android.widget.Toast.LENGTH_LONG).show();
                    }
                }
                return true;
            }
        });
        setContentView(web);
        web.loadUrl("file:///android_asset/index.html");
    }

    /** Keeps the system status bar in step with the theme chosen in the page. */
    private class ThemeBridge {
        @android.webkit.JavascriptInterface
        public void set(final boolean dark) {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    int color = dark ? 0xFF16181B : 0xFFF8F7F4;
                    getWindow().setStatusBarColor(color);
                    web.setBackgroundColor(color);
                    getWindow().getDecorView().setSystemUiVisibility(
                            dark ? 0 : android.view.View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
                }
            });
        }
    }

    @Override
    public void onBackPressed() {
        web.evaluateJavascript("window.appBack && window.appBack()", new ValueCallback<String>() {
            @Override
            public void onReceiveValue(String handled) {
                if (!"true".equals(handled)) finish();
            }
        });
    }
}
