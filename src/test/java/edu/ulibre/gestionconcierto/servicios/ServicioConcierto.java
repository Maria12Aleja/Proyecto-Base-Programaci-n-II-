package edu.ulibre.gestionconcierto.servicios;

import edu.ulibre.gestionconcierto.entidades.Concierto;
import edu.ulibre.gestionconcierto.repositorios.RepositorioConcierto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ServicioConcierto {
    @Autowired
    RepositorioConcierto repositorioConcierto;

    public Concierto crear(Concierto concierto){
        return this.repositorioConcierto.save(concierto);
    }
}
