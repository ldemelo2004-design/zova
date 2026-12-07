import SwiftUI
import ZovaCore

@main struct ZovaApp: App {
    var body: some Scene { WindowGroup { ZovaView().preferredColorScheme(.dark) } }
}
private let bg = Color(red: 11/255, green: 7/255, blue: 22/255)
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
                        ZovaSymbol().frame(width:120,height:120).frame(maxWidth:.infinity)
                        Text("Seu universo começa aqui.").font(.largeTitle.bold())
                        Text("Meet. Create. Belong.").foregroundStyle(primary)
                    }.frame(maxWidth: .infinity, alignment: .leading).padding(24).background(LinearGradient(colors:[.purple.opacity(0.8), surface],startPoint:.topLeading,endPoint:.bottomTrailing),in:RoundedRectangle(cornerRadius:24))
                    Text("Exclusivo para adultos • 18+").foregroundStyle(primary)
                    Text("Acesso indisponível: integração de conta e verificação de idade ainda não concluídas.").foregroundStyle(.secondary)
                    Text("18+ · Entrada pública bloqueada até integração real.").font(.caption).foregroundStyle(primary)
                    Button("Explorar prévia local") { preview = true }.buttonStyle(.bordered).frame(minHeight:44)
                }.padding(18) }
            }
        }
    }
    @ViewBuilder private func content(_ i: Int) -> some View {
        switch i {
        case 0:
            Text("Seu universo").foregroundStyle(.secondary)
            OrbitBanner(title:"Bem-vindo à ZOVA",subtitle:"Seu universo, suas conexões",symbol:"sparkles",accent:primary)
            OrbitBanner(title:"Encontre sua conexão",subtitle:"Texto ou vídeo · 3 minutos",symbol:"heart",accent:.pink)
            HStack { NavigationLink { LocalMatchView(initialVideo:false) } label: { Label("Chat ao vivo",systemImage:"bubble.left").frame(maxWidth:.infinity,minHeight:80) }; NavigationLink { LocalMatchView(initialVideo:true) } label: { Label("Vídeo",systemImage:"video").frame(maxWidth:.infinity,minHeight:80) } }.buttonStyle(.bordered)
            Text("Entre em uma experiência").font(.title2.bold())
            HStack { tile("Salas de voz","Em grupo","mic",.cyan); tile("Festas","Atividades sociais","music.note",.orange) }
            Text("Seus espaços").font(.title2.bold()); Text("Nenhum espaço conectado.").foregroundStyle(.secondary)
        case 1:
            NavigationLink { LocalFiltersView(live:false) } label: { Label("Filtros de descoberta",systemImage:"slider.horizontal.3").frame(maxWidth:.infinity,minHeight:44) }.buttonStyle(.bordered)
            Text("Busca indisponível: serviço de conta verificada ainda não integrado.").foregroundStyle(.secondary)
        case 2:
            OrbitBanner(title:"Seu próximo encontro",subtitle:"Paixões em comum",symbol:"square.3.layers.3d",accent:primary)
            HStack { tile("Comunidades","Paixões em comum","person.3",primary); tile("Salas geográficas","Conversas","globe",.cyan) }
            HStack { tile("Salas de voz","Converse em grupo","mic",.pink); tile("Festas","Atividades","party.popper",.orange) }
            HStack { tile("Assistir juntos","Cinema","play.circle",.pink); tile("Música juntos","Fila compartilhada","headphones",.cyan) }
            tile("Jogos sociais","Catálogo de jogos","gamecontroller",.green)
            tile("Roleplay","Crie mundos","book",primary)
            tile("Eventos","Encontros","calendar",.orange)
            tile("Publicações","Criações e discussões","text.bubble",.pink)
        case 3: Text("Conversas indisponíveis: conta não conectada."); tile("Solicitações","Acesso verificado necessário","envelope",primary)
        default:
            OrbitBanner(title:"Seu universo",subtitle:"Personalize seu perfil",symbol:"person.crop.circle",accent:.pink)
            Text("Nenhuma conta conectada.")
            tile("Personalização","Molduras e banners","paintpalette",.pink)
            tile("Meu cartão de apresentação","Apresente-se","person.text.rectangle",.cyan)
            tile("Minha coleção","Itens autorizados","shippingbox",primary)
            tile("Estúdio criativo","Arte e decoração","paintbrush",.pink)
            tile("Marketplace","Colecionáveis","storefront",.orange)
            tile("Configurações","Conta e segurança","gearshape",primary)
        }
    }
    private func tile(_ title: String,_ subtitle: String,_ icon: String,_ tint: Color) -> some View {
        NavigationLink { VStack(spacing:16) { OrbitBanner(title:title,subtitle:subtitle,symbol:icon,accent:tint); Text("Serviço indisponível. Esta operação ainda não tem integração e autorização verificadas.").foregroundStyle(.secondary) }.padding().navigationTitle(title) } label: {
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

struct OrbitBanner: View {
    let title: String
    let subtitle: String
    let symbol: String
    let accent: Color
    var body: some View {
        ZStack(alignment:.bottomLeading) {
            RoundedRectangle(cornerRadius:18).fill(LinearGradient(colors:[Color(red:0.20,green:0.07,blue:0.37),bg],startPoint:.topLeading,endPoint:.bottomTrailing))
            Canvas { context,size in
                for i in 0..<24 {
                    let x=CGFloat((i*71+13)%251)/251*size.width
                    let y=CGFloat((i*97+17)%193)/193*size.height
                    let radius:CGFloat=i%5==0 ? 2 : 0.8
                    context.fill(Path(ellipseIn:CGRect(x:x,y:y,width:radius*2,height:radius*2)),with:.color(i%4==0 ? .cyan : .white.opacity(0.5)))
                }
            }
            ZStack {
                Ellipse().stroke(accent.opacity(0.6),lineWidth:2).frame(width:140,height:50).rotationEffect(.degrees(-28))
                Ellipse().stroke(Color.cyan.opacity(0.4),lineWidth:1).frame(width:166,height:68).rotationEffect(.degrees(-28))
                Image(systemName:symbol).font(.system(size:44,weight:.medium)).foregroundStyle(accent)
            }.frame(maxWidth:.infinity,maxHeight:.infinity,alignment:.topTrailing).padding(22).accessibilityHidden(true)
            VStack(alignment:.leading,spacing:6) {
                Text(title).font(.title2.bold())
                Text(subtitle).font(.subheadline).foregroundStyle(.secondary)
            }.padding(18).frame(maxWidth:.infinity,alignment:.leading).background(LinearGradient(colors:[.clear,bg.opacity(0.9)],startPoint:.top,endPoint:.bottom))
        }.frame(minHeight:155).clipShape(RoundedRectangle(cornerRadius:18)).overlay(RoundedRectangle(cornerRadius:18).stroke(accent.opacity(0.4),lineWidth:1))
    }
}

struct LocalMatchView: View {
    @State private var video: Bool
    init(initialVideo:Bool) { _video=State(initialValue:initialVideo) }
    var body: some View {
        ScrollView { VStack(alignment:.leading,spacing:16) {
            Picker("Modo de encontro",selection:$video) { Text("Texto").tag(false); Text("Vídeo").tag(true) }.pickerStyle(.segmented)
            OrbitBanner(title:"Encontro ao vivo",subtitle:video ? "Vídeo" : "Texto · 3 minutos",symbol:"heart",accent:.pink)
            NavigationLink("Preferências do ao vivo") { LocalFiltersView(live:true) }.frame(minHeight:44)
            Text("Encontro indisponível: serviço e autorização adulta ainda não integrados.").foregroundStyle(.secondary)
        }.padding(18) }.navigationTitle("Encontro ao vivo")
    }
}
struct LocalFiltersView: View {
    let live:Bool
    @Environment(\.dismiss) private var dismiss
    @AppStorage("zova.filters.discovery.min") private var discoveryMin=18
    @AppStorage("zova.filters.discovery.max") private var discoveryMax=90
    @AppStorage("zova.filters.discovery.online") private var discoveryOnline=false
    @AppStorage("zova.filters.live.min") private var liveMin=18
    @AppStorage("zova.filters.live.max") private var liveMax=90
    @AppStorage("zova.filters.live.online") private var liveOnline=false
    @State private var minAge=18
    @State private var maxAge=90
    @State private var online=false
    @State private var loaded=false
    var body: some View {
        Form {
            Section("Faixa etária") {
                Stepper("Idade mínima: \(minAge)",value:$minAge,in:18...maxAge)
                Stepper("Idade máxima: \(maxAge)",value:$maxAge,in:minAge...90)
                Toggle("Online agora",isOn:$online)
            }
            Section {
                Button("Aplicar filtros locais") {
                    if live { liveMin=minAge;liveMax=maxAge;liveOnline=online }
                    else { discoveryMin=minAge;discoveryMax=maxAge;discoveryOnline=online }
                    dismiss()
                }
                Button("Restaurar padrão") { minAge=18;maxAge=90;online=false }
            } footer: { Text("Aplicar salva apenas neste dispositivo. Voltar descarta o rascunho.") }
        }.navigationTitle(live ? "Filtros ao vivo" : "Filtros de descoberta")
        .onAppear {
            if !loaded {
                let minValue=live ? liveMin : discoveryMin
                let maxValue=live ? liveMax : discoveryMax
                minAge=min(90,max(18,minValue))
                maxAge=min(90,max(minAge,maxValue))
                online=live ? liveOnline : discoveryOnline
                loaded=true
            }
        }
    }
}
