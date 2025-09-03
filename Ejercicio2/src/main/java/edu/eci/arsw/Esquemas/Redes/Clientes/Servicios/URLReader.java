package edu.eci.arsw.Esquemas.Redes.Clientes.Servicios;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URL;

public class URLReader {
    private String url;

    public URLReader(String url) {
        this.url = url;
    }

    public void read() throws MalformedURLException {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(new URL(this.url).openStream()))) {
            String inputLine=null;
            while ((inputLine=reader.readLine())!=null) {
                System.out.println(inputLine);
            }

        }catch (IOException e){
            System.err.println(e);
        }
    }
}