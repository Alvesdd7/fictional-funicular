package br.com.drivepilot.drivepilot
import io.flutter.embedding.android.FlutterActivity
import io.flutter.embedding.engine.FlutterEngine
import io.flutter.plugin.common.MethodChannel
import android.content.Intent
import android.provider.Settings
class MainActivity:FlutterActivity(){override fun configureFlutterEngine(engine:FlutterEngine){super.configureFlutterEngine(engine);MethodChannel(engine.dartExecutor.binaryMessenger,"drivepilot/native").setMethodCallHandler{call,result->when(call.method){"settings"->{startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS));result.success(null)};"configure"->{getSharedPreferences("pilot",0).edit().putBoolean("enabled",call.argument<Boolean>("enabled")?:false).putFloat("cost",(call.argument<Double>("cost")?:0.9).toFloat()).putFloat("target",(call.argument<Double>("target")?:25.0).toFloat()).apply();result.success(null)};else->result.notImplemented()}}}}
