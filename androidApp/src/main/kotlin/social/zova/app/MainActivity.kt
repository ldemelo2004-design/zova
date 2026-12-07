package social.zova.app
import android.os.Bundle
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import social.zova.core.*

private val Bg=Color(0xFF100C20); private val Surface=Color(0xFF1B1532); private val Line=Color(0xFF3B2C59)
private val Ink=Color(0xFFF4EEFF); private val Muted=Color(0xFFB9ACD5); private val Purple=Color(0xFF7A35F4)
private val Primary=Color(0xFFA58AFF); private val Pink=Color(0xFFFF52B8); private val Cyan=Color(0xFF42E2F5)
class MainActivity: ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); setContent { MaterialTheme(colorScheme=darkColorScheme(primary=Primary,background=Bg,surface=Surface,onBackground=Ink,onSurface=Ink)) { Zova() } } }
}
private val tabs=listOf("Início","Descobrir","Espaços","Conversas","Perfil")
private val icons=listOf(Icons.Outlined.Home,Icons.Outlined.Search,Icons.Outlined.Layers,Icons.Outlined.ChatBubbleOutline,Icons.Outlined.PersonOutline)
@Composable private fun Zova() {
    var preview by remember { mutableStateOf(false) }; var nav by remember { mutableStateOf(Navigation()) }
    BackHandler(preview) { if(nav.route!=nav.root.route) nav=nav.back() else preview=false }
    Scaffold(containerColor=Bg, bottomBar={
        if(preview) NavigationBar(containerColor=Surface) { Root.entries.forEachIndexed { i,root -> NavigationBarItem(selected=nav.root==root,onClick={nav=nav.select(root)},icon={Icon(icons[i],null)},label={Text(tabs[i],fontSize=11.sp)},colors=NavigationBarItemDefaults.colors(indicatorColor=Color(0xFF3B285E),selectedIconColor=Primary,selectedTextColor=Primary,unselectedIconColor=Muted,unselectedTextColor=Muted)) } }
    }) { p ->
        Column(Modifier.fillMaxSize().padding(p).verticalScroll(rememberScrollState()).padding(18.dp),verticalArrangement=Arrangement.spacedBy(16.dp)) {
            Row(verticalAlignment=Alignment.CenterVertically) { Image(painterResource(R.drawable.zova_symbol),"Símbolo ZOVA",Modifier.size(42.dp)); Spacer(Modifier.width(10.dp)); Text("ZOVA",fontSize=30.sp,fontWeight=FontWeight.Black,color=Ink,modifier=Modifier.weight(1f)); if(preview) TextButton(onClick={preview=false}) { Text("Sair da prévia") } }
            if(!preview) {
                Box(Modifier.fillMaxWidth().height(220.dp).background(Brush.linearGradient(listOf(Color(0xFF2F145A),Color(0xFF592D88),Bg)),RoundedCornerShape(24.dp)).padding(24.dp)) { Column(Modifier.align(Alignment.CenterStart)) { Text("✧",fontSize=56.sp,color=Pink); Text("Seu universo começa aqui.",fontSize=30.sp,fontWeight=FontWeight.Bold); Text("Conheça. Crie. Faça parte.",color=Muted) } }
                Text("Exclusivo para adultos • 18+",color=Primary)
                Text("Acesso indisponível: integração de conta e verificação de idade ainda não concluídas.",color=Muted)
                Button(onClick={},enabled=false,modifier=Modifier.fillMaxWidth().heightIn(min=48.dp)){Text("Entrar")}
                OutlinedButton(onClick={preview=true},modifier=Modifier.fillMaxWidth().heightIn(min=48.dp)){Text("Explorar prévia local")}
            } else {
                Text("PRÉVIA LOCAL · sem conexão com usuários",color=Primary,fontSize=12.sp)
                if(nav.route!=nav.root.route) { TextButton(onClick={nav=nav.back()}) { Text("‹ Voltar") }; Text("Recurso não conectado",fontSize=24.sp,fontWeight=FontWeight.Bold); Text("Esta operação exige integração e autorização verificadas. Nenhum dado foi enviado.",color=Muted) }
                else when(nav.root) {
                    Root.HOME -> { Text("Seu universo",color=Muted); Text("Bem-vindo à ZOVA ✦",fontSize=27.sp,fontWeight=FontWeight.Bold)
                        Tile("Conexões ao vivo","Escolha como conversar",Icons.Outlined.Bolt,Primary){nav=nav.push(10)}
                        Row(horizontalArrangement=Arrangement.spacedBy(10.dp)){Tile("Chat ao vivo","3 minutos",Icons.Outlined.Chat,Primary,Modifier.weight(1f)){nav=nav.push(10)};Tile("Vídeo","Face a face",Icons.Outlined.Videocam, Pink,Modifier.weight(1f)){nav=nav.push(13)}}
                        Text("Entre em uma experiência",fontSize=22.sp,fontWeight=FontWeight.Bold)
                        Row(horizontalArrangement=Arrangement.spacedBy(10.dp)){Tile("Salas de voz","Em grupo",Icons.Outlined.Mic,Cyan,Modifier.weight(1f)){nav=nav.push(19)};Tile("Festas","Atividades sociais",Icons.Outlined.MusicNote,Color(0xFFFFD28A),Modifier.weight(1f)){nav=nav.push(20)}}
                        Text("Seus espaços",fontSize=22.sp,fontWeight=FontWeight.Bold); Text("Nenhum espaço conectado.",color=Muted)
                    }
                    Root.DISCOVER -> { Text("Descobrir",fontSize=28.sp,fontWeight=FontWeight.Bold); Tile("Filtros","Preferências independentes",Icons.Outlined.Tune,Primary){nav=nav.push(9)}; Text("A busca de pessoas requer acesso verificado.",color=Muted) }
                    Root.SPACES -> { Text("Espaços",fontSize=28.sp,fontWeight=FontWeight.Bold); listOf(Triple("Comunidades",14,Icons.Outlined.Groups),Triple("Salas geográficas",17,Icons.Outlined.Public),Triple("Jogos sociais",29,Icons.Outlined.SportsEsports),Triple("Roleplay",26,Icons.Outlined.AutoStories),Triple("Eventos",31,Icons.Outlined.Event),Triple("Estúdio criativo",41,Icons.Outlined.Brush)).forEach { (name,id,icon)->Tile(name,"Aguardando integração",icon,Primary){nav=nav.push(id)} } }
                    Root.CONVERSATIONS -> { Text("Conversas",fontSize=28.sp,fontWeight=FontWeight.Bold); Text("Nenhuma conversa disponível nesta prévia.",color=Muted); Tile("Solicitações","Acesso verificado necessário",Icons.Outlined.MailOutline,Primary){nav=nav.push(44)} }
                    Root.PROFILE -> { Text("Meu perfil",fontSize=28.sp,fontWeight=FontWeight.Bold); Text("Nenhuma conta conectada.",color=Muted); Tile("Configurações","Conta e segurança",Icons.Outlined.Settings,Primary){nav=nav.push(38)} }
                }
            }
        }
    }
}
@Composable private fun Tile(title:String,subtitle:String,icon:ImageVector,accent:Color,modifier:Modifier=Modifier,onClick:()->Unit) {
    Column(modifier.fillMaxWidth().heightIn(min=102.dp).background(Brush.linearGradient(listOf(accent.copy(alpha=.23f),Surface)),RoundedCornerShape(18.dp)).border(1.dp,Line,RoundedCornerShape(18.dp)).clickable(onClick=onClick).padding(14.dp),verticalArrangement=Arrangement.spacedBy(6.dp)) { Icon(icon,null,tint=accent); Text(title,fontWeight=FontWeight.Bold,fontSize=17.sp); Text(subtitle,color=Muted,fontSize=13.sp) }
}
