# Correção da capa de áudio

A área da capa usava um ImageView fixo de 160 × 160 dp, FIT_CENTER e um fundo com o logo do aplicativo. A versão 1.0.1 usa MATCH_PARENT nos dois eixos e CENTER_CROP, sem drawable ou fundo do logo. A leitura da capa incorporada, o motor, os controles, os idiomas e a assinatura foram preservados. O logo permanece apenas na identidade da interface, fora da capa.
