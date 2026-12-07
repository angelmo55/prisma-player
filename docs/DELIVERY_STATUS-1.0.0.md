# Estado de verificação da entrega

O APK é uma compilação de release assinada, Android 8 ou superior, com suporte declarado a Android TV/Google TV. A assinatura foi verificada com apksigner (esquema v2). O relatório lint não contém erros ou falhas fatais (18 avisos).

SHA-256 do APK entregue: `45407ed4d1dd5b28138b8f79492585d95d6d0ee7088da307563f9d5787e5e848`

Os registros de uma compilação anterior confirmam instalação, reprodução MP4, MP3 com a tela apagada, PiP, controles da sessão de mídia e reprodução HTTP local. O hash dessa compilação anterior é diferente do APK entregue; os resultados não comprovam automaticamente todos esses comportamentos no APK atual.

Na última verificação do APK atual, a descoberta do vídeo e as interfaces em português, espanhol e inglês passaram. A execução foi interrompida com AssertionError durante a verificação da interface/título do player. A causa não foi confirmada nesta entrega. Portanto, a validação completa do APK atual continua pendente.

Não houve teste em TV física, receptor Cast ou celular físico nesta entrega. Cast e compatibilidade de formatos dependem do receptor, rede e dispositivo. Não há garantia de funcionamento universal nem de equivalência visual pixel a pixel com a referência.

Os registros originais em docs/validation são históricos; consulte este estado antes de interpretar seus resultados.
