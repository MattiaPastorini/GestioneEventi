package mattiapastorini.GestioneEventi.Controllers;

import mattiapastorini.GestioneEventi.Entities.*;
import mattiapastorini.GestioneEventi.Payload.*;
import mattiapastorini.GestioneEventi.Services.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/utenti")
public class UtenteController {
    @Autowired
    private UtenteService utenteService;

    @PostMapping("/register")
    public Utente registraUtente(@RequestBody UtenteDTO payload) {
        return utenteService.registra(payload);
    }

    @GetMapping("/profilo")
    public Utente profilo(@AuthenticationPrincipal Utente utenteAutenticato) {
        return utenteAutenticato;
    }

    @PutMapping("/profilo")
    public Utente findByIdAndUpdate(@AuthenticationPrincipal Utente utenteAutenticato, @RequestBody UtenteDTO payload) {
        return utenteService.findByIdAndUpdate(utenteAutenticato.getId(), payload);
    }

    @DeleteMapping("/profilo")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void findByIdAndDelete(@AuthenticationPrincipal Utente utenteAutenticato) {
        utenteService.findByIdAndDelete(utenteAutenticato.getId());
    }

}
