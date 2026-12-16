# Assistente 8 Ball Pool — progetto Android

Progetto iniziale Android Studio in italiano, con bolla flottante e menu esterno.

## Cosa include
- App Android con richiesta del permesso "Mostra sopra altre app".
- Pulsante flottante trascinabile.
- Menu in italiano con suggerimenti manuali per mira, angoli, rimbalzi e potenza.
- Nessuna modifica, iniezione o lettura della memoria di 8 Ball Pool.

## Cosa NON include
Non include mira automatica, riconoscimento automatico delle palline, manipolazione del gioco o funzioni anti-ban. Non è possibile garantire che un overlay sia consentito dal regolamento del gioco.

## Compilazione
1. Apri Android Studio.
2. Scegli **Open** e seleziona la cartella del progetto.
3. Attendi la sincronizzazione Gradle.
4. Collega il telefono con debug USB attivo oppure usa un emulatore.
5. Seleziona **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
6. Installa l'APK generato in `app/build/outputs/apk/debug/`.

Richiede Android 8.0 o successivo. Il progetto usa compileSdk 36 e targetSdk 35.
