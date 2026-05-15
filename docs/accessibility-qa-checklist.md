# Checklist de QA de Acessibilidade

## Critérios de aprovação (go/no-go)
- [ ] Ações principais funcionam sem áudio.
- [ ] Ações principais funcionam sem visão (TalkBack).
- [ ] Nenhum texto quebra com `fontScale` até 200%.
- [ ] Contraste atende AA nas telas críticas.
- [ ] Fluxos de erro são claros e acionáveis.

## Testes funcionais
- [ ] Navegação completa por TalkBack.
- [ ] Botões com área mínima de 48dp.
- [ ] Componentes com `contentDescription` e estado anunciado.
- [ ] Feedback de sucesso/erro via Snackbar e semântica.
- [ ] Entrada por voz sempre com fallback em texto.
- [ ] Saída por voz sempre com legenda.

## Perfis inclusivos
- [ ] Modo idoso validado.
- [ ] Modo baixa visão validado.
- [ ] Modo surdez validado.
- [ ] Modo motora validado.
- [ ] Modo neurodivergente validado.
