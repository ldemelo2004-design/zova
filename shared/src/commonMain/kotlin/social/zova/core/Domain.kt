package social.zova.core

enum class Capability { DISCOVERY, MESSAGING, LIVE_TEXT, LIVE_VIDEO, VOICE, COMMUNITY, PUBLISH, GAMES, STUDIO, MARKETPLACE, MODERATION }
enum class Eligibility { UNKNOWN, PENDING, VERIFIED, RESTRICTED, REVOKED }
data class Session(val actorId: String? = null, val eligibility: Eligibility = Eligibility.UNKNOWN, val serverCapabilities: Set<Capability> = emptySet()) {
    fun allows(capability: Capability): Boolean = !actorId.isNullOrBlank() && eligibility == Eligibility.VERIFIED && capability in serverCapabilities
}
enum class Root(val route: Int) { HOME(5), DISCOVER(7), SPACES(46), CONVERSATIONS(35), PROFILE(32) }
data class Navigation(val root: Root = Root.HOME, val stacks: Map<Root,List<Int>> = emptyMap()) {
    val route: Int get() = stacks[root]?.lastOrNull() ?: root.route
    fun select(next: Root) = copy(root = next)
    fun push(id: Int): Navigation {
        require(id in 1..56)
        if (id == route) return this
        return copy(stacks = stacks + (root to (stacks[root].orEmpty() + id)))
    }
    fun back(): Navigation = copy(stacks = stacks + (root to stacks[root].orEmpty().dropLast(1)))
}
enum class LivePhase { IDLE, QUEUED, RESERVED, ACTIVE, ENDED, CONTINUED }
data class LiveState(val phase: LivePhase = LivePhase.IDLE, val sessionId: String? = null, val deadlineMs: Long? = null, val revision: Long = -1) {
    fun remainingSeconds(serverNowMs: Long): Long = if (phase == LivePhase.ACTIVE) ((deadlineMs ?: serverNowMs) - serverNowMs).coerceAtLeast(0).let { (it / 1000) + if (it % 1000 == 0L) 0 else 1 } else 0
    fun canSend(serverNowMs: Long) = phase == LivePhase.ACTIVE && sessionId != null && remainingSeconds(serverNowMs) > 0
    fun canMinimize(serverNowMs: Long) = canSend(serverNowMs)
    fun applyServer(next: LiveState): LiveState {
        if (next.revision <= revision) return this
        if (phase in setOf(LivePhase.ENDED, LivePhase.CONTINUED) && next.sessionId == sessionId && next.phase !in setOf(LivePhase.ENDED, LivePhase.CONTINUED)) return this
        if (next.phase == LivePhase.ACTIVE && (next.sessionId.isNullOrBlank() || next.deadlineMs == null)) return this
        return next
    }
}
data class RecentRooms(val ids: List<String> = emptyList()) {
    fun confirmedJoin(id: String): RecentRooms {
        require(id.isNotBlank())
        return RecentRooms((listOf(id) + ids.filterNot { it == id }).take(5))
    }
}
data class RevisionedMessage(val id: String, val contextId: String, val actorId: String, val revision: Long, val body: String?, val deleted: Boolean = false) {
    fun merge(next: RevisionedMessage): RevisionedMessage {
        if (id != next.id || contextId != next.contextId || actorId != next.actorId || next.revision <= revision || deleted && !next.deleted) return this
        return if (next.deleted) next.copy(body = null) else next
    }
}
