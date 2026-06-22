# 🌲 Llanquihue Tour App B

¡Hola! 👋 Este es el proyecto práctico para la **Semana 5** de la asignatura Desarrollo Orientado a Objetos I.

Básicamente, es una aplicación en Java construida con **Maven** que le hace la vida más fácil a la agencia "Llanquihue Tour". Pasamos de tener registros manuales a un sistema automático que carga información, la valida y permite hacer búsquedas al instante.

---

## 💡 ¿De qué trata el proyecto? (Descripción)

La idea principal es gestionar los tours que ofrece la agencia en el sur de Chile. En lugar de meter los datos a mano en el código, el programa va y lee un archivo externo (`tours.csv`) que funciona como nuestra base de datos. Toma esa información de texto, la transforma en objetos de Java y la guarda en una lista dinámica (`ArrayList`) para que podamos filtrarla rápidamente por destino.

---

## 🧩 Estructura y Clases (Los "Moldes")

Para que todo esté ordenadito y modular, el código está separado en tres paquetes principales:

### 1. El Modelo (`com.llanquihuetour.model`)
Aquí están las piezas del rompecabezas. Usamos el concepto de **Composición** para armar la estructura lógica:
* **`Guia`**: Guarda los datos del profesional a cargo (nombre, especialidad, etc.).
* **`Proveedor`**: Representa a la empresa externa que da el servicio (transporte, comida, etc.). Tiene validaciones para que no queden campos en blanco.
* **`Tour`**: ¡Esta es la clase principal! Un Tour no existe por sí solo, **se compone** de un `Guia` y un `Proveedor`, además de tener su propio destino y precio.

### 2. El Servicio (`com.llanquihuetour.service`)
* **`GestorDatos`**: Es el motor del programa. Se encarga de ir a buscar el archivo `.csv`, leerlo línea por línea sin que se caiga el sistema (usando `try-catch`) y guardar todos los tours en memoria para poder buscarlos después.

### 3. La Aplicación (`com.llanquihuetour.app`)
* **`Main`**: El punto de partida. Aquí es donde le damos "Play" a la aplicación para que muestre los datos y las búsquedas automáticas en la consola.

---

## 🚀 ¿Cómo hacer funcionar esto? (Instrucciones)

Si quieres probar el código en tu propio computador, solo sigue estos pasitos:

1.  **Clona o descarga** este repositorio en tu equipo.
2.  Abre la carpeta del proyecto usando **IntelliJ IDEA** (se reconocerá automáticamente como un proyecto Maven).
3.  Asegúrate de tener un JDK instalado (versión 17 en adelante está súper bien).
4.  En el panel izquierdo, busca la ruta: `src/main/java/com/llanquihuetour/app/Main.java`.
5.  Haz clic derecho en cualquier parte del código de `Main` y presiona **Run 'Main.main()'** (o dale al clásico botoncito verde de Play en la esquina superior derecha).
6.  ¡Listo! Verás en la consola cómo se cargan los tours y se ejecutan los filtros de búsqueda.