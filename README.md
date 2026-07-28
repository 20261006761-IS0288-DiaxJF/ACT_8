#  Editor de Texto con Deshacer/Rehacer (Taller 8)

Para la realización del código de este taller se pidió una ayuda ligera de orientación para estructurar la lógica bidireccional y asegurar que el truncamiento de punteros al escribir tras un deshacer descartara correctamente la rama de estados obsoleta.

---

##  ¿Cómo funciona el programa y para qué sirve cada parte?

El propósito de este proyecto es simular la funcionalidad de Deshacer (`Undo`) y Rehacer (`Redo`) de un editor de texto moderno utilizando una **Lista Doblemente Enlazada** creada desde cero. Cada cambio realizado en el texto se guarda como un nodo independiente que puede ser navegado hacia atrás o hacia adelante.

A continuación explico la función de cada elemento del código:

### 1. `EstadoDocumento.java`
¿Para qué sirve? Guarda el contenido del texto en una versión o instante determinado del tiempo.

### 2. `NodoDoble.java`
¿Para qué sirve? Es el elemento clave de la lista doblemente enlazada. Mantiene la referencia al objeto `EstadoDocumento` y posee dos punteros: `anterior` (hacia el estado pasado) y `siguiente` (hacia el estado futuro).

### 3. `HistorialDocumento.java`
¿Para qué sirve? Es la estructura que gestiona la navegación por los estados mediante tres referencias principales: `cabeza`, `cola` y `actual`. Sus métodos principales son:
* `deshacer()`: Mueve el puntero `actual` hacia atrás usando `actual.getAnterior()`.
* `rehacer()`: Mueve el puntero `actual` hacia adelante mediante `actual.getSiguiente()`.
* `agregarEstado()`: Si el usuario escribe algo nuevo estando posicionado en un estado intermedio (habiendo deshecho cambios previos), este método rompe la referencia hacia adelante (`actual.setSiguiente(null)`). De esta forma se descarta la rama obsoleta (truncamiento) y se engancha la nueva versión en la cima del historial.

### 4. `EditorTexto.java`
¿Para qué sirve? Ofrece la interfaz interactiva por línea de comandos para que el usuario pueda ingresar comandos de escritura, deshacer cambios con `u` o rehacerlos con `r`.

### 5. `Main.java`
¿Para qué sirve? Instancia el editor y da inicio a la sesión de trabajo.

---

##  ¿Se usaron cosas de más?

No. Se empleó una implementación limpia enfocada exclusivamente en lo solicitado:
* Estructura doblemente enlazada creada desde cero mediante punteros directos sin bibliotecas auxiliares de colecciones.
* Gestión nativa de referencias para realizar el truncamiento explícito del árbol o rama de estados en memoria.