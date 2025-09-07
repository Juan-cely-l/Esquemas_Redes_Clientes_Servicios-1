package edu.eci.arsw.Esquemas.Redes.Clientes.Servicios;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.net.MalformedURLException;
import java.util.Scanner;

@SpringBootApplication
public class BrowserApplication {

	public static void main(String[] args) throws MalformedURLException {
		Scanner scanner=new Scanner(System.in);

		System.out.println("Ingrese la URL que desea visitar: ");

		String url=scanner.nextLine();
		System.out.println("Conectando a:"+url);

		SpringApplication.run(BrowserApplication.class, args);

		URLReader pagina=new URLReader(url);

		URLWriter writer=new URLWriter();
		writer.writeToHTMLFile(pagina,"archivo2.html");
	}

}
