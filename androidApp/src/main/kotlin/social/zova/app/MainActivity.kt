package social.zova.app

import android.os.Bundle
import android.view.HapticFeedbackConstants
import android.view.SoundEffectConstants
import androidx.compose.ui.platform.LocalView
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.automirrored.outlined.Chat
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import social.zova.core.*

private val Night=Color(0xFF0B0716)
private val Panel=Color(0xFF1B1532)
private val Ink=Color(0xFFEAE6FF)
private val Muted=Color(0xFFB9ACD5)
private val Violet=Color(0xFF7A00FF)
private val Lilac=Color(0xFFA58AFF)
private val Pink=Color(0xFFFF2DA8)
private val Cyan=Color(0xFF00E5FF)
private val Lime=Color(0xFFB3FF3D)
private val Gold=Color(0xFFFFD28A)
private val Edge=Color(0xFF3B2C59)
private val Round=RoundedCornerShape(18.dp)
private val LocalFeedback=staticCompositionLocalOf<()->Unit> { {} }
private val tabLabels=listOf("Início","Descobrir","Espaços","Conversas","Perfil")
private val tabIcons=listOf(Icons.Outlined.Home,Icons.Outlined.Search,Icons.Outlined.Layers,Icons.Outlined.ChatBubbleOutline,Icons.Outlined.PersonOutline)
class MainActivity: ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val store=getSharedPreferences("zova_local_preview",MODE_PRIVATE)
        setContent {
            MaterialTheme(colorScheme=darkColorScheme(primary=Lilac,background=Night,surface=Panel,onBackground=Ink,onSurface=Ink,onPrimary=Night)) {
                Zova(store)
            }
        }
    }
}
@Composable private fun Zova(store:android.content.SharedPreferences) {
    var preview by rememberSaveable { mutableStateOf(false) }
    var nav by rememberSaveable(stateSaver=Saver<Navigation,String>(save={PreviewCodec.encodeNavigation(it)},restore={PreviewCodec.decodeNavigation(it)})) { mutableStateOf(Navigation()) }
    var prefs by remember { mutableStateOf(PreviewCodec.decodePreferences(store.getString("filters_v1",null))) }
    var draft by rememberSaveable(stateSaver=Saver<MatchPreferences,String>(save={PreviewCodec.encodeMatch(it)},restore={PreviewCodec.decodeMatch(it)})) { mutableStateOf(MatchPreferences()) }
    var filterLive by rememberSaveable { mutableStateOf(false) }
    var sounds by remember { mutableStateOf(store.getBoolean("sounds",true)) }
    var haptics by remember { mutableStateOf(store.getBoolean("haptics",true)) }
    var discoveryTab by remember { mutableStateOf("Pessoas") }
    var conversationTab by remember { mutableStateOf("Todas") }
    var spaceTab by remember { mutableStateOf("Explorar") }
    var communityTab by remember { mutableStateOf("Para você") }
    val view=LocalView.current
    val feedback:()->Unit = {
        if(sounds) view.playSoundEffect(SoundEffectConstants.CLICK)
        if(haptics) view.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP)
    }
    fun updatePrefs(next:ScopedPreferences) {
        prefs=next
        store.edit().putString("filters_v1",PreviewCodec.encodePreferences(next)).apply()
    }
    fun open(id:Int) { nav=nav.push(id) }
    fun filter(live:Boolean) { filterLive=live; draft=if(live) prefs.live else prefs.discovery; open(9) }
    BackHandler(preview) { if(nav.route!=nav.root.route) nav=nav.back() else { preview=false; nav=Navigation() } }
    CompositionLocalProvider(LocalFeedback provides feedback) {
    Scaffold(containerColor=Night,bottomBar={
        if(preview && nav.route==nav.root.route) NavigationBar(containerColor=Panel) {
            Root.entries.forEachIndexed { i,root -> NavigationBarItem(selected=nav.root==root,onClick={feedback();nav=nav.select(root)},icon={Icon(tabIcons[i],null)},label={Text(tabLabels[i],fontSize=11.sp)},colors=NavigationBarItemDefaults.colors(indicatorColor=Color(0xFF502579),selectedIconColor=Pink,selectedTextColor=Ink,unselectedIconColor=Muted,unselectedTextColor=Muted)) }
        }
    }) { p ->
        Box(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFF23103E),Night,Night))).padding(p)) {
            key(if(preview) nav.route else 0) {
                Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal=18.dp,vertical=14.dp),verticalArrangement=Arrangement.spacedBy(14.dp)) {
                    if(!preview) {
                        Brand()
                        OrbitScene("Seu universo começa aqui.","Conheça. Crie. Faça parte.",Pink,Icons.Outlined.AutoAwesome,Modifier.height(310.dp),true)
                        Text("Meet. Create. Belong.",fontSize=17.sp,color=Lilac,fontWeight=FontWeight.SemiBold)
                        Text("Uma comunidade para compartilhar paixões e criar novas histórias.",color=Muted)
                        Notice("18+ • Entrada pública bloqueada até autenticação e verificação de idade reais.")
                        OrbitButton("Explorar prévia de desenvolvimento"){preview=true}
                    } else {
                        Row(verticalAlignment=Alignment.CenterVertically) {
                            if(nav.route!=nav.root.route) IconButton(onClick={feedback();nav=nav.back()}){Icon(Icons.AutoMirrored.Outlined.ArrowBack,"Voltar")}
                            if(nav.route==5) Brand(Modifier.weight(1f)) else Text(ScreenCatalog.find(nav.route).title,fontSize=25.sp,fontWeight=FontWeight.Bold,modifier=Modifier.weight(1f))
                            if(nav.route==5) IconButton(onClick={feedback();open(37)}){Icon(Icons.Outlined.NotificationsNone,"Notificações",tint=Lilac)}
                            if(nav.route==7) IconButton(onClick={feedback();filter(false)}){Icon(Icons.Outlined.Tune,"Filtros",tint=Lilac)}
                            if(nav.route==32) IconButton(onClick={feedback();open(38)}){Icon(Icons.Outlined.Settings,"Configurações",tint=Lilac)}
                        }
                        Text("PRÉVIA DE DESENVOLVIMENTO · SEM CONTA CONECTADA",fontSize=10.sp,color=Lilac,fontWeight=FontWeight.Medium)
                        when(nav.route) {
                            5 -> {
                                OrbitScene("Bem-vindo à ZOVA","Seu universo, suas conexões.",Pink,Icons.Outlined.AutoAwesome,Modifier.height(170.dp))
                                Section("Conexões ao vivo")
                                OrbitScene("Encontre sua conexão","Texto ou vídeo · 3 minutos",Pink,Icons.Outlined.FavoriteBorder,Modifier.height(132.dp))
                                Row(horizontalArrangement=Arrangement.spacedBy(10.dp)){
                                    Tile("Chat ao vivo","Por texto",Icons.AutoMirrored.Outlined.Chat,Lilac,Modifier.weight(1f)){updatePrefs(prefs.copy(live=prefs.live.copy(mode=MatchMode.TEXT)));open(10)}
                                    Tile("Vídeo","Face a face",Icons.Outlined.Videocam,Pink,Modifier.weight(1f)){updatePrefs(prefs.copy(live=prefs.live.copy(mode=MatchMode.VIDEO)));open(10)}
                                }
                                Section("Entre em uma experiência")
                                Row(horizontalArrangement=Arrangement.spacedBy(10.dp)){
                                    Tile("Salas de voz","Converse em grupo",Icons.Outlined.Mic,Cyan,Modifier.weight(1f)){open(19)}
                                    Tile("Festas","Música e atividades",Icons.Outlined.MusicNote,Gold,Modifier.weight(1f)){open(20)}
                                }
                                Section("Seus espaços"); Notice("Comunidades indisponíveis: integração necessária.")
                                LinkRow("Explorar comunidades",Icons.Outlined.Groups,Lilac){open(14)}
                                LinkRow("Eventos",Icons.Outlined.Event,Gold){open(31)}
                            }
                            7 -> {
                                Pills(listOf("Pessoas","Afinidades"),discoveryTab){discoveryTab=it}
                                OutlinedTextField("",{},enabled=false,label={Text("Busca indisponível sem conta verificada")},singleLine=true,modifier=Modifier.fillMaxWidth(),leadingIcon={Icon(Icons.Outlined.Search,null)})
                                OrbitScene(if(discoveryTab=="Pessoas") "Novas conexões" else "Paixões em comum","Descoberta com privacidade",Cyan,Icons.Outlined.Groups,Modifier.height(170.dp))
                                LinkRow("Preferências de descoberta",Icons.Outlined.Tune,Lilac){filter(false)}
                                Notice("Busca indisponível: ainda não há integração de conta verificada. Não foi feita nenhuma consulta.")
                            }
                            9 -> {
                                Section(if(filterLive) "Preferências do ao vivo" else "Personalize sua busca")
                                Text("Idade mínima: "+draft.minAge,color=Ink)
                                Slider(draft.minAge.toFloat(),{draft=draft.min(it.toInt())},valueRange=18f..90f,steps=71)
                                Text("Idade máxima: "+draft.maxAge,color=Ink)
                                Slider(draft.maxAge.toFloat(),{draft=draft.max(it.toInt())},valueRange=18f..90f,steps=71)
                                Row(verticalAlignment=Alignment.CenterVertically){Text("Online agora",Modifier.weight(1f)); Switch(draft.onlineOnly,{feedback();draft=draft.copy(onlineOnly=it)})}
                                Notice("Aplicar salva apenas neste dispositivo. Voltar descarta o rascunho. A sincronização da conta e o catálogo geográfico ainda estão indisponíveis.")
                                OrbitButton("Aplicar filtros locais"){updatePrefs(if(filterLive)prefs.copy(live=draft)else prefs.copy(discovery=draft));nav=nav.back()}
                                OutlinedButton(onClick={feedback();draft=MatchPreferences(mode=draft.mode)},modifier=Modifier.fillMaxWidth()){Text("Restaurar padrão")}
                            }
                            10 -> {
                                Section("Uma nova conversa")
                                Pills(listOf("Texto","Vídeo"),if(prefs.live.mode==MatchMode.TEXT)"Texto" else "Vídeo"){updatePrefs(prefs.copy(live=prefs.live.copy(mode=if(it=="Texto")MatchMode.TEXT else MatchMode.VIDEO)))}
                                OrbitScene("Encontro ao vivo","Conexões reais, no seu ritmo.",Pink,Icons.Outlined.Favorite,Modifier.height(225.dp))
                                LinkRow("Preferências · "+prefs.live.minAge+"–"+prefs.live.maxAge+" anos",Icons.Outlined.Tune,Lilac){filter(true)}
                                Notice("A busca ao vivo exige elegibilidade adulta e sessão autorizada no servidor. Nenhuma fila simulada.")
                                Button(onClick={},enabled=false,modifier=Modifier.fillMaxWidth().heightIn(min=48.dp)){Text("Encontro indisponível")}
                            }
                            46 -> {
                                Section("Seu próximo encontro")
                                Pills(listOf("Explorar","Meus espaços"),spaceTab){spaceTab=it}
                                if(spaceTab=="Meus espaços") Notice("Participações indisponíveis sem conta conectada.") else {
                                    Row(horizontalArrangement=Arrangement.spacedBy(10.dp)){Tile("Comunidades","Paixões em comum",Icons.Outlined.Groups,Lilac,Modifier.weight(1f)){open(14)};Tile("Salas geográficas","Converse perto de você",Icons.Outlined.Public,Cyan,Modifier.weight(1f)){open(17)}}
                                    OrbitScene("Salas de voz e festas","Música, bate-papo e encontros",Pink,Icons.Outlined.Mic,Modifier.height(130.dp))
                                    Row(horizontalArrangement=Arrangement.spacedBy(10.dp)){Tile("Voz","Salas",Icons.Outlined.Mic,Pink,Modifier.weight(1f)){open(19)};Tile("Festas","Atividades",Icons.Outlined.Celebration,Gold,Modifier.weight(1f)){open(20)}}
                                    Row(horizontalArrangement=Arrangement.spacedBy(10.dp)){Tile("Assistir juntos","Cinema",Icons.Outlined.PlayCircleOutline,Pink,Modifier.weight(1f)){open(21)};Tile("Música juntos","Fila compartilhada",Icons.Outlined.Headphones,Cyan,Modifier.weight(1f)){open(22)}}
                                    Section("Outras experiências")
                                    LinkRow("Jogos sociais",Icons.Outlined.SportsEsports,Lime){open(29)}
                                    LinkRow("Roleplay",Icons.Outlined.AutoStories,Lilac){open(26)}
                                    LinkRow("Eventos",Icons.Outlined.Event,Gold){open(31)}
                                    LinkRow("Publicações",Icons.Outlined.Forum,Pink){open(23)}
                                    OrbitButton("Criar sala"){open(47)}
                                }
                            }
                            14 -> { Pills(listOf("Para você","Minhas"),communityTab){communityTab=it}; OrbitScene("Encontre sua comunidade","Anime, jogos, arte, música e RP",Pink,Icons.Outlined.Groups,Modifier.height(180.dp)); Notice("Diretório indisponível sem conta verificada."); }
                            17 -> { OrbitScene("Conversas sem fronteiras","País · Estado · Cidade",Cyan,Icons.Outlined.Public,Modifier.height(185.dp)); Section("Recentes"); Notice("Nenhuma entrada confirmada. A localização deve vir do catálogo oficial.") }
                            19 -> { OrbitScene("Salas de voz","Escute, converse, compartilhe.",Cyan,Icons.Outlined.Mic,Modifier.height(200.dp)); Section("Participantes"); Notice("Nenhuma sala ou participante conectado. Microfone não solicitado.") }
                            20 -> { OrbitScene("Festa social","Uma noite no universo ZOVA",Pink,Icons.Outlined.Celebration,Modifier.height(200.dp)); Row(horizontalArrangement=Arrangement.spacedBy(10.dp)){Tile("Música","Ouvir juntos",Icons.Outlined.MusicNote,Pink,Modifier.weight(1f)){open(22)};Tile("Jogos","Jogar juntos",Icons.Outlined.SportsEsports,Cyan,Modifier.weight(1f)){open(29)}};Notice("Festas indisponíveis: nenhum serviço conectado.") }
                            21 -> { OrbitScene("Sessão de cinema","Assista em um espaço compartilhado",Lilac,Icons.Outlined.PlayCircleOutline,Modifier.height(220.dp)); Section("Fila de vídeos"); Notice("Nenhuma sessão ou provedor de reprodução autorizado.") }
                            22 -> { OrbitScene("Fila compartilhada","Música para todos",Cyan,Icons.Outlined.Headphones,Modifier.height(170.dp)); Section("Na fila"); Notice("Nenhuma música carregada. A reprodução sincronizada não está habilitada.") }
                            23 -> { OrbitScene("Criações e discussões","Compartilhe o que você ama",Pink,Icons.Outlined.Forum,Modifier.height(170.dp)); Notice("Publicações indisponíveis: serviço ainda não integrado.") }
                            26 -> { OrbitScene("Histórias sem fronteiras","Crie personagens e mundos",Lilac,Icons.Outlined.AutoStories,Modifier.height(200.dp)); Section("Meus personagens"); Notice("Nenhum personagem sincronizado."); Section("Sessões"); Notice("Nenhuma sessão disponível.") }
                            29 -> { OrbitScene("Jogue junto","Desafios sociais e partidas",Lime,Icons.Outlined.SportsEsports,Modifier.height(170.dp)); Section("Catálogo"); listOf("Jogo da velha","Reversi","Quiz","Desenho e adivinha").forEach { Text(it,color=Muted,modifier=Modifier.fillMaxWidth().background(Panel,Round).padding(16.dp)) }; Notice("Partidas online dependem do motor de jogo autorizado.") }
                            31 -> { OrbitScene("Eventos","Encontros, desafios e momentos",Gold,Icons.Outlined.Event,Modifier.height(180.dp)); Section("Próximos eventos"); Notice("Eventos indisponíveis sem integração.") }
                            35 -> { Pills(listOf("Todas","Arquivadas"),conversationTab){conversationTab=it}; LinkRow("Solicitações",Icons.Outlined.MailOutline,Pink){open(44)}; Section("Mensagens"); Notice("Conversas indisponíveis: não há sessão autenticada.") }
                            44 -> { Section("Solicitações de conversa"); Notice("Solicitações indisponíveis sem conta autenticada e autorização no servidor.") }
                            32 -> {
                                OrbitScene("Seu universo","Personalize seu perfil",Pink,Icons.Outlined.PersonOutline,Modifier.height(180.dp))
                                Notice("Nenhuma conta conectada.")
                                LinkRow("Personalização",Icons.Outlined.Palette,Pink){open(34)}
                                LinkRow("Meu cartão de apresentação",Icons.Outlined.Badge,Cyan){open(56)}
                                LinkRow("Minha coleção",Icons.Outlined.Inventory2,Lilac){open(43)}
                                LinkRow("Estúdio criativo",Icons.Outlined.Brush,Pink){open(41)}
                                LinkRow("Marketplace",Icons.Outlined.Storefront,Gold){open(42)}
                            }
                            34 -> { OrbitScene("Prévia do perfil","Molduras, banners e efeitos",Pink,Icons.Outlined.Palette,Modifier.height(220.dp)); Notice("A personalização permanente exige conta e itens autorizados.") }
                            37 -> { Section("Notificações"); Notice("Notificações indisponíveis sem integração."); LinkRow("Preferências",Icons.Outlined.Settings,Lilac){open(38)} }
                            38 -> {
                                Section("Preferências locais")
                                Row(verticalAlignment=Alignment.CenterVertically){Text("Som de toque",Modifier.weight(1f));Switch(sounds,{sounds=it;store.edit().putBoolean("sounds",it).apply();if(it)view.playSoundEffect(SoundEffectConstants.CLICK)})}
                                Row(verticalAlignment=Alignment.CenterVertically){Text("Feedback tátil",Modifier.weight(1f));Switch(haptics,{haptics=it;store.edit().putBoolean("haptics",it).apply();if(it)view.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP)})}
                                Notice("Preferências locais. O som e o feedback tátil respeitam os ajustes e recursos do Android.")
                                LinkRow("Conta e segurança",Icons.Outlined.Shield,Lime){open(53)}
                                LinkRow("Minhas denúncias",Icons.Outlined.Flag,Pink){open(55)}
                                OutlinedButton(onClick={feedback();preview=false;nav=Navigation()},modifier=Modifier.fillMaxWidth()){Text("Sair da prévia")}
                            }
                            41 -> { OrbitScene("Crie do seu jeito","Arte, decoração e colecionáveis",Pink,Icons.Outlined.Brush,Modifier.height(210.dp)); Section("Estúdio"); Notice("Editor, exportação e publicação ainda não integrados.") }
                            42 -> { OrbitScene("Marketplace","Colecionáveis para expressar seu estilo",Gold,Icons.Outlined.Storefront,Modifier.height(190.dp)); LinkRow("Minha coleção",Icons.Outlined.Inventory2,Lilac){open(43)}; Notice("Nenhum item autorizado. Não há moeda ou compra simulada.") }
                            43 -> { OrbitScene("Minha coleção","Seus itens, seu estilo",Lilac,Icons.Outlined.Inventory2,Modifier.height(160.dp)); Notice("Coleção indisponível sem conta conectada.") }
                            47 -> { Section("Um novo encontro"); Notice("A criação de salas exige conta verificada, capacidade e regras do servidor.") }
                            53 -> { Section("Proteja sua conta"); Notice("Nenhuma sessão autenticada. Senha, e-mail, revogação, exportação e exclusão não disponíveis.") }
                            55 -> { Section("Acompanhe seus relatos"); Notice("Não há protocolos autenticados disponíveis.") }
                            56 -> { OrbitScene("Apresente-se","Seu cartão de apresentação",Cyan,Icons.Outlined.Badge,Modifier.height(200.dp)); Notice("O cartão só pode ser editado e publicado com uma conta verificada.") }
                            else -> Notice("Rota ainda não implementada. Nenhuma operação será executada.")
                        }
                    }
                }
            }
        }
    }
    }
}
@Composable private fun Brand(modifier:Modifier=Modifier) { Row(modifier,verticalAlignment=Alignment.CenterVertically){Image(painterResource(R.drawable.zova_symbol),"Símbolo ZOVA",Modifier.size(46.dp));Spacer(Modifier.width(8.dp));Text("ZOVA",fontSize=31.sp,fontWeight=FontWeight.Black,color=Ink,letterSpacing=1.sp)} }
@Composable private fun Section(text:String){Text(text,fontSize=20.sp,fontWeight=FontWeight.Bold,color=Ink)}
@Composable private fun Notice(text:String){Row(Modifier.fillMaxWidth().background(Panel,Round).border(1.dp,Edge,Round).padding(13.dp),verticalAlignment=Alignment.CenterVertically){Icon(Icons.Outlined.Info,null,tint=Lime,modifier=Modifier.size(20.dp));Spacer(Modifier.width(10.dp));Text(text,color=Muted,fontSize=13.sp)}}
@Composable private fun OrbitButton(text:String,onClick:()->Unit){val feedback=LocalFeedback.current;Box(Modifier.fillMaxWidth().heightIn(min=50.dp).clip(Round).background(Brush.horizontalGradient(listOf(Color(0xFFAC24D8),Violet))).clickable(onClick={feedback();onClick()}).padding(14.dp),contentAlignment=Alignment.Center){Text(text,color=Color.White,fontWeight=FontWeight.Bold)}}
@Composable private fun Pills(values:List<String>,selected:String,choose:(String)->Unit){val feedback=LocalFeedback.current;Row(Modifier.horizontalScroll(rememberScrollState()),horizontalArrangement=Arrangement.spacedBy(8.dp)){values.forEach { v -> FilterChip(selected=v==selected,onClick={feedback();choose(v)},label={Text(v)},colors=FilterChipDefaults.filterChipColors(selectedContainerColor=Color(0xFF6631A9),selectedLabelColor=Ink,labelColor=Muted)) }}}
@Composable private fun Tile(title:String,sub:String,icon:ImageVector,accent:Color,modifier:Modifier=Modifier,onClick:()->Unit){val feedback=LocalFeedback.current;Column(modifier.fillMaxWidth().heightIn(min=108.dp).clip(Round).background(Brush.linearGradient(listOf(accent.copy(alpha=.24f),Panel,Night))).border(1.dp,accent.copy(alpha=.38f),Round).clickable(onClick={feedback();onClick()}).padding(13.dp),verticalArrangement=Arrangement.spacedBy(6.dp)){Icon(icon,null,tint=accent,modifier=Modifier.size(27.dp));Text(title,fontSize=16.sp,fontWeight=FontWeight.Bold);Text(sub,color=Muted,fontSize=12.sp)}}
@Composable private fun LinkRow(title:String,icon:ImageVector,accent:Color,onClick:()->Unit){val feedback=LocalFeedback.current;Row(Modifier.fillMaxWidth().clip(Round).background(Panel).clickable(onClick={feedback();onClick()}).padding(14.dp),verticalAlignment=Alignment.CenterVertically){Icon(icon,null,tint=accent);Spacer(Modifier.width(12.dp));Text(title,Modifier.weight(1f),fontWeight=FontWeight.Medium);Icon(Icons.Outlined.ChevronRight,null,tint=Muted)}}
@Composable private fun OrbitScene(title:String,sub:String,accent:Color,icon:ImageVector,modifier:Modifier=Modifier,brand:Boolean=false) {
    Box(modifier.fillMaxWidth().clip(Round).background(Brush.linearGradient(listOf(Color(0xFF32135F),Color(0xFF190D31),Night))).border(1.dp,accent.copy(alpha=.48f),Round)) {
        Canvas(Modifier.matchParentSize()) {
            val center=Offset(size.width*.76f,size.height*.40f)
            drawCircle(Brush.radialGradient(listOf(accent.copy(alpha=.40f),Color.Transparent),center,size.width*.38f),size.width*.38f,center)
            rotate(-28f,center){drawOval(accent.copy(alpha=.55f),Offset(center.x-size.width*.22f,center.y-size.height*.12f),Size(size.width*.44f,size.height*.24f),style=Stroke(2.dp.toPx()));drawOval(Cyan.copy(alpha=.34f),Offset(center.x-size.width*.28f,center.y-size.height*.17f),Size(size.width*.56f,size.height*.34f),style=Stroke(1.dp.toPx()))}
            repeat(24){i->val x=((i*71+13)%251)/251f*size.width;val y=((i*97+17)%193)/193f*size.height;drawCircle(if(i%4==0) Cyan else Ink.copy(alpha=.52f),if(i%5==0) 2.dp.toPx() else .8.dp.toPx(),Offset(x,y))}
        }
        if(brand) Image(painterResource(R.drawable.zova_symbol),"ZOVA",Modifier.align(Alignment.TopCenter).padding(top=28.dp).size(144.dp))
        else Icon(icon,null,Modifier.align(Alignment.TopEnd).padding(top=18.dp,end=30.dp).size(64.dp),tint=accent)
        Column(Modifier.align(Alignment.BottomStart).fillMaxWidth().background(Brush.verticalGradient(listOf(Color.Transparent,Night.copy(alpha=.85f)))).padding(18.dp),verticalArrangement=Arrangement.spacedBy(6.dp)){Text(title,fontSize=if(brand)30.sp else 23.sp,fontWeight=FontWeight.Black,color=Ink);Text(sub,color=Muted,fontSize=13.sp)}
    }
}
