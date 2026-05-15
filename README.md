# Jarvis Acessível (Blueprint)

Este repositório contém um plano completo de implementação para um app Android acessível com IA, voz, personalidade, multimodalidade e base de segurança.

## Objetivo
Construir um assistente mobile inclusivo, com foco em acessibilidade para todos os públicos, seguindo princípios WCAG 2.2 AA e diretrizes de acessibilidade Android.

## Entregas deste repositório
- Arquitetura proposta do app e backend
- Roadmap de execução em 90 dias
- Checklist de QA de acessibilidade
- Esqueleto técnico Kotlin/Compose com componentes acessíveis reutilizáveis
- Configuração de personalidade e “avatar” (versão representativa)

## Estrutura
- `docs/architecture.md`: arquitetura completa (mobile + backend + IA)
- `docs/roadmap-90-days.md`: plano de execução por semanas
- `docs/accessibility-qa-checklist.md`: critérios de aprovação e testes
- `docs/personality-profile-template.md`: template de personalidade personalizável
- `android-app/`: esqueleto inicial do app com componentes acessíveis

## Próximos passos
1. Inicializar projeto Android real no Android Studio (Kotlin + Compose).
2. Copiar os arquivos de `android-app/` para o módulo `app`.
3. Implementar integração STT/TTS e backend de IA.
4. Executar checklist de acessibilidade antes de qualquer release.
