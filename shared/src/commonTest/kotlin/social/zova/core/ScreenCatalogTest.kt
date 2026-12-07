package social.zova.core
import kotlin.test.*
class ScreenCatalogTest {
    @Test fun completeRegistry() {
        assertEquals((1..56).toList(), ScreenCatalog.screens.map { it.id })
        assertEquals(56, ScreenCatalog.screens.map { it.id }.toSet().size)
        assertEquals(setOf(5,7,46,35,32), Root.entries.map { it.route }.toSet())
        assertTrue(ScreenCatalog.screens.all { it.actions.isNotBlank() })
    }
    @Test fun ageBoundsAndScopes() {
        val p=ScopedPreferences()
        val next=p.copy(live=p.live.copy(mode=MatchMode.VIDEO).min(25).max(40))
        assertEquals(p.discovery,next.discovery)
        assertEquals(25,next.live.minAge)
        assertEquals(40,next.live.maxAge)
        assertEquals(40,next.live.min(95).minAge)
        assertEquals(25,next.live.max(10).maxAge)
        assertFailsWith<IllegalArgumentException> { MatchPreferences(minAge=17) }
    }
}
