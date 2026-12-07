# ZOVA — Native Social Universe

Implementação inicial nativa do blueprint ZOVA_NATIVE. Android Kotlin + Jetpack Compose; iOS SwiftUI + núcleo Kotlin Multiplatform. Identidade violeta cósmica, cinco destinos, 18+.

## Build
JDK 17, Android SDK 35, Gradle 8.10.2: `gradle :androidApp:assembleDebug :shared:jvmTest`. iOS: macOS, Xcode, XcodeGen e Gradle: `cd iosApp && xcodegen generate && open Zova.xcodeproj`. O target iOS executa a integração direta do framework KMP. Dependências fixadas, compatibilidade ainda não comprovada por CI.

## Segurança
Este commit é uma fundação e um preview nativo explicitamente identificado, sem contas fictícias, contagens ou chamadas simuladas. A entrada de produção está bloqueada enquanto autenticação, verificação de idade, autorização e moderação não estiverem integradas. Não há migração nem credenciais no código. DIZ permanece intacto. Veja docs/STATUS.md.
