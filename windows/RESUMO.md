# RESUMO – Canais YouTube (Windows, WPF .NET 8)

**Feito:** código completo do app (CanaisYouTube.csproj, App.xaml, MainWindow.xaml/.cs). Tema escuro com ciano #00E5FF, cartões grandes, item selecionado cresce e brilha, teclado (setas/Enter/Esc/Backspace) e mouse, Voltar. Grupo "Tecnologia" com 5 canais na ordem pedida; abrem no navegador padrão.

**NÃO feito (bloqueado: sessão não interativa, comandos fora da lista exigem aprovação):**
- Verificar/instalar .NET 8 SDK (`dotnet --version` pediu aprovação).
- Compilar e publicar o executável.
- Gravar D:\Memoria_Compartilhada_IA\Projetos\Ferramentas.md e D:\Canais_YouTube\RESUMO_APP_WINDOWS.md (fora da pasta permitida).

**Testes:** nenhum (código ainda não compilado).

**Como finalizar:**
```
cd D:\Canais_YouTube\app-windows
dotnet publish -c Release -r win-x64 --self-contained false -o publish
publish\CanaisYouTube.exe
```
Se não houver SDK: `winget install Microsoft.DotNet.SDK.8` (e registrar em Ferramentas.md).
