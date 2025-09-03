package edu.eci.arsw.Esquemas.Redes.Clientes.Servicios;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.net.MalformedURLException;

@SpringBootApplication
public class BrowserApplication {

	public static void main(String[] args) throws MalformedURLException {
		SpringApplication.run(BrowserApplication.class, args);
		URLReader pagina=new URLReader("https://codegym.cc/es/groups/posts/es.150.bufferedreader-y-bufferedwriter");
		pagina.read();

		URLWriter writer=new URLWriter();
		writer.writeToHTMLFile(pagina,"archivo2.html");
	}

}
