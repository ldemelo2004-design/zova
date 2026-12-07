package social.zova.core

data class ScreenSpec(val id: Int, val title: String, val group: String, val actions: String)
object ScreenCatalog {
    val screens = listOf(
        ScreenSpec(1, "ZOVA", "Acesso", "Criar conta → 03; Entrar → 02; política e termos"),
        ScreenSpec(2, "Entrar", "Acesso", "Autenticação; recuperar senha; retornar"),
        ScreenSpec(3, "Criar conta", "Acesso", "Consentimento; confirmação de e-mail; verificação"),
        ScreenSpec(4, "Verificação de idade", "Acesso", "Provedor real; status; suporte; recurso"),
        ScreenSpec(5, "Início", "Principal", "Chat/vídeo → 10; voz/festas → 19/20; comunidade; eventos; notificações"),
        ScreenSpec(6, "Seu perfil", "Acesso", "Foto; localização; interesses; salvar"),
        ScreenSpec(7, "Descobrir", "Principal", "Busca; filtros → 09; perfil → 08"),
        ScreenSpec(8, "Perfil de visitante", "Descoberta", "Seguir; solicitar mensagem; bloquear; denunciar"),
        ScreenSpec(9, "Filtros", "Descoberta", "Aplicar revisão; escolher localização; restaurar; cancelar"),
        ScreenSpec(10, "Encontro ao vivo", "Live", "Texto/vídeo; filtros independentes; encontrar"),
        ScreenSpec(11, "Buscando conexão", "Live", "Cancelar fila; reserva; consentimento"),
        ScreenSpec(12, "Chat ao vivo", "Live", "Mensagens; continuar; pular; encerrar; denunciar"),
        ScreenSpec(13, "Chamada de vídeo", "Live", "Mic/câmera; chat; encerrar; denunciar; continuar"),
        ScreenSpec(14, "Comunidades", "Espaços", "Busca; comunidade; criar"),
        ScreenSpec(15, "Comunidade", "Espaços", "Participar; publicar; sala; evento; regras; denúncia"),
        ScreenSpec(16, "Criar comunidade", "Espaços", "Campos; capa; confirmar; cancelar"),
        ScreenSpec(17, "Salas geográficas", "Espaços", "Localidade; sala; recentes; busca"),
        ScreenSpec(18, "Escolher localização", "Espaços", "Catálogo hierárquico; confirmar; localização do perfil"),
        ScreenSpec(19, "Sala de voz", "Espaços", "Pedir fala; microfone; membros; denúncia; sair; chat"),
        ScreenSpec(20, "Festa social", "Espaços", "Música; jogos; moderação; chat; sair"),
        ScreenSpec(21, "Assistir juntos", "Espaços", "Reprodução autorizada; fila; opt-out; chat"),
        ScreenSpec(22, "Música juntos", "Espaços", "Fila; adicionar; ordenar; pausar; opt-out"),
        ScreenSpec(23, "Publicações", "Conteúdo", "Reação; comentário; editar; apagar; denunciar; salvar; criar"),
        ScreenSpec(24, "Nova publicação", "Conteúdo", "Tipo; mídia; revisão; rascunho; cancelar"),
        ScreenSpec(25, "Diário de voz", "Conteúdo", "Gravar; cortar; reproduzir; audiência; publicar; apagar"),
        ScreenSpec(26, "Roleplay", "Espaços", "Personagens; sessões; denúncia"),
        ScreenSpec(27, "Criar personagem", "Espaços", "Retrato; editar; salvar; excluir"),
        ScreenSpec(28, "Sessão de RP", "Espaços", "Personagem; mensagem; limites; sair; denúncia"),
        ScreenSpec(29, "Jogos sociais", "Espaços", "Selecionar jogo; lobby; convite; voltar"),
        ScreenSpec(30, "Jogo da velha", "Espaços", "Jogada revisionada; convite; revanche; sair"),
        ScreenSpec(31, "Eventos", "Espaços", "Evento; RSVP; criar; lembrete; cancelar"),
        ScreenSpec(32, "Meu perfil", "Principal", "Editar; visitante; personalizar; coleção; configurações; cartão"),
        ScreenSpec(33, "Editar perfil", "Perfil", "Foto; destaques; localização; salvar CAS; cancelar"),
        ScreenSpec(34, "Personalizar", "Perfil", "Preview; aplicar; upload; reset"),
        ScreenSpec(35, "Conversas", "Principal", "Thread; solicitações; arquivadas; busca"),
        ScreenSpec(36, "Conversa", "Conversas", "Enviar; responder; editar; reagir; ocultar; apagar; copiar; denunciar; encaminhar"),
        ScreenSpec(37, "Notificações", "Conta", "Destino autorizado; ler; agrupar; preferências"),
        ScreenSpec(38, "Configurações", "Conta", "Preferências; bloqueios; sessões; exportar; excluir; sair; segurança; denúncias"),
        ScreenSpec(39, "Denunciar conteúdo", "Segurança", "Motivo; protocolo; bloqueio separado; cancelar"),
        ScreenSpec(40, "Painel de moderação", "Segurança", "Caso; atribuir; decisão; recurso; escalada"),
        ScreenSpec(41, "Estúdio criativo", "Criação", "Editor; desfazer; refazer; exportar; salvar; revisão"),
        ScreenSpec(42, "Marketplace", "Criação", "Detalhes; adquirir; presentear; trocar; denunciar; coleção"),
        ScreenSpec(43, "Minha coleção", "Criação", "Selecionar; preview; aplicar; presentear"),
        ScreenSpec(44, "Solicitações", "Conversas", "Aceitar; recusar; enviadas; cancelar; bloquear; denunciar"),
        ScreenSpec(45, "Estado da conexão", "Conta", "Retry idempotente; cancelar; sair; restabelecer"),
        ScreenSpec(46, "Espaços", "Principal", "Comunidades; geográficas; voz/festa; watch/música; jogos/RP; eventos; criar"),
        ScreenSpec(47, "Criar sala", "Espaços", "Tipo; opções; criar; convite; cancelar"),
        ScreenSpec(48, "Sala de cidade", "Espaços", "Avatar; mensagem; denúncia; voltar; reconectar"),
        ScreenSpec(49, "Gerenciar comunidade", "Espaços", "Aprovar; rejeitar; mute; kick; ban; moderador; transferência; encerrar"),
        ScreenSpec(50, "Verificação em análise", "Acesso", "Atualizar; suporte; recurso; sair; aprovar"),
        ScreenSpec(51, "Conexão mútua", "Live", "Abrir conversa; retornar; origem"),
        ScreenSpec(52, "Vídeo em grupo", "Espaços", "Câmera; mic; chat; participantes; denunciar; sair; host"),
        ScreenSpec(53, "Conta e segurança", "Conta", "Alterar; confirmar; revogar; exportar; excluir"),
        ScreenSpec(54, "Moldura lunar", "Criação", "Obter; preview; denúncia; voltar"),
        ScreenSpec(55, "Minhas denúncias", "Segurança", "Status; ajuda; recurso"),
        ScreenSpec(56, "Meu cartão de apresentação", "Perfil", "Editar; preview; visibilidade; salvar; remover")
    )
    fun find(id: Int): ScreenSpec = screens.first { it.id == id }
}
enum class MatchMode { TEXT, VIDEO }
data class MatchPreferences(val mode: MatchMode = MatchMode.TEXT, val minAge: Int = 18, val maxAge: Int = 90, val onlineOnly: Boolean = false) {
    init { require(minAge in 18..90 && maxAge in minAge..90) }
    fun min(value: Int) = copy(minAge = value.coerceIn(18, maxAge))
    fun max(value: Int) = copy(maxAge = value.coerceIn(minAge, 90))
}
data class ScopedPreferences(val discovery: MatchPreferences = MatchPreferences(), val live: MatchPreferences = MatchPreferences())
