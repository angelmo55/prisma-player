# Prisma Player 1.0.2

Reprodutor nativo para Android 8+ e Android TV / Google TV. Português do Brasil por padrão, com seleção de espanhol e inglês em Configurações → Idioma.

## Instalar

Instale o APK no celular ou Android TV / Google TV. Autorize a instalação de aplicativos pela origem usada para abrir o arquivo. Na primeira abertura, toque em **Encontrar meus vídeos e músicas** e conceda acesso. Também é possível usar **Abrir arquivo** e **Adicionar pasta**. O aplicativo funciona sem login e não contém catálogo de filmes, assinaturas ou arquivos de demonstração.

## Recursos implementados

- Biblioteca pelo MediaStore, miniaturas reais, busca, ordenação, pastas e favoritos.
- Música organizada por músicas, artistas e álbuns; leitura de capas incorporadas.
- Pastas escolhidas pelo seletor de documentos do Android, com permissão persistente.
- Listas locais, fila, próximo/anterior, repetição e reprodução aleatória.
- LibVLC 3.6.0 com decodificação por hardware e formatos suportados pela biblioteca/dispositivo: MP4, MKV, AVI, MOV, WebM, TS; MP3, AAC/M4A, FLAC, WAV, Ogg/Opus e outros. HLS e DASH por link.
- Seleção de faixas de áudio e legendas disponíveis; abertura de legenda externa.
- Velocidade, avanço/retrocesso de 10 segundos, proporção, brilho e volume.
- Serviço de reprodução em primeiro plano, sessão de mídia, notificação e controles na tela bloqueada.
- Continuação de áudio com a tela apagada; pausa ao desconectar fones; foco de áudio.
- Janela flutuante nativa PiP em dispositivos compatíveis; escolha do comportamento ao sair.
- Histórico e posição persistente; continuar assistindo.
- Ecualizador de presets LibVLC e temporizador de 15 a 90 minutos.
- Abertura externa via ACTION_VIEW e ACTION_SEND, com MIME types de áudio/vídeo e links HTTP/HTTPS/RTSP/RTMP. Suporte a headers User-Agent/Referer/Cookie recebidos por intents compatíveis.
- Navegação por controle remoto, foco visível e interface adaptada à orientação/tamanho da tela.
- Google Cast, com receptor padrão, para URLs acessíveis ao receptor e arquivos locais via servidor HTTP temporário na rede Wi-Fi, token aleatório e suporte a intervalos de bytes.

## Visual

A referência aprovada está em `reference/approved-home.png`. O cabeçalho usa o logotipo **Cinta P** aprovado. A biblioteca exibe os arquivos reais e suas capas: o cenário e os títulos da referência são ilustrativos. A tela bloqueada, a notificação, o seletor de arquivos e a moldura PiP são desenhados pelo próprio Android e variam conforme o fabricante. O projeto não usa uma captura da referência como tela, nem WebView.

## Limites práticos

- O APK não pode ser instalado diretamente em LG webOS, Samsung Tizen, Roku ou iPhone.
- PiP exige suporte do aparelho e permissão habilitada no Android. Alguns televisores não oferecem PiP para aplicativos de vídeo.
- Cast exige Google Play Services e receptor Google Cast compatível na mesma rede; não é um transmissor universal para qualquer TV. Codecs locais suportados pelo LibVLC podem não ser suportados pelo receptor Cast. Não há transcodificação, DLNA ou AirPlay.
- Conteúdo DRM, enlaces expirados, autenticação específica de outro aplicativo e fontes indisponíveis não são contornados. Somente aplicativos que permitem reprodutor externo podem enviar conteúdo.
- 4K, H.265, AV1 e áudio multicanal dependem de codec, decodificação e desempenho do aparelho. Não existe garantia universal para todos os arquivos.
- Forçar parada ou restrições agressivas de bateria do sistema podem encerrar a reprodução.
- A detecção automática respeita as permissões de mídia do Android. Arquivos fora das áreas permitidas exigem escolha manual de pasta/arquivo.

## Compilar

Requer JDK 17 ou 21, SDK Android 35 e acesso à internet para baixar dependências. Abra a pasta no Android Studio e escolha seu SDK, ou configure `ANDROID_HOME`. O wrapper usa Gradle 8.9.

Windows: `gradlew.bat assembleRelease`

Linux/macOS: `./gradlew assembleRelease`

Saída: `app/build/outputs/apk/release/app-release.apk`.

A assinatura de release desta primeira versão está em `signing/prisma-release.jks`, com as propriedades necessárias no mesmo diretório. Guarde uma cópia privada: as próximas atualizações devem usar essa mesma chave. Não publique a pasta de assinatura em repositórios públicos.

## Código

`MainActivity.java`: interface, biblioteca, permissões, reprodução externa, PiP e Cast.

`PlaybackService.java`: player, sessão de mídia, foco de áudio, notificação e posição.

`LibraryStore.java`: arquivos, favoritos, histórico e listas.

`LocalCastServer.java`: compartilhamento temporário de um arquivo para o receptor.

`Words.java`: português, espanhol e inglês.

## Licenças

Veja `docs/THIRD_PARTY_NOTICES.md`. Prisma Player usa LibVLC, mas não é VLC oficial nem é afiliado à VideoLAN.


## Atualização 1.0.1

A capa incorporada da música ocupa toda a área de reprodução, sem o logo do aplicativo ao fundo. A imagem mantém sua proporção e usa recorte central para preencher o painel. O cabeçalho e o restante do aplicativo permanecem como na versão 1.0.0. Instale o APK como atualização; a chave de assinatura e o identificador do aplicativo foram preservados.


## Atualização 1.0.2

Corrige o ciclo de vida da imagem ao girar e alternar tela cheia: a superfície de reprodução é mantida e apenas o layout dos controles muda. Os controles são sobrepostos à imagem e ocultados após 5 segundos, reaparecendo com um toque ou pelo controle remoto. A capa ampliada da música, os idiomas e a assinatura foram preservados.
