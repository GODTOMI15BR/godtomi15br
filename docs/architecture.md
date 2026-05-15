# Arquitetura Técnica (Jarvis Acessível)

## 1. Camadas principais
- **Mobile Android (Kotlin + Compose)**: interface, captura de voz, render de respostas e automações permitidas.
- **Gateway Backend**: autenticação, roteamento de requisições e controle de custos.
- **Orquestrador de IA**: conversa, ferramentas, memória e políticas de segurança.
- **Serviços especializados**: STT, TTS, visão computacional, geração de vídeo, análise de segurança.

## 2. Módulos Android
- `core/accessibility`: semântica, foco, contraste e escalas de tipografia.
- `core/audio`: entrada de voz, saída de voz e controles de velocidade.
- `core/security`: verificações locais e alertas de risco.
- `feature/chat`: conversa com IA.
- `feature/automation`: rotinas e comandos permitidos.
- `feature/settings`: preferências, acessibilidade e personalidade.

## 3. Fluxo de alto nível
1. Usuário interage por voz/texto.
2. App gera requisição estruturada.
3. Orquestrador decide resposta direta ou chamada de ferramenta.
4. Resposta retorna em texto + áudio + legenda sincronizada.
5. Memória do usuário é atualizada com consentimento.

## 4. Segurança e privacidade
- Consentimento explícito para memória persistente.
- Criptografia em trânsito (TLS) e em repouso.
- Painel de auditoria para ações automatizadas.
- Opção de exclusão de dados pelo usuário.

## 5. Acessibilidade por padrão
- Todos os componentes interativos com semântica.
- Alvos mínimos de toque de 48dp.
- Suporte a TalkBack e ordem de foco previsível.
- Legenda para toda saída em voz.
