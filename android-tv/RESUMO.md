# Canais YouTube (Android TV) — RESUMO

## Feito
- Projeto Kotlin/Gradle completo em `D:\Canais_YouTube\app-tv` (minSdk 21, targetSdk 34, AGP 8.5.2, Kotlin 1.9.24).
- Tela Grupos (cartão "Tecnologia") e tela Canais (Canaltech, Manual do Usuário, TecMundo, Diolinux, Akita).
- Visual: fundo azul-escuro/preto, ciano #00E5FF, item focado com scale 1.08 + glow ciano.
- D-pad: setas navegam, OK abre `https://www.youtube.com/@handle` (ACTION_VIEW), Voltar sai do grupo para a tela de grupos.
- Manifest com LEANBACK_LAUNCHER (aparece na tela inicial da Android TV).

## NÃO feito (bloqueado nesta sessão)
- Não consegui rodar nenhum comando (java, gradle, SDK exigiram aprovação). Portanto: **código não compilado, APK não gerado**, Gradle Wrapper não criado.
- Não pude escrever fora de `app-tv`: faltam `D:\Canais_YouTube\RESUMO_APP_TV.md` e o registro em `D:\Memoria_Compartilhada_IA\Projetos\Ferramentas.md` (nenhuma ferramenta foi instalada).
- Não consultei a página de referência visual (sem acesso à web).

## Como gerar o APK
1. Precisa de JDK 17 e Android SDK (platform 34, build-tools). Defina `ANDROID_HOME` ou crie `local.properties` com `sdk.dir=...`.
2. Na pasta do projeto: `gradle wrapper` (ou abra no Android Studio) e depois `.\gradlew assembleDebug`.
3. APK: `app\build\outputs\apk\debug\app-debug.apk`.

## Instalar na TV (TCL Android 9)
- Ative Opções do desenvolvedor > Depuração USB/ADB na TV, depois: `adb connect IP_DA_TV:5555` e `adb install -r app-debug.apk`.
- Ou copie o APK num pendrive e instale com um gerenciador de arquivos.

## Testes
- Nenhum rodado.
