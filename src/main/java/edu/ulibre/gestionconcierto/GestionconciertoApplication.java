package edu.ulibre.gestionconcierto;

import edu.ulibre.gestionconcierto.entidades.Concierto;
import edu.ulibre.gestionconcierto.servicios.ServicioConcierto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class GestionconciertoApplication {
    @Autowired
     ServicioConcierto servicioConcierto;

    public static void main(String[] args) {

        SpringApplication.run(GestionconciertoApplication.class, args);
    }
    @Bean
    public CommandLineRunner commandLineRunner(ApplicationContext ctx) {
        return args -> {

            System.out.println("Iniciando ");
            Concierto concierto = new Concierto();
            concierto.setEvento(1);
            concierto.setNombre("Aleja G");
            concierto.setId(10L);
            Concierto conciertocreado =  servicioConcierto.crear(concierto);
            System.out.println(conciertocreado);

        };
    }
}
