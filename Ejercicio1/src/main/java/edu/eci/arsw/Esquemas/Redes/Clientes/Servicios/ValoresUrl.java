package edu.eci.arsw.Esquemas.Redes.Clientes.Servicios;

import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.IOException;
import java.net.URL;
import java.util.Scanner;

@SpringBootApplication
public class ValoresUrl {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese la URL que desea visitar: ");
        String link=scanner.nextLine();
        System.out.println("Conectando a:"+link);
        URL url = new URL(link);
        UrlValida(url);
    }

    static void UrlValida(URL url) {
        try {
            url.openStream().close();

            System.out.println("Protocolo:"+url.getProtocol());
            System.out.println("Autoridad:"+url.getAuthority());
            System.out.println("Host:"+url.getHost());
            System.out.println("Puerto:"+url.getPort());
            System.out.println("Path:"+url.getPath());
            System.out.println("Documento:"+url.getFile());
            System.out.println("Referencia:"+url.getRef());

        } catch (IOException e) {
            System.err.println("URL invalida" +url);
        }

    }






}