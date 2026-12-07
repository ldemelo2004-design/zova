package social.zova.core
import kotlin.test.*
class DomainTest {
    @Test fun defaultsDeny() { assertFalse(Session().allows(Capability.MESSAGING)); assertFalse(Session("a",Eligibility.PENDING,setOf(Capability.MESSAGING)).allows(Capability.MESSAGING)); assertTrue(Session("a",Eligibility.VERIFIED,setOf(Capability.MESSAGING)).allows(Capability.MESSAGING)) }
    @Test fun tabStacks() { val n = Navigation().push(10).select(Root.DISCOVER).push(9).select(Root.HOME); assertEquals(10,n.route); assertEquals(5,n.back().route); assertEquals(9,n.select(Root.DISCOVER).route) }
    @Test fun deadlineAndMinimize() { val s = LiveState(LivePhase.ACTIVE,"x",180000,1); assertEquals(180L,s.remainingSeconds(0)); assertFalse(s.canSend(180000)); assertFalse(LiveState().canMinimize(0)); assertEquals(s,s.applyServer(s.copy(revision=0))) }
    @Test fun terminalState() { val s=LiveState(LivePhase.ENDED,"x",null,3); assertEquals(s,s.applyServer(LiveState(LivePhase.ACTIVE,"x",180000,4))) }
    @Test fun recentOnlyConfirmed() { var r=RecentRooms(); (1..7).forEach { r=r.confirmedJoin(it.toString()) }; r=r.confirmedJoin("5"); assertEquals(listOf("5","7","6","4","3"),r.ids) }
    @Test fun tombstone() { val m=RevisionedMessage("m","c","a",1,"hello"); val d=m.merge(m.copy(revision=2,deleted=true)); assertNull(d.body); assertEquals(d,d.merge(m.copy(revision=3))); assertEquals(d,d.merge(m.copy(contextId="other",revision=4))) }
}
