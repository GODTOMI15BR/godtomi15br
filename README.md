# Isekai Neon Frontier (Survival Futurista + Isekai)

## APK criado (fluxo pronto)

Deixei o projeto **pronto para gerar APK Android** via Capacitor e também via GitHub Actions.

> Neste ambiente, o download de pacotes NPM está bloqueado (erro 403), então a geração local do `.apk` não concluiu aqui.

## Rodar local no navegador

Abra `index.html` no navegador.

## Controles

- Teclado: `WASD` mover, `E` coletar, `Q` comer, `1` skill.
- Mobile: botões na tela (setas + coletar/comer/skill).

## Gerar APK localmente (na sua máquina)

Pré-requisitos:
- Node.js 20+
- Android Studio (SDK instalado)
- Java 17+ (ou 21)

```bash
npm install
npx cap add android
npm run build:apk
```

APK debug gerado em:

```bash
android/app/build/outputs/apk/debug/app-debug.apk
```

## Gerar APK automático no GitHub

Já adicionei workflow em `.github/workflows/android-apk.yml`.

Como usar:
1. Faça push para o branch.
2. Vá em **Actions > Build Android APK**.
3. Execute o workflow.
4. Baixe o artefato `isekai-neon-debug-apk` (contém o `.apk`).

## Arquivos importantes

- `index.html`: jogo futurista isekai responsivo
- `manifest.webmanifest`: suporte PWA
- `service-worker.js`: cache offline
- `capacitor.config.json`: config do app Android
- `package.json`: dependências/scripts de build APK
- `.github/workflows/android-apk.yml`: geração automática de APK
