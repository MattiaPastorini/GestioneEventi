package mattiapastorini.GestioneEventi.Entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import mattiapastorini.GestioneEventi.Enum.TipoUtente;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "Utenti")
@Getter
@Setter
@ToString
public class Utente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, name = "Username")
    private String username;
    @Column(nullable = false, name = "Email")
    private String email;
    @Column(nullable = false, name = "Password")
    private String password;

    @JoinColumn(name = "Tipo Utente")
    @Enumerated(EnumType.STRING)
    private TipoUtente tipoUtente;

    public Utente() {
    }

    public Utente(Long id, String username, String email, String password, TipoUtente tipoUtente) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.password = password;
        this.tipoUtente = tipoUtente;
    }


    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority(this.tipoUtente.name()));
    }

}