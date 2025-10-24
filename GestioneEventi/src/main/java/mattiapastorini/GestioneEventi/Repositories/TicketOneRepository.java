package mattiapastorini.GestioneEventi.Repositories;

import mattiapastorini.GestioneEventi.Entities.TicketOne;
import mattiapastorini.GestioneEventi.Entities.Utente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TicketOneRepository extends JpaRepository<TicketOne, Long> {
    List<TicketOne> findByUtente(Utente utente);

}
