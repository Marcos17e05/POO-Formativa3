![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)

# 🧠 Actividad Formativa – Construyendo una Lista de Objetos desde Archivo

## 👤 Autor del proyecto

* **Nombre completo:** Marcos Alexis Escobar Avila
* **Sección:** 007A
* **Carrera:** Analista Programador Computacional

---

## 📘 Descripción general del sistema

Este proyecto corresponde a la actividad formativa de la asignatura **Desarrollo Orientado a Objetos I**. El sistema fue desarrollado para la empresa ficticia **Llanquihue Tour**, una agencia de turismo ubicada en la Región de Los Lagos.

El objetivo principal es gestionar información de tours turísticos almacenada en un archivo de texto externo.

---

## 🧱 Estructura general del proyecto

```plaintext
📁 src/
├── main/
│   ├── java/
│   │   └── com/llanquihuetour/tours/
│   │       ├── data/
│   │       │   └── GestorDatos.java
│   │       │
│   │       ├── model/
│   │       │   └── Tour.java
│   │       │
│   │       └── ui/
│   │           └── Main.java
│   │
│   └── resources/
│       └── tours.txt
```

### Descripción de las clases

#### Tour

Clase que representa un tour turístico. Contiene atributos como nombre, tipo y precio. Incluye métodos getters, setters, constructor y sobrescritura del método `toString()` para visualizar la información de forma legible.

#### GestorDatos

Clase encargada de la lectura del archivo `tours.txt`. Procesa cada línea utilizando el método `split(";")`, crea objetos de tipo `Tour` y los almacena en un `ArrayList`.

#### Main

Clase principal encargada de ejecutar el programa. Realiza la carga de datos desde el archivo, muestra todos los tours registrados y aplica filtros sobre la colección para mostrar resultados específicos.

---

## 🛠️ Tecnologías utilizadas

* Java
* Maven
* IntelliJ IDEA
* Programación Orientada a Objetos (POO)
* ArrayList
* Lectura de archivos de texto
* Manejo de colecciones
* Método `split()`
* Clase `BufferedReader`
* Recursos Maven (`resources`)

---

## ⚙️ Funcionalidades implementadas

* Lectura de datos desde un archivo `.txt`.
* Separación de datos mediante delimitador `;`.
* Creación de objetos a partir de datos externos.
* Almacenamiento de objetos en un `ArrayList`.
* Recorrido completo de la colección.
* Filtrado de tours según criterios definidos.
* Visualización de resultados mediante consola.

---

## ⚙️ Instrucciones para clonar y ejecutar el proyecto

1. Clona el repositorio desde GitHub:

```bash
git clone https://github.com/Marcos17e05/LlanquihueTourApp.git
```

2. Abre el proyecto en IntelliJ IDEA.

3. Verifica que Maven descargue correctamente las dependencias del proyecto.

4. Comprueba que el archivo `tours.txt` se encuentre dentro de la carpeta:

```plaintext
src/main/resources
```

5. Compila el proyecto.

6. Ejecuta la clase `Main.java` ubicada en el paquete `ui`.

7. Observa en consola la carga de tours, el recorrido de la colección y los resultados obtenidos mediante los filtros aplicados.

---

## 📄 Archivo de datos

El sistema utiliza un archivo llamado `tours.txt` ubicado en la carpeta `resources`, donde cada línea representa un tour utilizando el siguiente formato:

```plaintext
Lugar;Comuna;Precio
```

Ejemplo:

```plaintext
Isla Huar;Calbuco;1200
Valle del Elqui; Vicuña;3200
Laguna del Inca; Los Andes;15600
Saltos del Laja; Cabrero;3400
Capillas de Mármol; Chile Chico;12000
Isla Puluqui;Calbuco;4300
```

---

**Repositorio GitHub:** https://github.com/Marcos17e05/LlanquihueTourApp

**Fecha de entrega:** [14/06/2025]

---

© Duoc UC | Escuela de Informática y Telecomunicaciones | Desarrollo Orientado a Objetos I
