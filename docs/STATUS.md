# ZOVA — ledger inicial
Fonte: ZIP ZOVA_NATIVE_ANDROID_IOS (1), 56 telas, 19 fluxos (13_fluxo.png tem zero bytes), tokens e contrato mestre. A prancha original é referência artística; nenhuma tela raster foi usada como UI.

| Sistema | Estado |
|---|---|
| Android / iOS | IMPLEMENTADO PARCIAL / NÃO TESTADO: shell nativo de acesso e cinco abas, preview local |
| KMP | IMPLEMENTADO / NÃO TESTADO: domínio puro de capacidades, navegação, prazo live, revisões de mensagens e histórico confirmado |
| Auth e idade, secure storage | BLOQUEADO: sem integração e provedor verificado |
| Perfil e descoberta | NÃO IMPLEMENTADO: dados e ações reais |
| Chat live, voz, vídeo, consentimento | NÃO IMPLEMENTADO: backend e TURN/SFU, política iOS |
| Conversas | NÃO IMPLEMENTADO: RPCs, RLS, mídia, cache e persistência |
| Comunidades, espaços, salas geográficas, publicações, RP | NÃO IMPLEMENTADO |
| Jogos, eventos, studio, coleção, marketplace | NÃO IMPLEMENTADO |
| Report, bloqueio, moderação, notificações, segurança de conta | NÃO IMPLEMENTADO |
| Acessibilidade / dispositivo físico / capacidade / lojas | NÃO TESTADO |

DIZ: leitura de AGENTS.md e DIZ_TOTAL_INTEGRITY_PROMPT.md identificou o projeto autorizado existente, as regras de preservar dados e quatro checks obrigatórios se DIZ for alterado. Auditoria do schema, RPC, grants, RLS, CI e backup ainda não realizada. Nenhuma alteração DIZ/Supabase. Não habilitar recursos sociais enquanto verificação adulta real, autorização, segurança operacional e integrações não passarem.

Próximo gate: inventário real de RPCs e autorização, backup/restauração em ambiente isolado, autenticação com armazenamento seguro nativo, contrato de elegibilidade de servidor. Sem chaves privadas, custos ou lançamento.

## Incidente CI 2026-12-07
- Android FAIL: runs 47841168090 e 47841361133, etapa sdkmanager, exit 127 (command not found). Nenhum teste ou APK executado.
- iOS: ainda na fila no momento do diagnóstico.
- Correção: instalação explícita do Android SDK em ambos os runners, versão fixa dos command-line tools, verificação do SDK, compatibilidade JVM 17, cancelamento de builds obsoletos, disparo manual e falha quando o artefato não existir.
- Validação da revisão corrigida: PENDENTE. Não confundir a correção de configuração com aprovação do build ou funcionalidade online.
