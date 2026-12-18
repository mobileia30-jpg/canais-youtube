# Canais YouTube

Dois apps que fazem a mesma coisa: abrem grupos de canais do YouTube, um grupo de cada vez.

## Pastas

- **windows/**: app para Windows (WPF, .NET 8). Abre cada canal no navegador do PC. Para gerar o .exe: `dotnet publish -c Release -o publish`.
- **android-tv/**: app para Android TV (Kotlin). Abre cada canal no app do YouTube da TV. Para gerar o APK: `gradlew assembleDebug` (JDK 17).
- **index.html**: página web dos canais (GitHub Pages).

## Regra

Grupos e canais precisam ser iguais nos dois apps. Quando um muda, o outro muda também.