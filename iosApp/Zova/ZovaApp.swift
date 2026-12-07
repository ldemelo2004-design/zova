import SwiftUI
import ZovaCore

@main struct ZovaApp: App {
    var body: some Scene { WindowGroup { ZovaView().preferredColorScheme(.dark) } }
}
private let bg = Color(red: 16/255, green: 12/255, blue: 32/255)
private let surface = Color(red: 27/255, green: 21/255, blue: 50/255)
private let primary = Color(red: 165/255, green: 138/255, blue: 1)
struct ZovaView: View {
    @State private var preview = false
    @State private var tab = 0
    private let labels = ["Início","Descobrir","Espaços","Conversas","Perfil"]
    private let icons = ["house","magnifyingglass","square.3.layers.3d","bubble.left","person"]
    var body: some View {
        ZStack {
            bg.ignoresSafeArea()
            if preview {
                TabView(selection: $tab) {
                    ForEach(0..<5) { i in
                        NavigationStack { ScrollView { VStack(alignment: .leading, spacing: 16) {
                            Text("PRÉVIA LOCAL · sem conexão com usuários").font(.caption).foregroundStyle(primary)
                            content(i)
                        }.padding(18) }.background(bg).navigationTitle(i == 0 ? "✦ ZOVA" : labels[i]).toolbar { Button("Sair da prévia") { preview = false } } }
                        .tabItem { Label(labels[i], systemImage: icons[i]) }.tag(i)
                    }
                }.tint(primary)
            } else {
                ScrollView { VStack(alignment: .leading, spacing: 18) {
                    HStack(spacing:10) { ZovaSymbol().frame(width:48,height:48); Text("ZOVA").font(.largeTitle.bold()) }
                    VStack(alignment: .leading, spacing: 12) {
                        Text("✧").font(.system(size: 56)).foregroundStyle(.pink)
                        Text("Seu universo começa aqui.").font(.largeTitle.bold())
                        Text("Conheça. Crie. Faça parte.")
                    }.frame(maxWidth: .infinity, alignment: .leading).padding(24).background(LinearGradient(colors:[.purple.opacity(0.8), surface],startPoint:.topLeading,endPoint:.bottomTrailing),in:RoundedRectangle(cornerRadius:24))
                    Text("Exclusivo para adultos • 18+").foregroundStyle(primary)
                    Text("Acesso indisponível: integração de conta e verificação de idade ainda não concluídas.").foregroundStyle(.secondary)
                    Button("Entrar") {}.buttonStyle(.borderedProminent).disabled(true).frame(minHeight:44)
                    Button("Explorar prévia local") { preview = true }.buttonStyle(.bordered).frame(minHeight:44)
                }.padding(18) }
            }
        }
    }
    @ViewBuilder private func content(_ i: Int) -> some View {
        switch i {
        case 0:
            Text("Seu universo").foregroundStyle(.secondary)
            Text("Bem-vindo à ZOVA ✦").font(.title.bold())
            tile("Conexões ao vivo","Escolha como conversar","bolt",primary)
            HStack { tile("Chat ao vivo","3 minutos","bubble.left",primary); tile("Vídeo","Face a face","video",.pink) }
            Text("Entre em uma experiência").font(.title2.bold())
            HStack { tile("Salas de voz","Em grupo","mic",.cyan); tile("Festas","Atividades sociais","music.note",.orange) }
            Text("Seus espaços").font(.title2.bold()); Text("Nenhum espaço conectado.").foregroundStyle(.secondary)
        case 1: tile("Filtros","Preferências independentes","slider.horizontal.3",primary); Text("A busca de pessoas requer acesso verificado.")
        case 2:
            ForEach(["Comunidades","Salas geográficas","Jogos sociais","Roleplay","Eventos","Estúdio criativo"],id: \.self) { name in tile(name,"Aguardando integração","sparkles",primary) }
        case 3: Text("Nenhuma conversa disponível nesta prévia."); tile("Solicitações","Acesso verificado necessário","envelope",primary)
        default: Text("Nenhuma conta conectada."); tile("Configurações","Conta e segurança","gearshape",primary)
        }
    }
    private func tile(_ title: String,_ subtitle: String,_ icon: String,_ tint: Color) -> some View {
        NavigationLink { VStack(spacing:16) { Text("Recurso não conectado").font(.title.bold()); Text("Esta operação exige integração e autorização verificadas. Nenhum dado foi enviado.") }.padding().navigationTitle(title) } label: {
            VStack(alignment:.leading,spacing:8) { Image(systemName:icon).foregroundStyle(tint); Text(title).font(.headline); Text(subtitle).font(.subheadline).foregroundStyle(.secondary) }.frame(maxWidth:.infinity,minHeight:96,alignment:.leading).padding(14).background(tint.opacity(0.16),in:RoundedRectangle(cornerRadius:18))
        }.buttonStyle(.plain)
    }
}

struct ZovaSymbol: View {
    var body: some View {
        GeometryReader { g in
            let w = g.size.width / 100
            let h = g.size.height / 100
            let gradient = LinearGradient(colors:[.pink,Color(red:0.647,green:0.541,blue:1),.cyan],startPoint:.topLeading,endPoint:.bottomTrailing)
            ZStack {
                Ellipse().stroke(gradient,lineWidth:4*w).frame(width:88*w,height:44*h).rotationEffect(.degrees(-38))
                Path { p in p.move(to:CGPoint(x:20*w,y:28*h)); p.addLine(to:CGPoint(x:77*w,y:28*h)); p.addLine(to:CGPoint(x:33*w,y:72*h)); p.addLine(to:CGPoint(x:80*w,y:72*h)) }.stroke(gradient,style:StrokeStyle(lineWidth:13*w,lineCap:.round,lineJoin:.round))
                Path { p in p.move(to:CGPoint(x:76*w,y:10*h)); for v in [(79,18),(87,21),(79,24),(76,32),(73,24),(65,21),(73,18)] { p.addLine(to:CGPoint(x:CGFloat(v.0)*w,y:CGFloat(v.1)*h)) };p.closeSubpath() }.fill(.white)
            }
        }.accessibilityLabel("Símbolo ZOVA")
    }
}
