package de.dergransier.app;
import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.graphics.Color;
import android.webkit.*;
import android.widget.*;
import android.view.*;

public class MainActivity extends Activity {
 private static final String HOME = "https://www.dergransier.de/";
 private WebView web;
 private FrameLayout root;
 private View fullscreen;
 private WebChromeClient.CustomViewCallback fullCallback;
 private LinearLayout layout;
 private boolean failed;
 @Override public void onCreate(Bundle state) {
  super.onCreate(state);
  root = new FrameLayout(this); root.setBackgroundColor(Color.BLACK);
  layout = new LinearLayout(this); layout.setOrientation(LinearLayout.VERTICAL);
  if (android.os.Build.VERSION.SDK_INT >= 30) root.setOnApplyWindowInsetsListener((v,i)->{ android.graphics.Insets a=i.getInsets(WindowInsets.Type.systemBars()|WindowInsets.Type.displayCutout()); v.setPadding(a.left,a.top,a.right,a.bottom); return i; });
  root.addView(layout, new FrameLayout.LayoutParams(-1,-1)); setContentView(root);
  ProgressBar progress = new ProgressBar(this,null,android.R.attr.progressBarStyleHorizontal); layout.addView(progress,new LinearLayout.LayoutParams(-1,4));
  web = new WebView(this); web.setBackgroundColor(Color.BLACK); layout.addView(web,new LinearLayout.LayoutParams(-1,0,1));
  WebSettings s=web.getSettings(); s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true); s.setAllowFileAccess(false); s.setAllowContentAccess(false); s.setMediaPlaybackRequiresUserGesture(true); s.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);
  web.setWebViewClient(new WebViewClient(){
   @Override public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest r){
    if(!r.isForMainFrame()) return false;
    Uri u=r.getUrl(); String host=u.getHost(); String scheme=u.getScheme();
    if("https".equalsIgnoreCase(scheme) && ("www.dergransier.de".equalsIgnoreCase(host)||"dergransier.de".equalsIgnoreCase(host))) return false;
    if("https".equalsIgnoreCase(scheme)||"http".equalsIgnoreCase(scheme)||"mailto".equalsIgnoreCase(scheme)||"tel".equalsIgnoreCase(scheme)||"spotify".equalsIgnoreCase(scheme)) { try { startActivity(new Intent(Intent.ACTION_VIEW,u)); } catch(Exception e){ Toast.makeText(MainActivity.this,"Link kann nicht geöffnet werden",Toast.LENGTH_SHORT).show(); } }
    return true;
   }
   @Override public void onPageStarted(WebView v,String url,android.graphics.Bitmap b){failed=false;}
   @Override public void onReceivedError(WebView v,WebResourceRequest r,WebResourceError e){if(r.isForMainFrame()){failed=true; new android.app.AlertDialog.Builder(MainActivity.this).setTitle("Keine Verbindung").setMessage("Die Website konnte nicht geladen werden.").setPositiveButton("Erneut versuchen",(d,w)->web.loadUrl(HOME)).setNegativeButton("Schließen",null).show();}}
  });
  web.setWebChromeClient(new WebChromeClient(){
   @Override public void onProgressChanged(WebView v,int p){progress.setProgress(p);progress.setVisibility(p==100?View.GONE:View.VISIBLE);}
   @Override public void onShowCustomView(View v,CustomViewCallback c){if(fullscreen!=null){c.onCustomViewHidden();return;} fullscreen=v;fullCallback=c;layout.setVisibility(View.GONE);root.addView(v,new FrameLayout.LayoutParams(-1,-1));}
   @Override public void onHideCustomView(){if(fullscreen==null)return;root.removeView(fullscreen);fullscreen=null;layout.setVisibility(View.VISIBLE);if(fullCallback!=null)fullCallback.onCustomViewHidden();fullCallback=null;}
  });
  if(state==null||web.restoreState(state)==null)web.loadUrl(HOME);
 }
 @Override protected void onSaveInstanceState(Bundle b){super.onSaveInstanceState(b);web.saveState(b);}
 @Override public void onBackPressed(){if(fullscreen!=null){root.removeView(fullscreen);fullscreen=null;layout.setVisibility(View.VISIBLE);if(fullCallback!=null)fullCallback.onCustomViewHidden();fullCallback=null;}else if(web.canGoBack())web.goBack();else super.onBackPressed();}
 @Override protected void onPause(){super.onPause();web.onPause();}
 @Override protected void onResume(){super.onResume();web.onResume();}
 @Override protected void onDestroy(){web.destroy();super.onDestroy();}
}
