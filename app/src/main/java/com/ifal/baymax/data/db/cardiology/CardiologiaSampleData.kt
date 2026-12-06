package com.ifal.baymax.data.db.cardiology

import com.ifal.baymax.domain.cardiology.CardiologiaRecord

val sampleDataCardiologia = listOf(
    CardiologiaRecord(
        nivel = "Alto",
        sintoma = "Palpitação",
        recomendacao = "URGENTE: Palpitação intensa com dor alta. Risco de arritmia. Vá ao pronto-socorro imediatamente."
    ),
    CardiologiaRecord(
        nivel = "Alto",
        sintoma = "Falta de ar",
        recomendacao = "URGENTE: Falta de ar e dor alta no peito. Risco de infarto. Ligue 192 (SAMU) agora."
    ),
    CardiologiaRecord(
        nivel = "Alto",
        sintoma = "Pressão alta",
        recomendacao = "URGENTE: Crise hipertensiva com dor alta. Risco de AVC. Procure atendimento imediato."
    ),
    CardiologiaRecord(
        nivel = "Alto",
        sintoma = "Tontura",
        recomendacao = "URGENTE: Tontura e dor alta. Risco de desmaio. Vá à UPA mais próxima."
    ),
    CardiologiaRecord(
        nivel = "Alto",
        sintoma = "Nenhum",
        recomendacao = "URGENTE: Nível de dor elevado. Procure um pronto-socorro para avaliação cardiológica."
    ),
    CardiologiaRecord(
        nivel = "Moderado",
        sintoma = "Palpitação",
        recomendacao = "Atenção: Palpitações frequentes. Agende consulta com cardiologista hoje e evite esforços."
    ),
    CardiologiaRecord(
        nivel = "Moderado",
        sintoma = "Falta de ar",
        recomendacao = "Atenção: Falta de ar aos esforços. Procure uma UPA para avaliação cardiológica hoje."
    ),
    CardiologiaRecord(
        nivel = "Moderado",
        sintoma = "Pressão alta",
        recomendacao = "Atenção: Pressão alta associada a dor. Meça a pressão e procure uma UPA se continuar alta."
    ),
    CardiologiaRecord(
        nivel = "Moderado",
        sintoma = "Tontura",
        recomendacao = "Atenção: Tontura e dor moderada. Pode ser pressão baixa. Sente-se e procure um médico."
    ),
    CardiologiaRecord(
        nivel = "Moderado",
        sintoma = "Nenhum",
        recomendacao = "Atenção: Dor moderada. Monitore os sintomas e procure um médico se piorar."
    ),
    CardiologiaRecord(
        nivel = "Leve",
        sintoma = "Palpitação",
        recomendacao = "Recomendação: Palpitações leves. Reduza cafeína e estresse. Agende consulta de rotina."
    ),
    CardiologiaRecord(
        nivel = "Leve",
        sintoma = "Falta de ar",
        recomendacao = "Recomendação: Falta de ar leve. Pode ser ansiedade ou falta de condicionamento. Monitore."
    ),
    CardiologiaRecord(
        nivel = "Leve",
        sintoma = "Pressão alta",
        recomendacao = "Recomendação: Pressão levemente alta. Faça repouso e meça novamente em 1 hora."
    ),
    CardiologiaRecord(
        nivel = "Leve",
        sintoma = "Tontura",
        recomendacao = "Recomendação: Tontura leve. Hidrate-se e evite levantar rápido. Se persistir, consulte."
    ),
    CardiologiaRecord(
        nivel = "Leve",
        sintoma = "Nenhum",
        recomendacao = "Recomendação: Descanse, evite esforços e agende uma consulta de rotina com cardiologista."
    ),
)