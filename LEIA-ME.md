# Guia Financeiro — celular + computador sincronizados

- **APK Android**: o app no celular, com notificações e funcionando sem internet.
- **Painel web**: o mesmo app no navegador do computador (GitHub Pages).
- Os dois entram na **mesma conta** (e-mail e senha) e os dados sincronizam pelo Firebase
  (projeto `guia-financeiro-4de35`, banco no Firestore em São Paulo).

## Onde baixar / abrir
- **APK**: aba **Actions** › último processo "Gerar APK e painel web" (verde) › *Artifacts* ›
  **GuiaFinanceiro-apk**. Descompacte e instale o `GuiaFinanceiro.apk` no celular
  (permita "fontes desconhecidas"). Requer Android 8.0+.
- **Painel do computador**: https://rotapdfoficial-tech.github.io/guia-financeiro/

## Primeiro acesso
1. Em um dos aparelhos, toque em **Criar conta** com seu e-mail e uma senha.
2. No outro, use **Entrar** com o mesmo e-mail e senha.
3. O indicador ao lado do nome do app mostra **Sincronizado**, **Enviando…** ou **Offline**.

### Trazer os dados que você já tem
- **Do app no Claude**: lá, **Análise › Dados › Baixar backup**. No painel novo,
  **Análise › Dados › Restaurar backup**.
- **Do APK antigo**: ao entrar, o app oferece **Enviar para a minha conta**.

## Notificações (celular)
**Análise › Configurar avisos**: contas que vencem amanhã, alertas importantes e lembrete diário.

## Estrutura
- `web/` — o app (o mesmo HTML vira o painel web e o conteúdo do APK)
- `web/firebase-config.js` — configuração do Firebase (não é senha; os dados são protegidos
  pelas regras em `firestore.rules` e pelo login)
- `app/` — projeto Android (WebView + notificações)
- `.github/workflows/build-apk.yml` — compila o APK e publica o painel a cada alteração
- As bibliotecas do Firebase (`web/vendor`) são baixadas automaticamente na compilação.

O APK usa chave de depuração: serve para uso pessoal, não para a Play Store.
