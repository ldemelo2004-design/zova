package social.zova.core
import kotlin.test.*
class PreviewCodecTest {
    @Test fun preferencesRoundTripAndSeparateScopes() {
        val value=ScopedPreferences(MatchPreferences(minAge=23,maxAge=31,onlineOnly=true),MatchPreferences(MatchMode.VIDEO,38,44))
        assertEquals(value,PreviewCodec.decodePreferences(PreviewCodec.encodePreferences(value)))
    }
    @Test fun corruptOrOldRecordsNeverCrash() {
        assertEquals(ScopedPreferences(),PreviewCodec.decodePreferences("invalid"))
        for(raw in listOf("TEXT:17:90:0","TEXT:40:20:1","TEXT:18:91:0","TEXT:18:90:9","VIDEO:x:20:1","UNKNOWN:18:90:0")) assertEquals(MatchPreferences(),PreviewCodec.decodeMatch(raw))
    }
    @Test fun navigationRestoresIndependentStacks() {
        val n=Navigation().push(10).select(Root.DISCOVER).push(9)
        val restored=PreviewCodec.decodeNavigation(PreviewCodec.encodeNavigation(n))
        assertEquals(n.root,restored.root)
        assertEquals(9,restored.route)
        assertEquals(10,restored.select(Root.HOME).route)
        assertEquals(7,restored.back().route)
    }
    @Test fun invalidNavigationUsesSafeRoot() {
        assertEquals(Navigation(),PreviewCodec.decodeNavigation("broken"))
        assertEquals(5,PreviewCodec.decodeNavigation("HOME;999;;;;").route)
    }
}
