package mattiapastorini.GestioneEventi.Entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.UUID;

@Entity
@Table(name = "TicketOne")
@Getter
@Setter
@ToString
public class TicketOne {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Utente utente;

    @ManyToOne
    private Evento evento;

    public TicketOne() {
    }

    public TicketOne(Long id, Utente utente, Evento evento) {
        this.id = id;
        this.utente = utente;
        this.evento = evento;
    }
}
