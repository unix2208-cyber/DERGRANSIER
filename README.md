# DER GRANSIER – Android 1.0
Website: https://www.dergransier.de/

## APK erstellen
In Android Studio dieses Verzeichnis öffnen, Gradle synchronisieren, Build > Build APK(s). Alternativ mit JDK 17, Android SDK 35 und Gradle 8.9: `gradle assembleDebug`. Ergebnis: app/build/outputs/apk/debug/app-debug.apk.

## Automatisch über GitHub
Ein neues Repository erstellen, sämtliche entpackten Dateien einschließlich .github hochladen (z.B. per Git). Unter Actions > Android APK den erfolgreichen Lauf öffnen und das Artefakt herunterladen. Die ZIP enthält die Debug-APK. Kein Play-Store-Konto erforderlich. GitHub-Kontingente können gelten.

## Hinweise
Debug-APK nur für private Tests. Für öffentliche Verteilung eine Release-APK mit eigenem dauerhaft aufbewahrtem Signaturschlüssel erzeugen (Android Studio > Generate Signed Bundle / APK). Ein wechselnder Debug-Schlüssel verhindert nahtlose Updates. Das G-Symbol ist ein Platzhalter, da keine Originalsignatur vorlag. Die App benötigt Internet. Externe Links öffnen sich außerhalb der App. Eingebettete Medien sind vom Anbieter abhängig. Dieses Projekt wurde hier nicht kompiliert oder auf Android getestet.
