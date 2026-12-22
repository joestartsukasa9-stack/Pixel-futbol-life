package com.pixelfootball.life;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
public class MainActivity extends Activity {
  @Override protected void onCreate(Bundle b) {
    super.onCreate(b);
    WebView v = new WebView(this);
    v.getSettings().setJavaScriptEnabled(true);
    v.getSettings().setDomStorageEnabled(true);
    setContentView(v);
    v.loadUrl("file:///android_asset/index.html");
  }
}
