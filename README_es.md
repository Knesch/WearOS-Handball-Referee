# Árbitro de Balonmano (Wear OS)

Esta aplicación se utiliza para contar goles y cronometrar partidos en un reloj Wear OS.

## Funciones (Wear OS App)

* **Pantalla de inicio**: Inicio rápido mediante "Nuevo partido" o configuración de equipos.
* **Personalización de colores**: Colores de camiseta individuales para local y visitante.
* **Cronometraje preciso**: Iniciar y detener el tiempo tocando la pantalla.
* **Corrección de tiempo**: Mantener presionado el cronómetro detenido abre un diálogo de ajuste de alta contraste.
* **Máquina de estados y fases**:
    * **1.ª parte**: Duración configurable (20, 25, 30 minutos o personalizada).
    * **Descanso**: Duración configurable (10 minutos, personalizada o "Desactivado" para transición directa a la 2.ª parte).
    * **2.ª parte**: Transición automática o manual.
* **Corrección de fase**: Mantener presionado el indicador de estado abre un menú para corregir la fase del partido.
* **Modo de visualización 2.ª parte**: Visualización configurable (0 a 30 min o dinámico X a 2X min).
* **Aviso últimos 30 segundos**: Alerta de vibración distintiva 30 segundos antes del final de la 2.ª parte (activable, por defecto: Activado).
* **Registro de goles**: Tocar para sumar gol (+1), mantener pulsado para corregir (-1).
* **Soporte multilingüe**: Compatible con 10 idiomas con detección automática del idioma del sistema.

## Funciones (Companion App - Smartphone)

* **Gestión de dispositivos**: Detección automática de relojes Wear OS conectados.
* **Sincronización de configuración**: Transmitir todos los ajustes del teléfono al reloj.
* **Diseño moderno**: Diseño de borde a borde y soporte de modo oscuro.

## Operación (Wear OS)

| Acción | Resultado |
|:---|:---|
| **Tocar tiempo** | Iniciar / Detener reloj |
| **Botones de volumen** | Iniciar / Detener reloj |
| **Mantener presionado tiempo** | Ajustar tiempo |
| **Mantener presionado estado** | Corregir estado del partido |
| **Tocar mitad de gol** | Añadir gol (+1) |
| **Mantener presionado mitad** | Restar gol (-1) |
| **Menú -> Siguiente fase** | Cambiar a descanso / 2.ª parte |
| **Menú -> Restablecer** | Borrar todo |

## Pruebas unitarias
```bash
./gradlew test
```
