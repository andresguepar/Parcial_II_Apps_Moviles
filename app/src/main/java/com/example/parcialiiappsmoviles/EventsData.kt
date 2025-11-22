package com.example.parcialiiappsmoviles

// Lista de eventos de ejemplo
object TechEventsRepository {
    val events = listOf(
        TechEvent(
            id = 1,
            title = "Android Masterclass 2025",
            shortDescription = "Aprende Jetpack Compose desde cero",
            detailedDescription = "Un evento intensivo de 3 días donde aprenderás a construir aplicaciones Android modernas utilizando Jetpack Compose. Incluye talleres prácticos, sesiones de preguntas y respuestas con expertos, y networking con otros desarrolladores Android. Se cubrirán temas como LazyColumn, navegación type-safe, gestión de estado con remember y StateFlow, y optimización de UI.",
            imageUrl = "https://images.unsplash.com/photo-1517694712202-14dd9538aa97?w=500&h=400&fit=crop",
            date = "15 de Diciembre, 2025",
            location = "Bogotá, Colombia",
            capacity = 150
        ),
        TechEvent(
            id = 2,
            title = "Kotlin for Backend",
            shortDescription = "Desarrollo backend escalable con Kotlin",
            detailedDescription = "Explora las mejores prácticas para desarrollar aplicaciones backend robustas usando Kotlin. Aprenderás sobre Spring Boot, manejo de bases de datos, arquitectura de microservicios, y cómo integrar Kotlin con sistemas legados. Ideal para desarrolladores que quieren expandir sus habilidades más allá del desarrollo móvil.",
            imageUrl = "https://images.unsplash.com/photo-1517694712202-14dd9538aa97?w=500&h=400&fit=crop",
            date = "20 de Diciembre, 2025",
            location = "Medellín, Colombia",
            capacity = 120
        ),
        TechEvent(
            id = 3,
            title = "Material Design 3 Workshop",
            shortDescription = "Diseño UI moderno y consistente",
            detailedDescription = "Sumérgete en Material Design 3 y aprende a crear interfaces de usuario hermosas y funcionales. Este workshop cubre componentes, temas, animaciones, y cómo usar Figma junto con Jetpack Compose. Trabajarás en proyectos reales y aprenderás las transiciones suaves entre pantallas.",
            imageUrl = "https://images.unsplash.com/photo-1561070791-2526d30994b5?w=500&h=400&fit=crop",
            date = "28 de Diciembre, 2025",
            location = "Cali, Colombia",
            capacity = 100
        ),
        TechEvent(
            id = 4,
            title = "Firebase & Cloud Integration",
            shortDescription = "Conecta tus apps con Firebase y Google Cloud",
            detailedDescription = "Aprende a integrar Firebase en tus aplicaciones Android: Firestore, Realtime Database, Authentication, Cloud Storage, y Analytics. También exploraremos Google Cloud Platform (GCP) para backend y cómo escalar aplicaciones. Incluye casos de uso reales y best practices de seguridad.",
            imageUrl = "https://images.unsplash.com/photo-1516321318423-f06f70d504d0?w=500&h=400&fit=crop",
            date = "5 de Enero, 2026",
            location = "Bogotá, Colombia",
            capacity = 180
        ),
        TechEvent(
            id = 5,
            title = "Testing & Quality Assurance",
            shortDescription = "Asegura la calidad de tu código",
            detailedDescription = "Domina las prácticas de testing en Android: unit tests, integration tests, UI tests con Compose, y testing de navegación. Aprenderás sobre TDD (Test-Driven Development), mocking con Mockk, fixtures, y cómo medir cobertura de código. Includes ISO/IEC 42001 considerations para quality management.",
            imageUrl = "https://images.unsplash.com/photo-1454165804606-c3d57bc86b40?w=500&h=400&fit=crop",
            date = "10 de Enero, 2026",
            location = "Medellín, Colombia",
            capacity = 110
        ),
        TechEvent(
            id = 6,
            title = "Flutter & Cross-Platform Development",
            shortDescription = "Desarrolla para iOS y Android simultáneamente",
            detailedDescription = "Descubre Flutter y cómo construir aplicaciones hermosas para iOS y Android con un único código. Este evento cubre widgets, manejo de estado con Provider y Riverpod, integración con native code en Kotlin, y deployment en ambas plataformas. Perfecto para desarrolladores que quieren maximizar productividad.",
            imageUrl = "https://images.unsplash.com/photo-1633356122544-f134324ef6db?w=500&h=400&fit=crop",
            date = "15 de Enero, 2026",
            location = "Bogotá, Colombia",
            capacity = 140
        )
    )
}
