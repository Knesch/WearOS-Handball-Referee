# Árbitro de Balonmano (Wear OS)

Esta aplicación se utiliza para contar goles y cronometrar partidos en un reloj Wear OS.

## Funciones (Wear OS App)

* **Pantalla de inicio**: Inicio rápido mediante "Nuevo partido" o configuración de equipos.
* **Personalización de colores**: Colores de camiseta individuales para local y visitante.
* **Cronometraje preciso**: Iniciar y detener el tiempo tocando la pantalla.
* **Máquina de estados y fases**:
    * **1.ª parte**: Duración configurable (20, 25, 30 minutos o personalizada).
    * **Descanso**: Duración configurable (10 minutos, personalizada o "Desactivado" para transición directa a la 2.ª parte).
    * **2.ª parte**: Transición automática o manual.
* **Modo de visualización 2.ª parte**: Visualización configurable (0 a 30 min o 30 a 60 min).
* **Aviso últimos 30 segundos**: Alerta de vibración distintiva 30 segundos antes del final de la 2.ª parte (activable, por defecto: Activado).
* **Registro de goles**: Tocar para sumar gol (+1), mantener pulsado para corregir (-1).
* **Soporte multilingüe**: Compatible con alemán, inglés, danés, sueco, noruego, francés, español, polaco, croata y portugués.

## Funciones (Companion App - Smartphone)

* **Gestión de dispositivos**: Detección automática de relojes Wear OS conectados.
* **Asistente de instalación**: Comprueba si la aplicación Wear OS está instalada en el reloj y ofrece un enlace directo a Play Store.
* **Diseño moderno**: Utiliza un diseño de borde a borde para un aprovechamiento óptimo de la pantalla.
* **Soporte de modo oscuro**: La aplicación se adapta automáticamente a la configuración del sistema del smartphone (Claro/Oscuro).
* **Color dinámico**: Compatible con Material You (Android 12+) para un esquema de colores armonioso.

## Operación (Wear OS)

| Acción | Resultado |
|:---|:---|
| **Tocar tiempo** | Iniciar / Detener reloj |
| **Botones de volumen** | Iniciar / Detener reloj |
| **Mantener presionado tiempo** | Ajustar tiempo |
| **Tocar mitad de gol** | Añadir gol (+1) |
| **Mantener presionado mitad** | Restar gol (-1) |
| **Menú -> Siguiente fase** | Cambiar a descanso / 2.ª parte |
| **Menú -> Restablecer** | Borrar todo |

## Pruebas unitarias
```bash
./gradlew test
```
