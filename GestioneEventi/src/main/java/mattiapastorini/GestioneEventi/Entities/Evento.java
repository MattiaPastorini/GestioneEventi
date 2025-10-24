package mattiapastorini.GestioneEventi.Entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "Eventi")
@Getter
@Setter
@ToString
public class Evento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, name = "Titolo")
    private String titolo;
    @Column(nullable = false, name = "Descrizione Evento")
    private String descrizione;
    @Column(nullable = false, name = "Data Evento")
    private LocalDate data;
    @Column(nullable = false, name = "Luogo Evento")
    private String luogo;
    @Column(nullable = false, name = "Posti Disponibili")
    private int postiDisponibili;

    @ManyToOne
    private Utente organizzatore;

    public Evento() {
    }

    public Evento(Long id, String titolo, String descrizione, LocalDate data, String luogo, int postiDisponibili) {
        this.id = id;
        this.titolo = titolo;
        this.descrizione = descrizione;
        this.data = data;
        this.luogo = luogo;
        this.postiDisponibili = postiDisponibili;
    }
}
