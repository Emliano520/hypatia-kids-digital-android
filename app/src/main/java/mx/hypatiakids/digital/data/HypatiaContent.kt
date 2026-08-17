package mx.hypatiakids.digital.data

data class ScienceSection(
    val id: String,
    val title: String,
    val eyebrow: String,
    val icon: String,
    val summary: String,
    val detail: String,
    val accent: Long,
    val hasGame: Boolean = false,
)

data class DinoRound(
    val name: String,
    val icon: String,
    val clue: String,
    val correctPiece: String,
    val pieces: List<String>,
    val fact: String,
)

object HypatiaContent {
    const val websiteUrl = "http://127.0.0.1:5173/secciones/dinosaurios"

    val sections = listOf(
        ScienceSection(
            "dinosaurios", "Dinosaurios", "Aventura prehistórica", "🦖",
            "Conoce criaturas increíbles que vivieron hace millones de años.",
            "Los dinosaurios vivieron durante la Era Mesozoica, dividida en Triásico, Jurásico y Cretácico. Sus fósiles nos ayudan a descubrir qué comían, cómo caminaban y dónde vivieron.",
            0xFF2F8F46, hasGame = true,
        ),
        ScienceSection(
            "extincion", "Extinción y asteroide", "El gran misterio", "☄️",
            "Descubre el evento que cambió la historia de la vida.",
            "Hace aproximadamente 66 millones de años un gran impacto transformó el planeta. El cráter de Chicxulub, en Yucatán, y las capas de iridio son pistas esenciales de esta historia.",
            0xFFF28B24,
        ),
        ScienceSection(
            "paleontologia", "Paleontología y fósiles", "Pistas bajo tierra", "🦴",
            "Investiga cómo los fósiles cuentan historias antiguas.",
            "La paleontología estudia la vida del pasado. Huesos, dientes, conchas y huellas funcionan como piezas de un gran rompecabezas científico.",
            0xFF8E5E9F,
        ),
        ScienceSection(
            "pangea", "Pangea y eras geológicas", "Viaje por el tiempo", "🌎",
            "Observa cómo los continentes cambian lentamente.",
            "Las tierras del planeta estuvieron unidas en Pangea. El movimiento de los continentes ocurre durante millones de años y explica fósiles parecidos encontrados en lugares muy lejanos.",
            0xFF3E78B2,
        ),
        ScienceSection(
            "ciencia-viva", "Ciencia viva", "La vida por dentro", "🔬",
            "Explora células, ajolotes y microorganismos.",
            "La ciencia también vive en nuestro cuerpo y alrededor de nosotros. Las células, el ADN, los ajolotes y la microbiota muestran cuántas preguntas interesantes guarda la vida.",
            0xFFFFD33D,
        ),
    )

    val rounds = listOf(
        DinoRound(
            "Tyrannosaurus Rex", "🦖", "Busca la pieza con dientes grandes y puntiagudos.",
            "Cabeza con dientes", listOf("Cabeza con dientes", "Tres cuernos", "Cuello largo"),
            "¿Sabías que? El Tyrannosaurus Rex fue uno de los dinosaurios carnívoros más famosos. Sus dientes grandes y puntiagudos le ayudaban a alimentarse de otros animales.",
        ),
        DinoRound(
            "Triceratops", "🦕", "Busca la pieza que hace fácil reconocerlo.",
            "Tres cuernos", listOf("Cola con placas", "Tres cuernos", "Alas con plumas"),
            "El Triceratops tenía tres cuernos y una gran placa detrás de la cabeza. Aunque parecía imponente, era herbívoro y comía plantas.",
        ),
        DinoRound(
            "Diplodocus", "🦕", "Busca la pieza que le ayudaba a alcanzar hojas altas.",
            "Cuello largo", listOf("Cuello largo", "Garras enormes", "Pico corto"),
            "El Diplodocus era un herbívoro de cuello muy largo. Gracias a su tamaño alcanzaba hojas y plantas que otros animales no alcanzaban.",
        ),
    )
}
