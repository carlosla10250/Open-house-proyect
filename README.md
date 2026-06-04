# Proyecto: Asistente Virtual en Consola (Java 21)

Este es un proyecto escolar de un asistente virtual interactivo que corre directamente en la terminal. El objetivo principal es aplicar conceptos de programación modular en Java 21, consumo de APIs mediante HTTP, manejo de errores y salida por voz para que el asistente pueda responder tanto por texto como por audio.

## Funcionalidades implementadas

1. **Saludo y menú interactivo:** Al iniciar da la bienvenida y muestra un menú que se repite en bucle hasta que el usuario elige explícitamente la opción de salir.
2. **Entrada flexible:** El menú entiende tanto el número de la opción, por ejemplo `2`, como palabras clave en texto, por ejemplo `clima`, ignorando mayúsculas y espacios innecesarios.
3. **Calculadora con historial:** Permite ingresar varios números uno tras otro guardándolos en un `ArrayList`. Realiza la operación de forma secuencial y valida la división entre cero.
4. **Consulta de clima:** Conecta a internet usando `curl.exe` para traer el clima actual de Escuintla, Guatemala, a través del servicio gratuito `wttr.in`. No requiere tokens ni configuraciones complejas.
5. **Resumen climático por voz:** El reporte completo se muestra en consola, pero el TTS lee únicamente la temperatura actual, sensación térmica y probabilidad de lluvia.
6. **Chistes de programación:** Devuelve chistes aleatorios usando la clase `Random`. Incluye control para evitar repetir el mismo chiste dos veces seguidas.
7. **Búsqueda de música:** Pide el nombre de una canción, procesa el texto para que sea una URL válida con `URLEncoder` y abre automáticamente el navegador web con resultados de YouTube.
8. **Text-to-Speech (TTS):** Las respuestas del asistente se leen en voz alta usando el sintetizador de voz de Windows mediante PowerShell y `System.Speech`.
9. **Control de excepciones:** El programa usa bloques `try-catch` para capturar errores típicos, como entradas inválidas, fallas de internet o problemas al abrir el navegador.

## Estructura de carpetas y paquetes

El código se organizó dividiendo las responsabilidades en paquetes dentro de la carpeta `src`:

* `edu.cecade.asistente.Main.java`: Archivo principal que arranca el programa.
* `edu.cecade.asistente.app.AsistenteVirtual.java`: Contiene la lógica del menú, los bucles, la lectura de datos y la conexión con el TTS.
* `edu.cecade.asistente.config.Configuracion.java`: Guarda direcciones fijas como las URLs de clima.
* `edu.cecade.asistente.model.DatosClima.java`: Clase modelo para ordenar datos climáticos si se requiere extender el proyecto.
* `edu.cecade.asistente.service.Calculadora.java`: Resuelve las operaciones aritméticas.
* `edu.cecade.asistente.service.ServicioClima.java`: Consulta `wttr.in` y prepara el resumen climático para voz.
* `edu.cecade.asistente.service.GeneradorChistes.java`: Administra los chistes aleatorios.
* `edu.cecade.asistente.service.ReproductorMusica.java`: Abre búsquedas de YouTube en el navegador.
* `edu.cecade.asistente.service.SintetizadorVoz.java`: Reproduce las respuestas del asistente usando TTS en Windows.

## Cómo compilar y correr el programa

Para ejecutar el proyecto desde la terminal, abre la consola dentro de la carpeta `src/` y escribe los siguientes comandos.

### 1. Compilación

```bash
javac -d . edu\cecade\asistente\Main.java edu\cecade\asistente\app\*.java edu\cecade\asistente\config\*.java edu\cecade\asistente\model\*.java edu\cecade\asistente\service\*.java
```

### 2. Ejecución

```bash
java edu.cecade.asistente.Main
```

## Requisitos del sistema

* Tener instalado el JDK 21.
* Usar Windows para que funcione el TTS actual, porque `SintetizadorVoz` usa `powershell.exe` y `System.Speech`.
* Tener PowerShell disponible en el sistema.
* Tener conexión a internet para el módulo de clima y para abrir YouTube.
* Tener instalada al menos una voz en español en Windows para que las respuestas se escuchen en español.

## Cómo instalar una voz en español para TTS en Windows

El programa intenta seleccionar una voz en español en este orden: `es-GT`, `es-MX`, `es-ES` y `es-US`. Si Windows no tiene ninguna voz compatible instalada, puede usar una voz predeterminada en otro idioma.

### Método recomendado desde Configuración

1. Abre **Configuración** de Windows.
2. Entra a **Hora e idioma**.
3. Entra a **Idioma y región**.
4. Agrega un idioma español, por ejemplo **Español (México)** o **Español (España)**.
5. Al agregarlo, entra en sus opciones y asegúrate de instalar el componente de **Voz** o **Speech** si aparece disponible.
6. Luego entra a **Accesibilidad**.
7. Abre **Narrador** o **Voz** según tu versión de Windows.
8. Verifica que exista una voz en español disponible.
9. Cierra y vuelve a abrir la terminal antes de ejecutar el asistente.

### Verificar voces instaladas con PowerShell

Puedes revisar qué voces reconoce `System.Speech` con este comando:

```powershell
Add-Type -AssemblyName System.Speech
$s = New-Object System.Speech.Synthesis.SpeechSynthesizer
$s.GetInstalledVoices() | ForEach-Object { $_.VoiceInfo.Name + " - " + $_.VoiceInfo.Culture.Name }
$s.Dispose()
```

Si el resultado muestra una cultura que empieza con `es-`, por ejemplo `es-MX` o `es-ES`, el asistente debería poder usarla.

## Solución de problemas comunes

### Error: `file not found: edu\cecade\asistente\Main.java`

Este error significa que la terminal no está ubicada dentro de la carpeta `src/`. Entra primero a la carpeta del proyecto y luego a `src`.

Ejemplo:

```cmd
cd "C:\Users\Pablo\OneDrive\Documentos\CECADE\OpenHouse 2026\Open-house-proyect\src"
javac -d . edu\cecade\asistente\Main.java edu\cecade\asistente\app\*.java edu\cecade\asistente\config\*.java edu\cecade\asistente\model\*.java edu\cecade\asistente\service\*.java
java edu.cecade.asistente.Main
```

### El asistente no habla

* Confirma que estás ejecutando el programa en Windows.
* Confirma que PowerShell funciona desde la terminal.
* Verifica que haya una voz instalada con el comando de PowerShell mostrado arriba.
* Revisa que el volumen del sistema no esté silenciado.
* Si no hay voz en español instalada, instala un paquete de idioma español desde Configuración de Windows.

### El asistente habla en inglés u otro idioma

Esto normalmente significa que Windows no tiene una voz `es-*` instalada para `System.Speech`. Instala una voz en español desde Configuración de Windows y vuelve a abrir la terminal.

### El clima no carga

* Verifica la conexión a internet.
* Confirma que `curl.exe` está disponible ejecutando `curl.exe --version`.
* Intenta de nuevo más tarde si `wttr.in` no responde.
