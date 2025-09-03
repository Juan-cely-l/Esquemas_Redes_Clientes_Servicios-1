package edu.eci.arsw.Esquemas.Redes.Clientes.Servicios;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.net.MalformedURLException;


public class URLWriter {

    public void writeToHTMLFile(URLReader reader, String filePath) throws MalformedURLException {

        PrintStream originalOut = System.out;

        try {

            FileOutputStream fileOutputStream = new FileOutputStream(filePath);
            PrintStream fileOut = new PrintStream(fileOutputStream);

            System.setOut(fileOut);

            reader.read();

            fileOut.close();

            System.setOut(originalOut);
            System.out.println("Contenido HTML guardado exitosamente en: " + filePath);

        } catch (IOException e) {
            System.setOut(originalOut);
            System.err.println("Error al guardar el archivo: " + e.getMessage());
        }
    }
}