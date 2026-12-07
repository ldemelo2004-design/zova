package social.zova.core

/** Local preview only. Never an authoritative account or eligibility record. */
object PreviewCodec {
    fun encodeMatch(p: MatchPreferences): String =
        listOf(p.mode.name,p.minAge,p.maxAge,if(p.onlineOnly)1 else 0).joinToString(":")
    fun decodeMatch(raw: String?): MatchPreferences {
        val parts=raw?.split(":") ?: return MatchPreferences()
        if(parts.size!=4) return MatchPreferences()
        val mode=MatchMode.entries.firstOrNull { it.name==parts[0] } ?: return MatchPreferences()
        val min=parts[1].toIntOrNull() ?: return MatchPreferences()
        val max=parts[2].toIntOrNull() ?: return MatchPreferences()
        if(min !in 18..90 || max !in min..90 || parts[3] !in listOf("0","1")) return MatchPreferences()
        return MatchPreferences(mode,min,max,parts[3]=="1")
    }
    fun encodePreferences(p:ScopedPreferences):String = encodeMatch(p.discovery)+";"+encodeMatch(p.live)
    fun decodePreferences(raw:String?):ScopedPreferences {
        val parts=raw?.split(";") ?: return ScopedPreferences()
        if(parts.size!=2)return ScopedPreferences()
        return ScopedPreferences(decodeMatch(parts[0]),decodeMatch(parts[1]))
    }
    fun encodeNavigation(n:Navigation):String = n.root.name+";"+Root.entries.joinToString(";"){ n.stacks[it].orEmpty().joinToString(",") }
    fun decodeNavigation(raw:String?):Navigation {
        val parts=raw?.split(";") ?: return Navigation()
        if(parts.size!=Root.entries.size+1)return Navigation()
        val root=Root.entries.firstOrNull { it.name==parts[0] } ?: return Navigation()
        val stacks=Root.entries.mapIndexed { i,r ->
            val ids=parts[i+1].split(",").mapNotNull{it.toIntOrNull()?.takeIf { id->id in 1..56 }}
            r to ids.takeLast(32)
        }.toMap()
        return Navigation(root,stacks)
    }
}
