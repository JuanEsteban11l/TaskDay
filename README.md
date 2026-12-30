# TaskDay

Aplicación Android para registrar una tarea del día con un formulario y ver su resumen. Practica la navegación entre pantallas y el paso de datos de una a otra.

**Tecnologías:** Java, Android Studio, vistas XML y Material Components.

## Cómo funciona

1. **Inicio:** permite comenzar o salir.
2. **Formulario:** pide nombre, descripción, fecha, hora, categoría (Estudio, Personal o Trabajo), prioridad (Alta, Media o Baja) y si se quiere recordatorio.
3. **Confirmación:** muestra el resumen y permite registrar otra tarea.

El nombre, la categoría y la prioridad son obligatorios. Si falta alguno, la aplicación avisa y no avanza.

## Cómo ejecutarla

1. Clona el repositorio:

```bash
git clone https://github.com/JuanEsteban11l/TaskDay.git
```

2. Abre la carpeta en una versión reciente de Android Studio, compatible con Android Gradle Plugin 9.
3. Elige un emulador o un teléfono con Android 7.0 (API 24) o superior y pulsa **Run**.

## Dónde está el código

| Clase | Pantalla |
|---|---|
| `MainActivity` | Inicio |
| `FormularioActivity` | Formulario, validación y selectores de fecha y hora |
| `ConfirmacionActivity` | Resumen, con los datos recibidos mediante un `Intent` |

## Mejoras pendientes

- Guardar las tareas: por ahora solo se muestran y se pierden al cerrar.
- Enviar una notificación real cuando se activa el recordatorio.
- Mostrar la lista de tareas registradas.
