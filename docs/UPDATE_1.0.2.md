# Prisma Player 1.0.2

A rotação e o botão de tela cheia redimensionam a mesma VLCVideoLayout, sem detach/attach do vídeo nem reconstrução da tela nessas transições. Reanexar uma vista já conectada é uma operação idempotente. A superfície é atualizada depois do layout, e o celular utiliza TextureView; Android TV mantém SurfaceView. Os controles são sobrepostos e têm ocultação automática, inclusive em orientação horizontal. A saída do PiP restaura o layout existente, sem recriar o vídeo.

Esta alteração foi preparada para corrigir a perda de imagem relatada pelo usuário. A validação em aparelho físico continua necessária; não há afirmação de teste visual aprovado nesta versão.
