package br.com.drivepilot.drivepilot
import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo
import android.view.WindowManager
import android.view.Gravity
import android.widget.TextView
import android.graphics.Color
import android.graphics.PixelFormat
import android.graphics.drawable.GradientDrawable
import android.os.Handler
import android.os.Looper
class OfferService: AccessibilityService() {
 private var card: TextView? = null
 private val handler=Handler(Looper.getMainLooper())
 private var last=""
 private val hide=Runnable { clear() }
 private fun clear(){card?.let { try { (getSystemService(WINDOW_SERVICE) as WindowManager).removeView(it) } catch (_:Exception) {} }; card=null }
 private fun collect(n:AccessibilityNodeInfo?, out:MutableSet<String>, depth:Int=0){if(n==null||depth>20||out.size>150)return; n.text?.toString()?.let{out.add(it)}; for(i in 0 until n.childCount)collect(n.getChild(i),out,depth+1)}
 override fun onAccessibilityEvent(e:AccessibilityEvent?){
 if(e?.packageName?.toString() !in listOf("com.ubercab.driver","com.taxis99.driver")){clear();last="";return}
 val p=getSharedPreferences("pilot",0); if(!p.getBoolean("enabled",false)){clear();return}
 val parts=linkedSetOf<String>();collect(rootInActiveWindow,parts);val s=parts.joinToString(" ")
 if(!Regex("aceitar|accept|solicitação",RegexOption.IGNORE_CASE).containsMatchIn(s)){clear();last="";return}
 val fare=Regex("R\\$\\s*(\\d+(?:[.,]\\d{2}))").findAll(s).toList(); val kms=Regex("(\\d+(?:[.,]\\d+)?)\\s*km",RegexOption.IGNORE_CASE).findAll(s).toList();val mins=Regex("(\\d+)\\s*min",RegexOption.IGNORE_CASE).findAll(s).toList()
 if(fare.size!=1||kms.size!=2||mins.size!=2){clear();last="";return}
 fun num(m:MatchResult)=m.groupValues[1].replace(',','.').toDoubleOrNull()?:0.0
 val f=num(fare[0]);val k=kms.sumOf{num(it)};val t=mins.sumOf{num(it)};if(k<=0||t<=0)return
 val key="$f/$k/$t";if(key==last)return;last=key
 val profit=f-k*p.getFloat("cost",0.9f);val h=profit*60/t;val target=p.getFloat("target",25f);val color=if(profit<=0)0xffff7777.toInt() else if(h<target)0xffffcf70.toInt() else 0xff54edaa.toInt()
 clear();val v=TextView(this);v.text=String.format(java.util.Locale("pt","BR"),"%s • ESTIMATIVA\nR$ %.2f/km  •  R$ %.2f/h bruto\nSobra R$ %.2f  •  R$ %.2f/h líquido",if(profit<=0) "PREJUÍZO" else if(h<target) "ABAIXO DA META" else "ACIMA DA META",f/k,f*60/t,profit,h);v.setTextColor(color);v.textSize=15f;v.setPadding(24,18,24,18);v.background=GradientDrawable().apply{setColor(0xff101c25.toInt());cornerRadius=24f;setStroke(2,color)}
 val lp=WindowManager.LayoutParams(-1,-2,WindowManager.LayoutParams.TYPE_ACCESSIBILITY_OVERLAY,WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE,PixelFormat.TRANSLUCENT);lp.gravity=Gravity.TOP;lp.y=80
 try{(getSystemService(WINDOW_SERVICE) as WindowManager).addView(v,lp);card=v;handler.removeCallbacks(hide);handler.postDelayed(hide,6500)}catch(_:Exception){}
 }
 override fun onInterrupt(){clear()};override fun onDestroy(){handler.removeCallbacks(hide);clear();super.onDestroy()}
}
