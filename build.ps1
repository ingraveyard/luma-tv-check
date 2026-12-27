$ErrorActionPreference='Stop'
Set-Location $PSScriptRoot
$sdk=if($env:ANDROID_HOME){$env:ANDROID_HOME}else{"$HOME/AppData/Local/Android/Sdk"}
$env:JAVA_HOME=if($env:JAVA_HOME){$env:JAVA_HOME}else{"C:/Program Files/Android/Android Studio/jbr"}
$env:Path="$env:JAVA_HOME/bin;$sdk/build-tools/36.0.0;$env:Path"
$android="$sdk/platforms/android-37.0/android.jar"
function Check-Result {if($LASTEXITCODE){throw "Tool failed: $LASTEXITCODE"}}
New-Item -ItemType Directory -Force build/classes | Out-Null
aapt package -f -M AndroidManifest.xml -S res -I $android -F build/raw.apk
Check-Result
javac -encoding UTF-8 -source 8 -target 8 -bootclasspath $android -d build/classes src/Main.java
Check-Result
jar cf build/code.jar -C build/classes .
Check-Result
d8.bat --min-api 26 --lib $android --output build build/code.jar
Check-Result
Push-Location build
try {aapt add raw.apk classes.dex; Check-Result} finally {Pop-Location}
zipalign -f 4 build/raw.apk build/aligned.apk
Check-Result
$dir="$HOME/AppData/Local/LumaTVCheckSigning"
$key="$dir/release.p12"
if(!(Test-Path $dir)){
 New-Item -ItemType Directory $dir | Out-Null
 $bytes=New-Object byte[] 32
 [Security.Cryptography.RandomNumberGenerator]::Create().GetBytes($bytes)
 ConvertTo-SecureString ([Convert]::ToBase64String($bytes)) -AsPlainText -Force | ConvertFrom-SecureString | Set-Content "$dir/protected.txt"
}
$secret=Get-Content "$dir/protected.txt" | ConvertTo-SecureString
try {
 $env:LUMA_SIGN=[Net.NetworkCredential]::new('local',$secret).Password
 if(!(Test-Path $key)){
  keytool -genkeypair -alias luma -keyalg RSA -keysize 3072 -validity 12000 -dname "CN=Luma TV Check" -keystore $key -storetype PKCS12 -storepass:env LUMA_SIGN
  Check-Result
 }
 $apk='Luma-TV-Check-1.2.0.apk'
 apksigner.bat sign --ks $key --ks-pass env:LUMA_SIGN --out $apk build/aligned.apk
 Check-Result
 apksigner.bat verify --verbose --print-certs $apk
 Check-Result
 ((Get-FileHash $apk).Hash.ToLower()+"  "+$apk) | Set-Content -Encoding ascii SHA256SUMS
} finally {$env:LUMA_SIGN=$null}
