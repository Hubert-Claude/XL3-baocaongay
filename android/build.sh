#!/bin/sh
# Build APK demo. Ubuntu: apt-get install aapt apksigner zipalign android-sdk-platform-23 dalvik-exchange default-jdk
# Dùng: sh android/build.sh <keystore> <mật khẩu> [file apk đầu ra]
set -e
HERE=$(cd "$(dirname "$0")" && pwd)
KS=$1; PASS=$2; OUT=${3:-$HERE/TheoDoiViec-demo.apk}
JAR=/usr/lib/android-sdk/platforms/android-23/android.jar
T=$(mktemp -d)
mkdir -p "$T/assets" "$T/classes"
cp "$HERE/../theo-doi-viec.html" "$T/assets/index.html"
javac -nowarn -encoding utf-8 -source 8 -target 8 -bootclasspath "$JAR" -d "$T/classes" "$HERE"/src/vn/theodoiviec/demo/*.java
dalvik-exchange --dex --output="$T/classes.dex" "$T/classes"
aapt package -f -M "$HERE/AndroidManifest.xml" -S "$HERE/res" -A "$T/assets" -I "$JAR" \
  --min-sdk-version 29 --target-sdk-version 34 --version-code 3 --version-name 1.2-demo -F "$T/raw.apk"
(cd "$T" && aapt add raw.apk classes.dex >/dev/null)
zipalign -f -p 4 "$T/raw.apk" "$T/aligned.apk"
apksigner sign --ks "$KS" --ks-pass "pass:$PASS" --out "$OUT" "$T/aligned.apk"
rm -rf "$T" "$OUT.idsig"
echo "$OUT"
