package mattiapastorini.GestioneEventi.Services;

import lombok.extern.slf4j.Slf4j;
import mattiapastorini.GestioneEventi.Entities.Utente;
import mattiapastorini.GestioneEventi.Exceptions.UnauthorizedException;
import mattiapastorini.GestioneEventi.Payload.LoginDTO;
import mattiapastorini.GestioneEventi.Security.JWTTools;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class AuthService {

    @Autowired
    private UtenteService utenteService;

    @Autowired
    private JWTTools jwtTools;

    public String checkCredentialsAndGenerateToken(LoginDTO body) {
        Utente utente = utenteService.findByUsername(body.username());

        if (utente == null || !utente.getPassword().equals(body.password())) {
            throw new UnauthorizedException("Credenziali non valide");
        }

        return jwtTools.createToken(utente);
    }
}
