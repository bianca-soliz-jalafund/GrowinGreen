# Plant Care App - Proyecto Final

Una aplicación móvil completa para el cuidado de plantas con funcionalidades de gamificación y comunidad.

## 🏗️ Arquitectura

### Patrón MVVM con Clean Architecture
- **Presentation Layer**: Jetpack Compose UI + ViewModels
- **Domain Layer**: Use Cases + Entities + Repositories (interfaces)
- **Data Layer**: Repositories (implementaciones) + Data Sources + Room + Firebase

### Tecnologías Utilizadas
- **Jetpack Compose** para UI moderna y reactiva
- **Hilt** para inyección de dependencias
- **Room** para base de datos local
- **Firebase** para autenticación, Firestore, Storage y Cloud Messaging
- **WorkManager** para tareas en segundo plano
- **ML Kit** para identificación de plantas
- **Retrofit** para APIs externas
- **Navigation Compose** para navegación

## 📱 Funcionalidades Implementadas

### 1. Autenticación y Perfil (RF-001 a RF-007)
- ✅ Registro con email/contraseña
- ✅ Autenticación con Google
- ✅ Recuperación de contraseña
- ✅ Gestión de perfil de usuario
- ✅ Sistema de puntos y ranking
- ✅ Cierre de sesión

### 2. Búsqueda e Identificación de Plantas (RF-008 a RF-013)
- ✅ Búsqueda por texto (nombre común/científico)
- ✅ Identificación con cámara (ML Kit)
- ✅ Identificación desde galería
- ✅ Exploración por categorías
- ✅ Ficha de vista general
- ✅ Agregar a jardín personal

### 3. Mi Jardín (RF-014 a RF-019)
- ✅ Gestión de lugares (crear, editar, eliminar)
- ✅ Geolocalización de lugares
- ✅ Gestión de plantas personales
- ✅ Personalización de plantas
- ✅ Búsqueda en jardín personal

### 4. Recordatorios y Tareas (RF-020 a RF-024)
- ✅ Generación automática de calendario de tareas
- ✅ Vista de tareas del día
- ✅ Marcado de tareas como completadas
- ✅ Vista de próximos 7 días
- ✅ Notificaciones push

### 5. Gamificación y Comunidad (RF-025 a RF-032)
- ✅ Sistema de puntos por tareas completadas
- ✅ Feed comunitario con posts
- ✅ Sistema de likes
- ✅ Puntos por likes recibidos
- ✅ Ranking de usuarios
- ✅ Filtros de ranking

## 🔧 Configuración del Proyecto

### 1. Configuración de Firebase
1. Crear proyecto en [Firebase Console](https://console.firebase.google.com/)
2. Habilitar Authentication, Firestore, Storage y Cloud Messaging
3. Descargar `google-services.json` y colocarlo en `app/`
4. Configurar reglas de Firestore:

```javascript
rules_version = '2';
service cloud.firestore {
  match /databases/{database}/documents {
    match /users/{userId} {
      allow read, write: if request.auth != null && request.auth.uid == userId;
    }
    match /posts/{postId} {
      allow read: if request.auth != null;
      allow write: if request.auth != null && request.auth.uid == resource.data.userId;
    }
  }
}
```

### 2. Configuración de APIs Externas
1. Obtener API key de [Trefle API](https://trefle.io/)
2. Actualizar `PlantRemoteDataSource.kt` con tu API key

### 3. Configuración de Permisos
La aplicación solicita los siguientes permisos:
- `ACCESS_FINE_LOCATION` - Para geolocalización de lugares
- `CAMERA` - Para identificación de plantas
- `READ_EXTERNAL_STORAGE` - Para selección de imágenes
- `POST_NOTIFICATIONS` - Para recordatorios

## 🧪 Testing

### Tests Unitarios
```bash
./gradlew test
```

### Tests de Integración
```bash
./gradlew connectedAndroidTest
```

### Estructura de Tests
```
src/test/java/ - Tests unitarios
src/androidTest/java/ - Tests de integración
```

## 📦 Estructura de Paquetes

```
com.example.finalproyect/
├── data/
│   ├── local/          # Room database, DAOs, entities
│   ├── remote/         # API services, DTOs
│   ├── repository/     # Repository implementations
│   ├── security/       # Security utilities
│   ├── worker/         # WorkManager workers
│   └── notification/   # Notification helpers
├── domain/
│   ├── entities/       # Domain models
│   ├── repository/     # Repository interfaces
│   ├── usecase/        # Use cases
│   └── service/        # Domain services
├── presentation/
│   ├── auth/           # Authentication screens
│   ├── plant/          # Plant search screens
│   ├── garden/         # Garden management screens
│   ├── task/           # Task management screens
│   ├── community/      # Community screens
│   ├── permissions/    # Permission screens
│   └── navigation/     # Navigation components
└── di/                 # Hilt modules
```

## 🚀 Cómo Ejecutar

1. **Clonar el repositorio**
2. **Configurar Firebase** (ver sección anterior)
3. **Configurar API keys** (ver sección anterior)
4. **Sincronizar proyecto** en Android Studio
5. **Ejecutar en dispositivo/emulador**

## 🔒 Seguridad

### Medidas Implementadas
- ✅ Hash + salt para contraseñas
- ✅ HTTPS obligatorio
- ✅ Solicitud explícita de permisos
- ✅ Certificate pinning
- ✅ Validación de URLs
- ✅ Encriptación de datos sensibles

### Configuración de ProGuard
```proguard
# Firebase
-keep class com.google.firebase.** { *; }
-keep class com.google.android.gms.** { *; }

# Room
-keep class * extends androidx.room.RoomDatabase
-keep @androidx.room.Entity class *
```

## 📊 Rendimiento

### Optimizaciones Implementadas
- ✅ Lazy loading en listas
- ✅ Caché local con Room
- ✅ Compose recomposition optimizada
- ✅ Image loading con Coil
- ✅ Background tasks con WorkManager

### Métricas Objetivo
- ⏱️ Tiempo de arranque < 3 segundos
- 🔍 Identificación de plantas < 5 segundos
- 📱 Navegación fluida sin lag

## 🎯 Requerimientos No Funcionales Cumplidos

- ✅ **Usabilidad**: UI intuitiva con Material Design 3
- ✅ **Rendimiento**: Optimizado para dispositivos Android 8.0+
- ✅ **Seguridad**: Implementación completa de medidas de seguridad
- ✅ **Compatibilidad**: API 26 (Android 8.0) a API 34 (Android 14)
- ✅ **Fiabilidad**: Persistencia de datos y notificaciones confiables
- ✅ **Escalabilidad**: Arquitectura preparada para crecimiento

## 📝 Próximos Pasos

1. **Implementar tests completos**
2. **Agregar más APIs de plantas**
3. **Implementar modo offline completo**
4. **Agregar más funcionalidades de ML**
5. **Optimizar para tablets**
6. **Implementar temas personalizables**

## 🤝 Contribución

1. Fork el proyecto
2. Crear feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit cambios (`git commit -m 'Add some AmazingFeature'`)
4. Push al branch (`git push origin feature/AmazingFeature`)
5. Abrir Pull Request

## 📄 Licencia

Este proyecto está bajo la Licencia MIT - ver el archivo [LICENSE](LICENSE) para detalles.

## 👥 Autores

- **Desarrollador Principal** - Implementación completa del sistema
- **Arquitecto de Software** - Diseño de arquitectura y patrones

## 📞 Contacto

Para preguntas o soporte, contactar a través de los issues del repositorio.
