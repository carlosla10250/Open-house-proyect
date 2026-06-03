Markdown
# Proyecto: Asistente Virtual en Consola (Java 21)

Este es un proyecto escolar de un asistente virtual interactivo que corre directamente en la terminal. El objetivo principal es aplicar conceptos de programación modular en Java 21, consumo de APIs mediante HTTP y manejo de errores para que la aplicación no se cierre si el usuario ingresa datos incorrectos.

## Funcionalidades implementadas

El programa cumple con todos los requerimientos de la guía de la siguiente manera:

1. **Saludo y Menú interactivo:** Al iniciar da la bienvenida y muestra un menú que se repite en bucle hasta que el usuario elige explícitamente la opción de salir.
2. **Entrada flexible:** El menú entiende tanto el número de la opción (ej. `2`) como palabras clave en texto (ej. `clima`), ignorando mayúsculas y espacios innecesarios.
3. **Calculadora con historial:** Permite ingresar varios números uno tras otro guardándolos en un `ArrayList`. Realiza la operación de forma secuencial y tiene una validación para evitar el error de división entre cero.
4. **Consulta de Clima (API externa):** Conecta a internet usando `HttpClient` nativo para traer el clima actual de Escuintla, Guatemala, a través del servicio gratuito `wttr.in`. No requiere tokens ni configuraciones complejas.
5. **Chistes de programación:** Devuelve chistes aleatorios usando la clase `Random`. Cuenta con una lógica de control para que no te salga el mismo chiste dos veces seguidas.
6. **Búsqueda de música:** Pide el nombre de una canción, procesa el texto para que sea una URL válida (`URLEncoder`) y abre de forma automática el navegador web con los resultados en YouTube.
7. **Control de excepciones:** Todo el programa está protegido con bloques `try-catch` para capturar errores típicos (como meter letras en lugar de números en la calculadora o fallas si te quedas sin internet).

---

## Estructura de carpetas y paquetes

El código se organizó dividiendo las responsabilidades en paquetes dentro de la carpeta `src`:

* `edu.cecade.asistente.Main.java`: Es el archivo principal que arranca todo el programa.
* `edu.cecade.asistente.app.AsistenteVirtual.java`: Contiene la lógica del menú, los bucles y la lectura de datos por teclado.
* `edu.cecade.asistente.config.Configuracion.java`: Guarda variables fijas como la ciudad por defecto y la dirección de la API.
* `edu.cecade.asistente.model.DatosClima.java`: Es una clase molde simple (modelo) para ordenar la información que regresa la API del clima.
* `edu.cecade.asistente.service.*`: Subcarpeta con las clases que resuelven las tareas pesadas (`Calculadora.java`, `ServicioClima.java`, `GeneradorChistes.java` y `ReproductorMusica.java`).

---

## Cómo compilar y correr el programa

Para ejecutar el proyecto desde la terminal del sistema operativo, hay que abrir la consola dentro de la carpeta `src/` y escribir los siguientes comandos:

### 1. Compilación:
Este comando compila todos los archivos `.java` al mismo tiempo y genera sus respectivos archivos `.class` respetando el orden de los paquetes:

```bash
javac -d . edu\cecade\asistente\Main.java edu\cecade\asistente\app\*.java edu\cecade\asistente\config\*.java edu\cecade\asistente\model\*.java edu\cecade\asistente\service\*.java
2. Ejecución:
Una vez compilado, se levanta la aplicación llamando a la clase Main con su nombre de paquete completo:

Bash
java edu.cecade.asistente.Main
🛠️ Solución de problemas comunes (Guía por si da error)
Si al intentar compilar te aparece el mensaje de error:

error: file not found: edu\cecade\asistente\Main.java

Significa que tu terminal se abrió en la carpeta general del usuario (ej. C:\Users\Carlos Quiñonez>) y no dentro de la carpeta del proyecto. Para solucionarlo, haz cualquiera de estos dos métodos:

Método A (Por comandos en consola):
Debes usar el comando cd para ingresar secuencialmente a tu proyecto hasta la carpeta src. El flujo correcto en tu pantalla debe verse exactamente así:

DOS
(c) Microsoft Corporation. Todos los derechos reservados.

C:\Users\Carlos Quiñonez>cd IdeaProjects\open-house-programacion\src

C:\Users\Carlos Quiñonez\IdeaProjects\open-house-programacion\src>javac -d . edu\cecade\asistente\Main.java edu\cecade\asistente\app\*.java edu\cecade\asistente\config\*.java edu\cecade\asistente\model\*.java edu\cecade\asistente\service\*.java
Una vez que la ruta de la izquierda cambie y muestre ...\open-house-programacion\src>, el comando javac se ejecutará con éxito y podrás lanzar el asistente usando java edu.cecade.asistente.Main.

Método B (Visual desde el explorador de archivos):
Abre el explorador de archivos de Windows y navega manualmente hasta la carpeta src (IdeaProjects -> open-house-programacion -> src).

Haz clic izquierdo en un espacio vacío de la barra de direcciones de arriba (donde aparece la ruta de carpetas). Todo el texto se seleccionará en azul.

Borra esa ruta, escribe la palabra cmd y presiona la tecla Enter.

Se abrirá una terminal negra nueva configurada automáticamente en el lugar correcto, lista para compilar de inmediato.

Requisitos del sistema
Tener instalado el JDK 21.

Conexión a internet activa (necesaria para que funcione el módulo del clima y la apertura de YouTube).
