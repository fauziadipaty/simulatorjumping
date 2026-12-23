package com.pawpawccg.jumping;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.webkit.*;
public class MainActivity extends Activity{
 WebView web;
 @Override protected void onCreate(Bundle b){
  super.onCreate(b);
  web=new WebView(this);
  WebSettings s=web.getSettings();
  s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);s.setTextZoom(100);
  web.setWebChromeClient(new WebChromeClient(){@Override public void onCloseWindow(WebView v){finish();}});
  setContentView(web);
  web.loadUrl("file:///android_asset/index.html");
 }
 @Override public void onWindowFocusChanged(boolean f){
  super.onWindowFocusChanged(f);
  if(f)getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_FULLSCREEN|View.SYSTEM_UI_FLAG_HIDE_NAVIGATION|View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
 }
 @Override public void onBackPressed(){web.evaluateJavascript("window.keluar&&window.keluar()",null);}
 @Override protected void onPause(){super.onPause();web.onPause();}
 @Override protected void onResume(){super.onResume();web.onResume();}
}
