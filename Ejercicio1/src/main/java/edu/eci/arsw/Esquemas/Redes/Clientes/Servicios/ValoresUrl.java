package edu.eci.arsw.Esquemas.Redes.Clientes.Servicios;

import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.IOException;
import java.net.URL;

@SpringBootApplication
public class ValoresUrl {
    public static void main(String[] args) throws IOException {

        URL url = new URL("https://githb.com/Juan-cely-l/Lab02ARSW/tree/main/parte1/src/main/java/edu/eci/arsw/threads");
        UrlValida(url);
    }

    static void UrlValida(URL url) {
        try {
            url.openStream().close();

            System.out.println(url.getProtocol());
            System.out.println(url.getAuthority());
            System.out.println(url.getHost());
            System.out.println(url.getPort());
            System.out.println(url.getPath());
            System.out.println(url.getFile());
            System.out.println(url.getRef());

        } catch (IOException e) {
            System.err.println("URL invalida" +url);
        }

    }






}