package com.knox.codeai;
import android.app.Activity;import android.content.Intent;import android.net.Uri;import android.os.Bundle;import android.view.View;import android.webkit.*;
public class MainActivity extends Activity{
 private WebView web;
 private ValueCallback<Uri[]> fileCallback;
 private static final int FILE_REQ=1001;
 @Override protected void onCreate(Bundle b){super.onCreate(b);
  getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY|View.SYSTEM_UI_FLAG_FULLSCREEN|View.SYSTEM_UI_FLAG_HIDE_NAVIGATION);
  web=new WebView(this);WebSettings s=web.getSettings();
  s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);s.setDatabaseEnabled(true);
  s.setAllowFileAccess(true);s.setMediaPlaybackRequiresUserGesture(false);
  web.setWebViewClient(new WebViewClient());
  web.setWebChromeClient(new WebChromeClient(){
   @Override public boolean onShowFileChooser(WebView view,ValueCallback<Uri[]> callback,FileChooserParams params){
    if(fileCallback!=null)fileCallback.onReceiveValue(null);
    fileCallback=callback;
    Intent intent=params.createIntent();
    String[] accept=params.getAcceptTypes();
    String type="*/*";
    if(accept!=null)for(String a:accept){if(a!=null&&a.contains("video"))type="video/*";else if(a!=null&&a.contains("image")&&type.equals("*/*"))type="image/*";}
    intent.setType(type);
    intent.putExtra(Intent.EXTRA_ALLOW_MULTIPLE,true);
    try{startActivityForResult(intent,FILE_REQ);}
    catch(Exception e){fileCallback=null;return false;}
    return true;
   }
  });
  setContentView(web);
  web.loadUrl("file:///android_asset/index.html");
 }
 @Override protected void onActivityResult(int requestCode,int resultCode,Intent data){
  super.onActivityResult(requestCode,resultCode,data);
  if(requestCode!=FILE_REQ||fileCallback==null)return;
  Uri[] result=null;
  if(resultCode==RESULT_OK&&data!=null){
   if(data.getClipData()!=null){
    int n=data.getClipData().getItemCount();
    result=new Uri[n];
    for(int i=0;i<n;i++)result[i]=data.getClipData().getItemAt(i).getUri();
   }else if(data.getData()!=null){
    result=new Uri[]{data.getData()};
   }
  }
  fileCallback.onReceiveValue(result);
  fileCallback=null;
 }
 @Override public void onBackPressed(){if(web!=null&&web.canGoBack())web.goBack();else super.onBackPressed();}
}
