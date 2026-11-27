package com.example.data.curriculum

import com.example.domain.model.CefrLevelInfo
import com.example.domain.model.Competency
import com.example.domain.model.CultureRegisterPoint
import com.example.domain.model.DiscoveryCard
import com.example.domain.model.LevelStatus
import com.example.domain.model.PedagogicalExercise
import com.example.domain.model.PedagogicalPhase
import com.example.domain.model.PronounEntry
import com.example.domain.model.VocabularyItem

object Modulo0Content {

    const val UNIT_TITLE = "Unidad 0.1 · Los pronombres personales en alemán"
    const val UNIT_SUBTITLE = "Tu primer mapa para señalar quién habla, a quién hablas y con qué respeto."

    val learningObjectives = listOf(
        "Reconocer y pronunciar los 9 pronombres personales del alemán sin confundir los tres «sie».",
        "Entender cómo funcionan el registro cercano (du / ihr) y el registro formal (Sie) en Alemania.",
        "Aplicar los pronombres correctos en presentaciones y saludos reales sin traducir palabra por palabra."
    )

    val prerequisiteConceptTitle = "¿Qué es un pronombre personal? (Sin asumir nada)"
    val prerequisiteConceptBody =
        "Imagina que estás señalando con el dedo para no repetir nombres largos todo el día. " +
            "En vez de decir «Carlos toma café», dices «Él toma café». Esa palabra corta que sustituye a la persona es un pronombre personal. " +
            "En español a veces la escondemos («Hablo alemán»), pero en alemán es OBLIGATORIA: casi siempre debes decir quién hace la acción."

    val fiveYearOldMetaphor =
        "Piénsalo como las etiquetas de un escenario de teatro: cada actor lleva un cartelito en el pecho " +
            "(Yo, Tú, Él, Ella, Ello, Nosotros, Vosotros, Ellos, Usted). En español podemos apagar la luz del cartel y aún sabemos quién habla por el verbo; " +
            "en alemán el foco siempre ilumina el cartel del pronombre."

    val pronouns: List<PronounEntry> = listOf(
        PronounEntry(
            id = "ich",
            german = "ich",
            spanish = "yo",
            phoneticEs = "ij (aire suave)",
            ipa = "[ɪç]",
            numberLabel = "Singular",
            personLabel = "1.ª persona",
            registerBadge = "Universal",
            simpleExplanation = "Cuando hablas de ti mismo. La «ch» suena como un suspiro suave detrás de los dientes, nunca como «ch» de coche ni como «k» fuerte.",
            exampleDe = "Ich lerne Deutsch.",
            exampleEs = "Yo aprendo alemán.",
            culturalTip = "En alemán «ich» se escribe en minúscula en medio de la frase (a diferencia del inglés «I»)."
        ),
        PronounEntry(
            id = "du",
            german = "du",
            spanish = "tú",
            phoneticEs = "du",
            ipa = "[duː]",
            numberLabel = "Singular",
            personLabel = "2.ª persona",
            registerBadge = "Informal",
            simpleExplanation = "Para hablar con UNA persona cercana: familia, amigos, niños o compañeros que te invitaron a tutear.",
            exampleDe = "Du sprichst sehr klar.",
            exampleEs = "Tú hablas muy claro.",
            culturalTip = "Usar «du» con desconocidos adultos, policías o profesores sin permiso puede sentirse invasivo."
        ),
        PronounEntry(
            id = "er",
            german = "er",
            spanish = "él",
            phoneticEs = "ea (r muy suave)",
            ipa = "[eːɐ̯]",
            numberLabel = "Singular",
            personLabel = "3.ª persona masc.",
            registerBadge = "Masculino",
            simpleExplanation = "Señala a un hombre, o también a una cosa masculina en alemán (porque en alemán la mesa «der Tisch» es «él»).",
            exampleDe = "Er wohnt in Berlin.",
            exampleEs = "Él vive en Berlín.",
            culturalTip = "En alemán estándar actual, la «r» al final de «er» suena casi como una «a» relajada: «ea»."
        ),
        PronounEntry(
            id = "sie_sg",
            german = "sie",
            spanish = "ella",
            phoneticEs = "si (s sonora)",
            ipa = "[ziː]",
            numberLabel = "Singular",
            personLabel = "3.ª persona fem.",
            registerBadge = "Femenino",
            simpleExplanation = "Señala a una mujer o a un objeto femenino. La «s» inicial vibra suavemente como el zumbido de una abeja.",
            exampleDe = "Sie kommt aus Spanien.",
            exampleEs = "Ella viene de España.",
            culturalTip = "¡Ojo! Este es el primer «sie». Va en minúscula y el verbo termina en -t (sie kommt)."
        ),
        PronounEntry(
            id = "es",
            german = "es",
            spanish = "ello (neutro)",
            phoneticEs = "es",
            ipa = "[ɛs]",
            numberLabel = "Singular",
            personLabel = "3.ª persona neutro",
            registerBadge = "Neutro",
            simpleExplanation = "El español casi perdió el neutro, pero el alemán lo usa muchísimo: sirve para objetos neutros (das Buch = el libro), el clima («Es regnet» = Llueve) y bebés/niños (das Kind).",
            exampleDe = "Es ist heute warm.",
            exampleEs = "Hoy hace calor (lit. ello es hoy cálido).",
            culturalTip = "No es despectivo usar «es» para «das Kind» (el niño) o «das Mädchen» (la chica): responde al género gramatical neutro, no biológico."
        ),
        PronounEntry(
            id = "wir",
            german = "wir",
            spanish = "nosotros / nosotras",
            phoneticEs = "via (v con labio)",
            ipa = "[viːɐ̯]",
            numberLabel = "Plural",
            personLabel = "1.ª persona",
            registerBadge = "Universal",
            simpleExplanation = "Tú más otra u otras personas. La «w» alemana siempre suena como una «v» suave tocando el labio inferior con los dientes de arriba.",
            exampleDe = "Wir beginnen jetzt.",
            exampleEs = "Nosotros empezamos ahora.",
            culturalTip = "No distingue masculino/femenino: tanto un grupo de mujeres como mixto dice siempre «wir»."
        ),
        PronounEntry(
            id = "ihr",
            german = "ihr",
            spanish = "vosotros / vosotras / ustedes (cercano)",
            phoneticEs = "ia (i larga)",
            ipa = "[iːɐ̯]",
            numberLabel = "Plural",
            personLabel = "2.ª persona plural",
            registerBadge = "Informal plural",
            simpleExplanation = "Es el plural de «du». Si hablas con DOS o más amigos, familiares o niños, usas «ihr». La «h» no suena: solo alarga la vocal «i».",
            exampleDe = "Ihr seid sehr pünktlich.",
            exampleEs = "Vosotros sois / Ustedes son muy puntuales.",
            culturalTip = "En América Latina solemos usar «ustedes» para amigos y desconocidos; en alemán debes separar: amigos en grupo = «ihr», desconocidos en grupo = «Sie»."
        ),
        PronounEntry(
            id = "sie_pl",
            german = "sie",
            spanish = "ellos / ellas",
            phoneticEs = "si (s sonora)",
            ipa = "[ziː]",
            numberLabel = "Plural",
            personLabel = "3.ª persona plural",
            registerBadge = "Plural",
            simpleExplanation = "Habla sobre varias personas o cosas de las que estás hablando (no con ellas). Suena igual que «ella», pero el verbo cambia a forma plural (-en).",
            exampleDe = "Sie lernen zusammen.",
            exampleEs = "Ellos/ellas aprenden juntos.",
            culturalTip = "Segundo «sie» (minúscula): el contexto y la terminación del verbo (-en) revelan al instante que es plural."
        ),
        PronounEntry(
            id = "Sie_formal",
            german = "Sie",
            spanish = "usted / ustedes (formal)",
            phoneticEs = "si (s sonora)",
            ipa = "[ziː]",
            numberLabel = "Singular y Plural",
            personLabel = "2.ª persona cortesía",
            registerBadge = "Formal obligatorio",
            simpleExplanation = "El pronombre del respeto profesional y social. Sirve tanto para UNA persona («usted») como para VARIAS («ustedes»). SIEMPRE empieza con S mayúscula, esté donde esté en la frase.",
            exampleDe = "Sprechen Sie Spanisch?",
            exampleEs = "¿Habla usted / Hablan ustedes español?",
            culturalTip = "Escribir «sie» en minúscula en un correo laboral cuando quieres decir «usted» se percibe como descuido o falta de respeto."
        )
    )

    val discoveryCards: List<DiscoveryCard> = listOf(
        DiscoveryCard(
            id = "disc_three_sie",
            questionEs = "¿Cómo no confundir los tres «sie / Sie» si suenan idénticos?",
            simpleAnalogyEs = "Son tres hermanos gemelos que se visten distinto: uno lleva traje de gala (S mayúscula) y los otros dos se distinguen por los zapatos del verbo.",
            academicRuleEs = "1) «Sie» con mayúscula siempre = Usted / Ustedes (verbo en -en). 2) «sie» minúscula + verbo en -t = Ella. 3) «sie» minúscula + verbo en -en = Ellos/Ellas.",
            exampleDe = "Sie kommt (ella) · sie kommen (ellos) · Sie kommen (usted/ustedes)",
            exampleEs = "Ella viene · ellos vienen · usted/ustedes vienen"
        ),
        DiscoveryCard(
            id = "disc_no_omit",
            questionEs = "¿Por qué en alemán no puedo decir simplemente «Aprendo alemán» sin «ich»?",
            simpleAnalogyEs = "En español, cada terminación del verbo es tan única que lleva el nombre pegado. En alemán varios verbos comparten terminación, así que quitar el pronombre apaga la señal.",
            academicRuleEs = "El alemán es una lengua de sujeto obligatorio (non-pro-drop). Tanto «wir» como «sie» (plural) y «Sie» (formal) usan la forma «kommen», por lo que el pronombre es indispensable.",
            exampleDe = "Ich komme. (Correcto) · Komme. (Incorrecto en prosa formal)",
            exampleEs = "Yo vengo."
        ),
        DiscoveryCard(
            id = "disc_latin_america_trap",
            questionEs = "Trampa común para hispanohablantes: «ustedes» vs «ihr / Sie»",
            simpleAnalogyEs = "Si vienes de Latinoamérica, usas «ustedes» tanto con tus amigos como con un juez. En alemán la llave tiene dos dientes distintos.",
            academicRuleEs = "Para dos o más amigos/familiares usa «ihr» (plural de du). Para dos o más desconocidos, clientes o autoridades usa «Sie» (mayúscula).",
            exampleDe = "Kinder, kommt ihr? · Meine Damen und Herren, kommen Sie?",
            exampleEs = "Niños, ¿venís? · Señoras y señores, ¿vienen ustedes?"
        )
    )

    val culturePoints: List<CultureRegisterPoint> = listOf(
        CultureRegisterPoint(
            situationEs = "Hablas con un agente de policía, un médico o en una entrevista de trabajo",
            recommendedPronoun = "Sie",
            germanPhrase = "Entschuldigung, können Sie mir helfen?",
            spanishTranslation = "Disculpe, ¿puede usted ayudarme?",
            riskWarningEs = "Usar «du» aquí suena irrespetuoso o confrontacional (en Alemania incluso puede interpretarse como falta de educación grave hacia la autoridad)."
        ),
        CultureRegisterPoint(
            situationEs = "Hablas con compañeros universitarios o amigos de tu edad que ya te tutearon",
            recommendedPronoun = "du / ihr",
            germanPhrase = "Hallo! Wie geht es dir? / Kommt ihr mit?",
            spanishTranslation = "¡Hola! ¿Cómo estás? / ¿Venís vosotros?",
            riskWarningEs = "Mantener «Sie» después de que alguien cercano te ofrece el «du» («Wir können uns duzen») puede sonar frío, distante o sarcástico."
        ),
        CultureRegisterPoint(
            situationEs = "Escribes un correo electrónico formal en alemán",
            recommendedPronoun = "Sie (S mayúscula)",
            germanPhrase = "Ich danke Ihnen für Ihre Antwort.",
            spanishTranslation = "Le agradezco a usted su respuesta.",
            riskWarningEs = "Olvidar la mayúscula en «Sie» convierte el mensaje en confuso («ella/ellos») y da una impresión poco profesional."
        )
    )

    val essentialVocabulary: List<VocabularyItem> = listOf(
        VocabularyItem(
            id = "voc_hallo",
            german = "Hallo",
            spanish = "Hola (informal / cercano)",
            phoneticEs = "jalo",
            category = "Saludo",
            exampleDe = "Hallo, ich bin Sofia.",
            exampleEs = "Hola, yo soy Sofía."
        ),
        VocabularyItem(
            id = "voc_guten_tag",
            german = "Guten Tag",
            spanish = "Buenos días / Buenas tardes (formal y neutro)",
            phoneticEs = "guten tak",
            category = "Saludo",
            exampleDe = "Guten Tag, Herr Weber!",
            exampleEs = "¡Buenos días, señor Weber!"
        ),
        VocabularyItem(
            id = "voc_wie_du",
            german = "Wie heißt du?",
            spanish = "¿Cómo te llamas? (tú)",
            phoneticEs = "vi jaist du",
            category = "Presentación",
            exampleDe = "Hallo! Wie heißt du?",
            exampleEs = "¡Hola! ¿Cómo te llamas?"
        ),
        VocabularyItem(
            id = "voc_wie_sie",
            german = "Wie heißen Sie?",
            spanish = "¿Cómo se llama usted?",
            phoneticEs = "vi jaisen si",
            category = "Presentación",
            exampleDe = "Guten Tag, wie heißen Sie?",
            exampleEs = "Buenos días, ¿cómo se llama usted?"
        ),
        VocabularyItem(
            id = "voc_danke",
            german = "Danke sehr",
            spanish = "Muchas gracias",
            phoneticEs = "danke sea",
            category = "Cortesía",
            exampleDe = "Danke sehr, Sie sind sehr freundlich.",
            exampleEs = "Muchas gracias, es usted muy amable."
        ),
        VocabularyItem(
            id = "voc_entschuldigung",
            german = "Entschuldigung",
            spanish = "Disculpe / Perdón",
            phoneticEs = "entshúldigung",
            category = "Cortesía",
            exampleDe = "Entschuldigung, sprechen Sie Deutsch?",
            exampleEs = "Disculpe, ¿habla usted alemán?"
        )
    )

    val practiceExercises: List<PedagogicalExercise> = listOf(
        PedagogicalExercise(
            id = "ex_prac_1",
            phase = PedagogicalPhase.PRACTICAR,
            competency = Competency.VOCABULARIO,
            instructionEs = "Elige el pronombre alemán que corresponde a «nosotros».",
            contextEs = "Vas con tu grupo de estudio a la biblioteca.",
            promptDe = "_____ lernen Deutsch.",
            promptEs = "Nosotros aprendemos alemán.",
            audioCueDe = "Wir lernen Deutsch.",
            options = listOf("ihr", "wir", "sie", "ich"),
            correctIndex = 1,
            successExplanationEs = "¡Exacto! «wir» (pronunciado «via») significa «nosotros/nosotras». «ihr» es «vosotros».",
            errorExplanationEs = "Casi. «wir» significa «nosotros» (incluyéndote a ti), mientras que las otras opciones señalan a otras personas.",
            translatedExampleDe = "Wir lernen heute zusammen.",
            translatedExampleEs = "Nosotros aprendemos hoy juntos.",
            alternativeInstructionEs = "Práctica diferente: identifica qué pronombre usarías si tú y tu amigo habláis en equipo.",
            alternativePromptDe = "Tú + tu amigo Carlos = _____",
            alternativeOptions = listOf("er", "wir", "ihr"),
            alternativeCorrectIndex = 1,
            alternativeFeedbackEs = "Cuando tú formas parte del grupo («tú + otra persona»), siempre es «wir» (nosotros)."
        ),
        PedagogicalExercise(
            id = "ex_prac_2",
            phase = PedagogicalPhase.PRACTICAR,
            competency = Competency.GRAMATICA,
            instructionEs = "Observa la mayúscula y el contexto para elegir el significado correcto.",
            contextEs = "Entras en una oficina de inmigración en Múnich y el funcionario te pregunta:",
            promptDe = "«Woher kommen Sie?»",
            promptEs = "¿De dónde viene _____?",
            audioCueDe = "Woher kommen Sie?",
            options = listOf("ella", "usted", "ellos", "vosotros"),
            correctIndex = 1,
            successExplanationEs = "¡Muy bien! «Sie» con S mayúscula en una situación formal significa «usted» (o «ustedes»).",
            errorExplanationEs = "Fíjate en la S mayúscula en medio/final de la pregunta: en alemán, solo el pronombre formal «Sie» (usted/ustedes) lleva siempre mayúscula.",
            translatedExampleDe = "Sprechen Sie Englisch oder Spanisch?",
            translatedExampleEs = "¿Habla usted inglés o español?",
            alternativeInstructionEs = "Práctica diferente: en este correo formal, ¿cuál oración está escrita con respeto correcto?",
            alternativePromptDe = "Correo para la directora del instituto:",
            alternativeOptions = listOf(
                "Haben sie Zeit?",
                "Haben Sie Zeit?",
                "Hast du Zeit?"
            ),
            alternativeCorrectIndex = 1,
            alternativeFeedbackEs = "«Haben Sie Zeit?» usa «Sie» con mayúscula, la forma correcta para una directora."
        ),
        PedagogicalExercise(
            id = "ex_prac_3",
            phase = PedagogicalPhase.PRACTICAR,
            competency = Competency.ESCUCHAR,
            instructionEs = "Escucha la frase con el botón de audio y elige a quién se refiere.",
            contextEs = "Presta atención al sonido inicial «si» y al verbo corto terminado en -t.",
            promptDe = "«Sie wohnt in Hamburg.»",
            promptEs = "Escucha y selecciona la traducción exacta.",
            audioCueDe = "Sie wohnt in Hamburg.",
            options = listOf(
                "Usted vive en Hamburgo.",
                "Ella vive en Hamburgo.",
                "Ellos viven en Hamburgo.",
                "Vosotros vivís en Hamburgo."
            ),
            correctIndex = 1,
            successExplanationEs = "¡Excelente oído! Como está en contexto de 3.ª persona singular (wohnt termina en -t), «sie» significa «ella».",
            errorExplanationEs = "Al inicio de frase toda palabra lleva mayúscula, así que el truco está en el verbo: «wohnt» (termina en -t) pertenece únicamente a «er / sie (ella) / es». «Usted» y «ellos» usarían «wohnen» (-en).",
            translatedExampleDe = "Sie heißt Anna und sie wohnt hier.",
            translatedExampleEs = "Ella se llama Anna y ella vive aquí.",
            alternativeInstructionEs = "Práctica diferente: distingue «ella» de «ellos» mirando el verbo.",
            alternativePromptDe = "«Sie spielen Fußball.» (spielen = -en)",
            alternativeOptions = listOf("Ella juega al fútbol", "Ellos juegan al fútbol", "Él juega al fútbol"),
            alternativeCorrectIndex = 1,
            alternativeFeedbackEs = "Con el verbo «spielen» (-en) y sin contexto de hablarle directamente a alguien, es «Ellos juegan al fútbol»."
        ),
        PedagogicalExercise(
            id = "ex_demo_1",
            phase = PedagogicalPhase.DEMOSTRAR,
            competency = Competency.LEER,
            instructionEs = "Evaluación cultural: evita un malentendido en Alemania.",
            contextEs = "Acabas de entrar en una comisaría en Berlín para preguntar una dirección. ¿Qué frase es apropiada y educada?",
            promptDe = "Elige la opción socialmente correcta:",
            promptEs = "Disculpe, ¿puede ayudarme?",
            audioCueDe = "Entschuldigung, können Sie mir helfen?",
            options = listOf(
                "Entschuldigung, kannst du mir helfen?",
                "Entschuldigung, können Sie mir helfen?",
                "Entschuldigung, könnt ihr mir helfen?"
            ),
            correctIndex = 1,
            successExplanationEs = "¡Dominado! Con fuerzas de seguridad o desconocidos adultos en Alemania, «Sie» demuestra educación y respeto mutuo.",
            errorExplanationEs = "Usar «du» o «ihr» con un oficial desconocido puede interpretarse como falta de respeto o exceso de confianza fuera de lugar. En ámbitos oficiales usa siempre «Sie».",
            translatedExampleDe = "Guten Tag! Haben Sie einen Moment?",
            translatedExampleEs = "¡Buenos días! ¿Tiene usted un momento?",
            alternativeInstructionEs = "Práctica diferente: ahora estás con dos amigos íntimos en un café. ¿Cómo les hablas?",
            alternativePromptDe = "Amigos cercanos (grupo de dos):",
            alternativeOptions = listOf("Trinkt ihr Kaffee?", "Trinken Sie Kaffee?", "Trinkst du Kaffee?"),
            alternativeCorrectIndex = 0,
            alternativeFeedbackEs = "Con dos amigos cercanos el plural informal es «ihr»: «Trinkt ihr Kaffee?»."
        ),
        PedagogicalExercise(
            id = "ex_demo_2",
            phase = PedagogicalPhase.DEMOSTRAR,
            competency = Competency.ESCRIBIR,
            instructionEs = "Evaluación de cierre: completa el pronombre neutro en alemán.",
            contextEs = "En español decimos «Hoy hace frío» sin sujeto visible, pero el alemán exige un pronombre neutro.",
            promptDe = "_____ ist kalt heute.",
            promptEs = "Hoy hace frío.",
            audioCueDe = "Es ist kalt heute.",
            options = listOf("Er", "Sie", "Es", "Ich"),
            correctIndex = 2,
            successExplanationEs = "¡Sobresaliente! «Es» funciona como sujeto neutro obligatorio para expresiones de clima y estado general.",
            errorExplanationEs = "Recuerda que en alemán no existe oración sin sujeto. Para el clima o situaciones impersonales («hace frío», «es tarde») se usa siempre el pronombre neutro «Es».",
            translatedExampleDe = "Es ist acht Uhr.",
            translatedExampleEs = "Son las ocho (lit. ello es ocho horas).",
            alternativeInstructionEs = "Práctica diferente: ¿qué pronombre usarías para hablar de «un libro» (das Buch, género neutro)?",
            alternativePromptDe = "Das Buch ist gut. _____ ist neu.",
            alternativeOptions = listOf("Er", "Sie", "Es"),
            alternativeCorrectIndex = 2,
            alternativeFeedbackEs = "Como «das Buch» es neutro (das), se sustituye por «Es» («Es ist neu»)."
        )
    )

    val cefrRoadmap: List<CefrLevelInfo> = listOf(
        CefrLevelInfo(
            code = "Módulo 0",
            titleEs = "Preparación para el alemán",
            subtitleEs = "Base cero · Pronombres, sonidos y cortesía",
            descriptionEs = "Construye tus cimientos sin asumir conocimientos previos: pronombres personales, lógica del sujeto obligatorio, pronunciación inicial y protocolo cultural du/Sie.",
            keyTopics = listOf("9 pronombres personales", "du vs. Sie y cultura", "Sonidos ch / w / ie / s", "Método 5×5"),
            status = LevelStatus.ACTIVE,
            totalUnits = 1,
            completedUnits = 0
        ),
        CefrLevelInfo(
            code = "A1",
            titleEs = "Acceso (Anfänger)",
            subtitleEs = "Supervivencia cotidiana y primeras frases",
            descriptionEs = "Verbos sein y haben, artículos der/die/das, presente regular, preguntas W-Fragen, números, horarios y vida diaria.",
            keyTopics = listOf("Artículos der/die/das", "Conjugación presente", "Nominativo y Acusativo", "Orden V2"),
            status = LevelStatus.UPCOMING,
            totalUnits = 8,
            completedUnits = 0
        ),
        CefrLevelInfo(
            code = "A2",
            titleEs = "Plataforma (Grundlagen)",
            subtitleEs = "Pasado cercano y situaciones habituales",
            descriptionEs = "Perfekt (pasado hablado), caso Dativo, verbos modales y separables, preposiciones de lugar y viajes.",
            keyTopics = listOf("Caso Dativo", "Pasado Perfekt", "Verbos modales", "Oraciones con weil/dass"),
            status = LevelStatus.UPCOMING,
            totalUnits = 10,
            completedUnits = 0
        ),
        CefrLevelInfo(
            code = "B1",
            titleEs = "Umbral (Mittelstufe I)",
            subtitleEs = "Autonomía en trabajo, estudios y opinión",
            descriptionEs = "Präteritum narrativo, Genitivo, declinación completa de adjetivos, Konjunktiv II de cortesía y conectores complejos.",
            keyTopics = listOf("Declinación de adjetivos", "Konjunktiv II", "Voz pasiva básica", "Relativos"),
            status = LevelStatus.UPCOMING,
            totalUnits = 12,
            completedUnits = 0
        ),
        CefrLevelInfo(
            code = "B2",
            titleEs = "Avanzado (Mittelstufe II)",
            subtitleEs = "Argumentación fluida y registro profesional",
            descriptionEs = "Subordinadas avanzadas, doble infinitivo, nominalización, matices estilísticos y debate laboral.",
            keyTopics = listOf("Nomen-Verb-Verbindungen", "Pasiva con modales", "Partizip I y II", "Registro formal"),
            status = LevelStatus.UPCOMING,
            totalUnits = 12,
            completedUnits = 0
        ),
        CefrLevelInfo(
            code = "C1",
            titleEs = "Dominio Operativo Eficaz",
            subtitleEs = "Precisión académica y discursiva",
            descriptionEs = "Konjunktiv I (estilo indirecto periodístico), partículas modales (doch, halt, eben), textos científicos y retórica.",
            keyTopics = listOf("Konjunktiv I", "Partículas modales", "Nominalstil complejo", "Ensayo académico"),
            status = LevelStatus.UPCOMING,
            totalUnits = 10,
            completedUnits = 0
        ),
        CefrLevelInfo(
            code = "C2",
            titleEs = "Maestría (Großes Deutsches Sprachdiplom)",
            subtitleEs = "Dominio casi nativo y matices literarios",
            descriptionEs = "Comprensión total de registros dialectales, ironía, literatura contemporánea y redacción de alto nivel.",
            keyTopics = listOf("Estilística superior", "Variantes D-A-CH", "Retórica y matiz", "Lectura crítica"),
            status = LevelStatus.UPCOMING,
            totalUnits = 10,
            completedUnits = 0
        )
    )
}
