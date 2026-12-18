#!/usr/bin/env bash
set -euo pipefail
B=${TOOLS:?Set TOOLS to parent of android-15, android-35 and kotlinc}
A=$B/android-35/android.jar
export PATH=$B/android-15:$B/kotlinc/bin:$PATH
mkdir -p out
rustc --test core/lib.rs -o out/tests && out/tests
rustc --target wasm32-unknown-unknown -C opt-level=z -C strip=symbols --crate-type cdylib core/lib.rs -o web/grade.wasm
python -c 'import base64,pathlib as p; print(p.Path("core/template.html").read_text().replace("WASM_DATA",base64.b64encode(p.Path("web/grade.wasm").read_bytes()).decode()))' > web/index.html
kotlinc -no-reflect -classpath "$A" android/Home.kt -d out/home.jar
d8 --min-api 29 --lib "$A" --output out out/home.jar "$B/kotlinc/lib/kotlin-stdlib.jar"
aapt2 link -I "$A" --manifest android/AndroidManifest.xml -A web -o out/base.apk
(cd out; zip -q base.apk classes.dex)
zipalign -f 4 out/base.apk out/aligned.apk
if [ ! -e "$KEYFILE" ]; then keytool -genkeypair -alias pilot -keyalg RSA -keysize 3072 -validity 3650 -keystore "$KEYFILE" -storepass:env SIGNPASS -dname CN=AEGIS-Pilot; fi
apksigner sign --ks "$KEYFILE" --ks-pass env:SIGNPASS --out out/AEGIS-Home.apk out/aligned.apk
apksigner verify --verbose out/AEGIS-Home.apk
