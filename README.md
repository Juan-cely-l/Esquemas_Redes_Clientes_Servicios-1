# Esquemas de Redes, Clientes y Servicios

Un proyecto educativo para comprender los fundamentos de conexiones de red en Java, manipulación de URLs y desarrollo de aplicaciones tipo browser.

## Índice

- [Descripción General](#descripción-general)
- [Estructura de Carpetas](#estructura-de-carpetas)
- [Ejercicios](#ejercicios)
    - [Ejercicio 1: Análisis de URL](#ejercicio-1-análisis-de-url)
    - [Ejercicio 2: Aplicación Browser](#ejercicio-2-aplicación-browser)
- [Código Fuente](#código-fuente)
- [Requisitos Previos](#requisitos-previos)
- [Compilación y Ejecución](#compilación-y-ejecución)
- [Notas Técnicas](#notas-técnicas)
- [Licencia](#licencia)

## Descripción General

Este repositorio contiene ejercicios prácticos para el aprendizaje de conceptos fundamentales de redes en Java. El proyecto se enfoca en la manipulación de URLs, conexión a servidores web, lectura de contenido HTML y desarrollo de aplicaciones cliente que interactúan con servicios web. Los ejercicios están diseñados para proporcionar una comprensión práctica de los mecanismos de red en aplicaciones Java.

## Estructura de Carpetas

```
C:.
├───.idea
├───Ejercicio1
│   ├───src
│   │   ├───main
│   │   │   ├───java
│   │   │   │   └───edu
│   │   │   │       └───eci
│   │   │   │           └───arsw
│   │   │   │               └───Esquemas
│   │   │   │                   └───Redes
│   │   │   │                       └───Clientes
│   │   │   │                           └───Servicios
│   │   └───resources
│   └───test
│       └───java
│           └───edu
│               └───eci
│                   └───arsw
│                       └───Esquemas
│                           └───Redes
│                               └───Clientes
│                                   └───Servicios
└───Ejercicio2
    ├───src
    │   ├───main
    │   │   ├───java
    │   │   │   └───edu
    │   │   │       └───eci
    │   │   │           └───arsw
    │   │   │               └───Esquemas
    │   │   │                   └───Redes
    │   │   │                       └───Clientes
    │   │   │                           └───Servicios
    │   └───resources
    │   └───test
    │       └───java
    │           └───edu
    │               └───eci
    │                   └───arsw
    │                       └───Esquemas
    │                           └───Redes
    │                               └───Clientes
    │                                   └───Servicios
```

## Ejercicios

### Ejercicio 1: Análisis de URL

Este ejercicio se centra en el uso de la clase `URL` de Java para extraer los diferentes componentes de una dirección web. La aplicación crea un objeto URL e imprime los datos obtenidos a través de métodos como `getProtocol()`, `getAuthority()`, `getHost()`, `getPort()`, `getPath()`, `getFile()` y `getRef()`.

#### Objetivos:
- Comprender la estructura de una URL
- Familiarizarse con los métodos de la clase URL de Java
- Aprender a extraer componentes específicos de una URL

### Ejercicio 2: Aplicación Browser

Este ejercicio desarrolla una aplicación tipo browser que permite al usuario ingresar una URL, leer su contenido HTML y guardarlo en un archivo local. La aplicación utiliza clases para la lectura de URLs (`URLReader`), escritura en archivos (`URLWriter`) y una interfaz de usuario simple (`BrowserApplication`).

#### Objetivos:
- Implementar la conexión a servidores web desde Java
- Leer contenido HTML desde una URL
- Guardar el contenido en un archivo local
- Desarrollar una interfaz básica de navegador web

## Código Fuente

### Clase ValoresUrl (Ejercicio 1)

```java
package edu.eci.arsw.Esquemas.Redes.Clientes.Servicios;

import java.net.URL;
import java.net.MalformedURLException;

/**
 * Clase para analizar componentes de una URL
 */
public class ValoresUrl {
    
    public static void main(String[] args) {
        try {
            // Creación del objeto URL
            URL siteURL = new URL("https://github.com/Juan-cely-l/Esquemas_Redes_Clientes_Servicios-1");
            
            // Extracción y visualización de componentes
            System.out.println("Protocol: " + siteURL.getProtocol());
            System.out.println("Authority: " + siteURL.getAuthority());
            System.out.println("Host: " + siteURL.getHost());
            System.out.println("Port: " + siteURL.getPort());
            System.out.println("Path: " + siteURL.getPath());
            System.out.println("File: " + siteURL.getFile());
            System.out.println("Ref: " + siteURL.getRef());
            
        } catch (MalformedURLException e) {
            System.out.println("URL inválida: " + e.getMessage());
        }
    }
}
```

### Clase URLReader (Ejercicio 2)

```java
package edu.eci.arsw.Esquemas.Redes.Clientes.Servicios;

import java.net.*;
import java.io.*;
import java.util.Scanner;

/**
 * Clase para leer contenido desde una URL
 */
public class URLReader {

    /**
     * Lee el contenido de una URL y lo devuelve como un String
     * @param url URL a leer
     * @return Contenido de la URL como String
     * @throws IOException si ocurre un error de lectura
     */
    public static String readURL(URL url) throws IOException {
        StringBuilder content = new StringBuilder();
        
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(url.openStream()))) {
            String inputLine;
            while ((inputLine = reader.readLine()) != null) {
                content.append(inputLine).append("\n");
            }
        }
        
        return content.toString();
    }
}
```

### Clase URLWriter (Ejercicio 2)

```java
package edu.eci.arsw.Esquemas.Redes.Clientes.Servicios;

import java.io.*;

/**
 * Clase para escribir contenido en un archivo
 */
public class URLWriter {

    /**
     * Guarda el contenido en un archivo HTML
     * @param content Contenido a guardar
     * @param fileName Nombre del archivo
     * @throws IOException si ocurre un error de escritura
     */
    public static void saveToFile(String content, String fileName) throws IOException {
        File file = new File(fileName);
        try (FileWriter writer = new FileWriter(file)) {
            writer.write(content);
        }
        System.out.println("Archivo guardado como: " + file.getAbsolutePath());
    }
}
```

### Clase BrowserApplication (Ejercicio 2)

```java
package edu.eci.arsw.Esquemas.Redes.Clientes.Servicios;

import java.net.*;
import java.io.*;
import java.util.Scanner;

/**
 * Aplicación tipo browser simple
 */
public class BrowserApplication {

    public static void main(String[] args) {
        try {
            Scanner scanner = new Scanner(System.in);
            
            System.out.print("Ingrese la URL que desea visitar: ");
            String urlString = scanner.nextLine();
            
            // Si el usuario no proporciona un protocolo, añade http://
            if (!urlString.startsWith("http://") && !urlString.startsWith("https://")) {
                urlString = "http://" + urlString;
            }
            
            URL url = new URL(urlString);
            System.out.println("Conectando a: " + url);
            
            // Lee el contenido de la URL
            String content = URLReader.readURL(url);
            
            // Genera nombre de archivo a partir del host
            String fileName = url.getHost().replace(".", "_") + ".html";
            
            // Guarda el contenido en un archivo
            URLWriter.saveToFile(content, fileName);
            
            System.out.println("Contenido descargado y guardado con éxito.");
            
        } catch (MalformedURLException e) {
            System.err.println("URL inválida: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Error al leer/escribir datos: " + e.getMessage());
        }
    }
}
```

## Requisitos Previos

Para ejecutar este proyecto necesitarás:

- Java Development Kit (JDK) 17 o superior
- Apache Maven 3.x
- Spring Boot (aunque no es necesario para los ejercicios básicos)
- Un IDE de desarrollo como IntelliJ IDEA, Eclipse o Visual Studio Code

## Compilación y Ejecución

### Compilación con Maven

Para compilar el proyecto completo:

```bash
mvn clean package
```

### Ejecución del Ejercicio 1

```bash
cd Ejercicio1
mvn exec:java -Dexec.mainClass="edu.eci.arsw.Esquemas.Redes.Clientes.Servicios.ValoresUrl"
```

**Salida esperada:**
```
Protocol: https
Authority: github.com
Host: github.com
Port: -1
Path: /Juan-cely-l/Esquemas_Redes_Clientes_Servicios-1
File: /Juan-cely-l/Esquemas_Redes_Clientes_Servicios-1
Ref: null
```

### Ejecución del Ejercicio 2

```bash
cd Ejercicio2
mvn exec:java -Dexec.mainClass="edu.eci.arsw.Esquemas.Redes.Clientes.Servicios.BrowserApplication"
```

**Ejemplo de interacción:**
```
Ingrese la URL que desea visitar: github.com/Juan-cely-l/Esquemas_Redes_Clientes_Servicios-1
Conectando a: http://github.com/Juan-cely-l/Esquemas_Redes_Clientes_Servicios-1
Archivo guardado como: C:\path\to\project\github_com.html
Contenido descargado y guardado con éxito.
```

## Notas Técnicas

### Clase URL de Java

La clase `java.net.URL` representa una Uniform Resource Locator, proporcionando métodos para manipular URLs y acceder a los recursos que identifican:

- `getProtocol()`: Devuelve el protocolo (http, https, ftp, etc.)
- `getHost()`: Devuelve el nombre del host
- `getPort()`: Devuelve el número de puerto, o -1 si no está especificado
- `getPath()`: Devuelve la ruta de la URL
- `getFile()`: Devuelve el nombre del archivo o ruta
- `getRef()`: Devuelve el fragmento o referencia (lo que sigue al #)

### Método openStream()

El método `openStream()` de la clase URL abre una conexión al recurso referenciado por la URL y devuelve un `InputStream` para leer de esa conexión. Es la base para la comunicación cliente-servidor en aplicaciones Java:

```java
InputStream stream = url.openStream();
```

### Redirección de Salida a Archivo

Para guardar el contenido HTML en un archivo local, usamos `FileWriter` que nos permite escribir caracteres en un archivo:

```java
try (FileWriter writer = new FileWriter(fileName)) {
    writer.write(contenidoHTML);
}
```

El bloque try-with-resources garantiza que el archivo se cierre adecuadamente después de escribir el contenido.

