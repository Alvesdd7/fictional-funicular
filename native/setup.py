from pathlib import Path
import shutil
p=Path('android/app/src/main'); k=p/'kotlin/br/com/drivepilot/drivepilot'; k.mkdir(parents=True,exist_ok=True)
for f in Path('native').glob('*.kt'): shutil.copy(f,k/f.name)
shutil.copytree('native/res',p/'res',dirs_exist_ok=True)
m=p/'AndroidManifest.xml'; s=m.read_text().replace('android:label="drivepilot"','android:label="DrivePilot One"'); s=s.replace('</application>','<service android:name=".OfferService" android:exported="true" android:permission="android.permission.BIND_ACCESSIBILITY_SERVICE"><intent-filter><action android:name="android.accessibilityservice.AccessibilityService" /></intent-filter><meta-data android:name="android.accessibilityservice" android:resource="@xml/offer_access" /></service></application>');m.write_text(s)
