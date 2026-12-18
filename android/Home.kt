package org.remedy.aegis.home
import android.app.Activity
import android.os.Bundle
import android.webkit.*
import android.print.PrintManager
import android.speech.tts.TextToSpeech
import android.view.WindowManager
import java.io.ByteArrayInputStream
class Home: Activity(){
 lateinit var page:WebView
 var speech:TextToSpeech?=null
 var ready=false
 override fun onCreate(state:Bundle?){
  super.onCreate(state)
  window.addFlags(WindowManager.LayoutParams.FLAG_SECURE)
  page=WebView(this)
  setContentView(page)
  speech=TextToSpeech(this){ status ->
   if(status==TextToSpeech.SUCCESS){
    val v=speech?.voices?.firstOrNull{ it.locale.language=="en" && !it.isNetworkConnectionRequired }
    if(v!=null) ready=speech?.setVoice(v)==TextToSpeech.SUCCESS
   }
  }
  page.settings.apply {javaScriptEnabled=true;domStorageEnabled=true;allowFileAccess=false;allowContentAccess=false;blockNetworkLoads=true}
  page.webViewClient=object:WebViewClient(){
   override fun shouldOverrideUrlLoading(w:WebView,r:WebResourceRequest)=true
   override fun shouldInterceptRequest(w:WebView,r:WebResourceRequest):WebResourceResponse{
    val file=r.url.lastPathSegment
    val type=mapOf("index.html" to "text/html","grade.wasm" to "application/wasm")[file]
    if(type!=null && r.url.toString()=="https://aegis.invalid/"+file)
     return WebResourceResponse(type,"UTF-8",assets.open(file!!))
    return WebResourceResponse("text/plain","UTF-8",ByteArrayInputStream(byteArrayOf()))
   }
  }
  page.addJavascriptInterface(object {
   @JavascriptInterface fun apps(){runOnUiThread{
    val intent=android.content.Intent(android.content.Intent.ACTION_MAIN).addCategory(android.content.Intent.CATEGORY_LAUNCHER)
    val list=packageManager.queryIntentActivities(intent,0).filter{it.activityInfo.packageName!=packageName}.sortedBy{it.loadLabel(packageManager).toString().lowercase()}
    android.app.AlertDialog.Builder(this@Home).setTitle("Applications")
     .setItems(list.map{it.loadLabel(packageManager)}.toTypedArray()){_,i->
      val a=list[i].activityInfo
      runCatching { startActivity(android.content.Intent.makeMainActivity(android.content.ComponentName(a.packageName,a.name))) }
     }.setNeutralButton("Home settings"){_,_->runCatching{startActivity(android.content.Intent(android.provider.Settings.ACTION_HOME_SETTINGS))}}
     .setNegativeButton("Close",null).show()
   }}
   @JavascriptInterface fun printSheet(){runOnUiThread{
    (getSystemService(PRINT_SERVICE) as PrintManager).print("AEGIS worksheet",page.createPrintDocumentAdapter("AEGIS"),null)
   }}
   @JavascriptInterface fun speak(t:String){runOnUiThread{
    if(ready) speech?.speak(t.take(800),TextToSpeech.QUEUE_FLUSH,null,"lesson")
    else android.widget.Toast.makeText(this@Home,"No offline English voice ready",0).show()
   }}
  },"Device")
  page.loadUrl("https://aegis.invalid/index.html")
 }
 override fun onStop(){speech?.stop();super.onStop()}
 override fun onDestroy(){speech?.shutdown();page.destroy();super.onDestroy()}
}
