package com.example.museoegipcio.data

import com.example.museoegipcio.model.Articulo
import com.example.museoegipcio.R

object DataSource {


    val vidaCotidiana = listOf(

        Articulo(
            id = 1,
            titulo = "La alimentación en el Antiguo Egipto",
            descripcion = "Descubre qué alimentos consumían los antiguos egipcios.",
            detalle = """
                La alimentación egipcia dependía principalmente de la agricultura
                desarrollada a orillas del río Nilo.

                El pan y la cerveza eran alimentos fundamentales en la dieta diaria.
                También consumían cebollas, ajos, lentejas, habas, dátiles, higos,
                uvas y otras frutas.

                Las familias con mayores recursos podían consumir pescado, aves,
                carne de res y vino. La alimentación variaba según la posición
                social y la disponibilidad de productos.

                Las crecidas del Nilo permitían fertilizar los campos y obtener
                cosechas que sostenían a gran parte de la población.
            """.trimIndent(),
            imagen = R.drawable.alimentos_egipto,
            descripcionAudio = "Representación de alimentos, panes, frutas y productos agrícolas del Antiguo Egipto.",
            imagenSecundaria = R.drawable.alimentos_variedad,
            descripcionAudioSecundaria = "Variedad de alimentos consumidos en el Antiguo Egipto, como frutas, verduras y cereales."
        ),

        Articulo(
            id = 2,
            titulo = "La vestimenta egipcia",
            descripcion = "Conoce cómo se vestían hombres y mujeres.",
            detalle = """
                La vestimenta egipcia estaba adaptada al clima cálido y seco.
                El lino era el material más utilizado porque era ligero y fresco.

                Los hombres solían utilizar faldellines, mientras que las mujeres
                llevaban vestidos largos o túnicas.

                Las personas de mayor posición social utilizaban prendas más
                elaboradas, pelucas, collares, brazaletes y adornos.
x
                Los colores blancos y claros eran frecuentes, aunque también
                existían prendas decoradas con colores y diseños.
            """.trimIndent(),
            imagen = R.drawable.vestimenta_egipcia,
            descripcionAudio = "Vestimenta de lino, joyería y adornos utilizados por hombres y mujeres egipcios.",
            imagenSecundaria = R.drawable.vestimenta_detalle,
            descripcionAudioSecundaria = "Detalle de las prendas de lino y los adornos utilizados en la vestimenta del Antiguo Egipto."
        ),

        Articulo(
            id = 3,
            titulo = "La familia y la sociedad",
            descripcion = "Conoce la organización familiar y social.",
            detalle = """
                La familia era una parte fundamental de la sociedad egipcia.
                Los hogares podían estar formados por padres, hijos y otros
                familiares.

                La sociedad estaba organizada en distintos grupos: el faraón,
                la nobleza, los sacerdotes, los escribas, los artesanos,
                los comerciantes, los campesinos y los trabajadores.

                Las mujeres podían poseer propiedades, administrar bienes y
                participar en actividades económicas, aunque sus oportunidades
                dependían de las circunstancias sociales.
            """.trimIndent(),
            imagen = R.drawable.familia_egipcia,
            descripcionAudio = "Escena de una familia egipcia y distintos grupos sociales realizando sus actividades.",
            imagenSecundaria = R.drawable.familia_detalle,
            descripcionAudioSecundaria = "Escena que representa la convivencia familiar y la organización de la sociedad en el Antiguo Egipto."
        ),

        Articulo(
            id = 4,
            titulo = "El trabajo y los oficios",
            descripcion = "Descubre las actividades que sostenían la economía.",
            detalle = """
                La economía egipcia dependía de diferentes actividades laborales.

                Los campesinos cultivaban trigo, cebada y otros productos.
                Los artesanos elaboraban cerámica, muebles, joyas y herramientas.

                Los escribas registraban cosechas, impuestos y actividades
                administrativas mediante la escritura.

                También existían comerciantes, pescadores, constructores y
                trabajadores especializados que participaban en grandes proyectos.
            """.trimIndent(),
            imagen = R.drawable.trabajo_egipcio,
            descripcionAudio = "Artesanos, campesinos, escribas y trabajadores desempeñando sus oficios.",
            imagenSecundaria = R.drawable.trabajo_detalle,
            descripcionAudioSecundaria = "Detalle de las actividades laborales y los oficios que realizaban los antiguos egipcios."
        ),

        Articulo(
            id = 5,
            titulo = "Educación y escritura",
            descripcion = "Conoce cómo aprendían y escribían los egipcios.",
            detalle = """
                La educación formal estaba principalmente relacionada con
                determinados grupos sociales y con la formación de escribas.

                Los estudiantes aprendían a leer, escribir y realizar cálculos.
                Practicaban sobre tablillas y fragmentos de cerámica conocidos
                como ostraca.

                Los jeroglíficos eran uno de los sistemas de escritura egipcios.
                También se utilizaron formas cursivas como la escritura hierática.

                Los escribas tenían una función importante en la administración,
                la religión y la conservación del conocimiento.
            """.trimIndent(),
            imagen = R.drawable.escritura_egipcia,
            descripcionAudio = "Un escriba egipcio utilizando papiro y herramientas para escribir.",
            imagenSecundaria = R.drawable.escritura_detalle,
            descripcionAudioSecundaria = "Detalle de los materiales y signos utilizados por los escribas egipcios para registrar información."
        )
    )

    // SECCIÓN 2: ARQUITECTURA
    val arquitectura = listOf(

        Articulo(
            id = 6,
            titulo = "Las grandes pirámides de Guiza",
            descripcion = "Descubre una de las maravillas del mundo antiguo.",
            detalle = """
                Las pirámides de Guiza fueron construidas durante el Reino Antiguo
                de Egipto, principalmente en la dinastía IV.

                Destacan las pirámides de Keops, Kefrén y Micerino.

                Estos monumentos funcionaban como complejos funerarios destinados
                a los faraones. Su construcción requería organización, planificación,
                conocimientos matemáticos y una enorme fuerza de trabajo.

                La Gran Pirámide fue construida para el faraón Keops y es la única
                de las siete maravillas del mundo antiguo que permanece en pie.
            """.trimIndent(),
            imagen = R.drawable.piramides_guiza,
            descripcionAudio = "Vista de las tres grandes pirámides de Guiza en el desierto egipcio.",
            imagenSecundaria = R.drawable.piramides_panorama,
            descripcionAudioSecundaria = "Vista panorámica de las pirámides de Guiza, construidas para los faraones Keops, Kefrén y Micerino."
        ),

        Articulo(
            id = 7,
            titulo = "Los templos egipcios",
            descripcion = "Conoce los espacios dedicados a los dioses.",
            detalle = """
                Los templos eran centros religiosos y económicos fundamentales.

                Estaban dedicados a distintas divinidades y contenían patios,
                salas con columnas, santuarios y espacios ceremoniales.

                Entre los templos más conocidos se encuentran Karnak y Luxor,
                ubicados en la antigua ciudad de Tebas.

                Sus muros estaban decorados con relieves e inscripciones que
                representaban ceremonias, dioses y faraones.
            """.trimIndent(),
            imagen = R.drawable.templos_egipcios,
            descripcionAudio = "Columnas monumentales y relieves del templo egipcio de Karnak.",
            imagenSecundaria = R.drawable.templo_abu_simbel,
            descripcionAudioSecundaria = "Vista del templo de Abu Simbel, con sus enormes estatuas de faraones talladas en la roca."
        ),

        Articulo(
            id = 8,
            titulo = "El Valle de los Reyes",
            descripcion = "Explora el lugar de descanso de los faraones.",
            detalle = """
                El Valle de los Reyes se encuentra en la ribera occidental del Nilo,
                cerca de la antigua Tebas.

                Fue utilizado principalmente durante el Reino Nuevo como lugar
                de enterramiento de numerosos faraones y personajes importantes.

                Sus tumbas fueron excavadas en la roca y contenían cámaras,
                corredores y pinturas relacionadas con las creencias funerarias.

                Una de las tumbas más famosas es la de Tutankamón, descubierta
                en 1922 por Howard Carter.
            """.trimIndent(),
            imagen = R.drawable.valle_reyes,
            descripcionAudio = "Entrada de una tumba excavada en la roca del Valle de los Reyes.",
            imagenSecundaria = R.drawable.tumba_tutankamon,
            descripcionAudioSecundaria = "Vista de la tumba de Tutankamón, descubierta en 1922 en el Valle de los Reyes."
        ),

        Articulo(
            id = 9,
            titulo = "Obeliscos y monumentos",
            descripcion = "Conoce las enormes estructuras de piedra.",
            detalle = """
                Los obeliscos eran monumentos altos y estrechos, generalmente
                elaborados en una sola pieza de piedra.

                Solían construirse en granito y estaban relacionados con el culto
                solar y la autoridad del faraón.

                Sus cuatro caras podían contener jeroglíficos que registraban
                nombres, títulos y acontecimientos reales.

                Muchos obeliscos fueron trasladados a otras ciudades del mundo
                durante épocas posteriores.
            """.trimIndent(),
            imagen = R.drawable.obeliscos_egipcios,
            descripcionAudio = "Obelisco egipcio de piedra con inscripciones jeroglíficas.",
            imagenSecundaria = R.drawable.obelisco_hatshepsut,
            descripcionAudioSecundaria = "Obelisco asociado a la faraona Hatshepsut, con inscripciones jeroglíficas talladas en piedra."
        ),

        Articulo(
            id = 10,
            titulo = "Construcción y materiales",
            descripcion = "Descubre cómo levantaban sus grandes edificios.",
            detalle = """
                Los antiguos egipcios utilizaron materiales como piedra caliza,
                granito, arenisca y adobe.

                Para transportar bloques empleaban trineos, cuerdas, rampas
                y embarcaciones que aprovechaban el río Nilo.

                La construcción requería arquitectos, supervisores, canteros,
                artesanos y trabajadores especializados.

                La organización del trabajo y el conocimiento técnico permitieron
                desarrollar monumentos que han sobrevivido durante milenios.
            """.trimIndent(),
            imagen = R.drawable.construccion_egipcia,
            descripcionAudio = "Trabajadores antiguos transportando bloques de piedra para una construcción monumental.",
            imagenSecundaria = R.drawable.cantera_asuan,
            descripcionAudioSecundaria = "Vista de las canteras de Asuán, donde se extraía granito utilizado en los monumentos del Antiguo Egipto."
        )
    )

    // SECCIÓN 3: ARTE
    val arte = listOf(

        Articulo(
            id = 11,
            titulo = "La pintura egipcia",
            descripcion = "Descubre los colores y reglas de la pintura antigua.",
            detalle = """
                La pintura egipcia decoraba tumbas, templos y objetos cotidianos.

                Sus representaciones seguían convenciones artísticas muy definidas.
                La cabeza y las piernas podían aparecer de perfil, mientras que
                los ojos y el torso se mostraban de frente.

                Los colores se obtenían de minerales y otros materiales naturales.

                Las escenas representaban actividades agrícolas, ceremonias,
                dioses, faraones y aspectos de la vida cotidiana.
            """.trimIndent(),
            imagen = R.drawable.pintura_egipcia,
            descripcionAudio = "Pintura mural egipcia con figuras humanas y escenas de la vida antigua.",
            imagenSecundaria = R.drawable.pintura_nebamun,
            descripcionAudioSecundaria = "Pintura de la tumba de Nebamun que representa escenas de la vida cotidiana y la naturaleza."
        ),

        Articulo(
            id = 12,
            titulo = "La escultura egipcia",
            descripcion = "Conoce las estatuas de faraones y divinidades.",
            detalle = """
                La escultura egipcia tenía funciones religiosas, funerarias
                y políticas.

                Se elaboraban estatuas de faraones, dioses, funcionarios y
                personas importantes.

                Los materiales incluían piedra caliza, granito, madera y otros
                recursos.

                Muchas esculturas utilizaban posturas frontales y expresiones
                solemnes para transmitir autoridad y permanencia.
            """.trimIndent(),
            imagen = R.drawable.escultura_egipcia,
            descripcionAudio = "Escultura de un faraón egipcio tallada en piedra.",
            imagenSecundaria = R.drawable.esfinge_guiza,
            descripcionAudioSecundaria = "La Gran Esfinge de Guiza, escultura monumental con cuerpo de león y cabeza humana."
        ),

        Articulo(
            id = 13,
            titulo = "Los jeroglíficos",
            descripcion = "Descifra el sistema de escritura del Antiguo Egipto.",
            detalle = """
                Los jeroglíficos eran un sistema de escritura que combinaba
                signos con distintos valores.

                Algunos representaban sonidos, otros palabras y otros ayudaban
                a interpretar el significado de los signos.

                Se escribían sobre piedra, paredes de templos, tumbas y papiros.

                La Piedra de Rosetta fue fundamental para descifrar los
                jeroglíficos gracias a sus inscripciones en tres escrituras.
            """.trimIndent(),
            imagen = R.drawable.jeroglificos_egipcios,
            descripcionAudio = "Inscripciones de jeroglíficos egipcios grabados sobre una pared de piedra.",
            imagenSecundaria = R.drawable.piedra_rosetta,
            descripcionAudioSecundaria = "La Piedra de Rosetta, con inscripciones en jeroglíficos egipcios, escritura demótica y griego antiguo."
        ),

        Articulo(
            id = 14,
            titulo = "La joyería y los adornos",
            descripcion = "Explora los objetos decorativos egipcios.",
            detalle = """
                La joyería egipcia era utilizada por hombres y mujeres
                de diferentes grupos sociales.

                Se elaboraban collares, brazaletes, anillos, pendientes
                y amuletos.

                Los artesanos trabajaban con oro, piedras semipreciosas,
                vidrio y fayenza.

                Algunos adornos tenían un significado religioso y protector,
                además de su valor estético.
            """.trimIndent(),
            imagen = R.drawable.joyeria_egipcia,
            descripcionAudio = "Collares, brazaletes y amuletos de la joyería del Antiguo Egipto.",
            imagenSecundaria = R.drawable.collar_egipcio,
            descripcionAudioSecundaria = "Collar egipcio elaborado con materiales decorativos y piedras de colores, utilizado como adorno personal."
        ),

        Articulo(
            id = 15,
            titulo = "El arte funerario",
            descripcion = "Descubre el arte relacionado con la vida después de la muerte.",
            detalle = """
                El arte funerario estaba estrechamente relacionado con las
                creencias egipcias sobre la existencia después de la muerte.

                Las tumbas podían contener pinturas, esculturas, sarcófagos,
                amuletos y objetos personales.

                Los egipcios creían que determinados rituales y elementos
                ayudaban al difunto en su viaje al más allá.

                El Libro de los Muertos reunía fórmulas y textos religiosos
                destinados a orientar al fallecido en ese recorrido.
            """.trimIndent(),
            imagen = R.drawable.arte_funerario,
            descripcionAudio = "Sarcófago decorado y objetos funerarios del Antiguo Egipto.",
            imagenSecundaria = R.drawable.libro_muertos_ani,
            descripcionAudioSecundaria = "Fragmento del Libro de los Muertos de Ani, con ilustraciones y textos funerarios destinados a guiar al difunto en el más allá."
        )
    )
}