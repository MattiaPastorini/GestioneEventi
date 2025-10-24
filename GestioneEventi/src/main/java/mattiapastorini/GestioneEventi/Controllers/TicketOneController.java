package mattiapastorini.GestioneEventi.Controllers;

import mattiapastorini.GestioneEventi.Entities.*;
import mattiapastorini.GestioneEventi.Services.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ticket")
public class TicketOneController {
    @Autowired
    private TicketOneService ticketOneService;

    @PostMapping("/prenota/{eventoId}")
    @PreAuthorize("hasAuthority('UTENTE_NORMALE')")
    public TicketOne prenota(@PathVariable Long eventoId, @AuthenticationPrincipal Utente utente) {
        return ticketOneService.prenotaEvento(eventoId, utente);
    }

    @GetMapping("/mie-prenotazioni")
    @PreAuthorize("hasAuthority('UTENTE_NORMALE')")
    public List<TicketOne> prenotazioniUtente(@AuthenticationPrincipal Utente utente) {
        return ticketOneService.listaPrenotazioni(utente);
    }

    @DeleteMapping("/annulla/{ticketId}")
    @PreAuthorize("hasAuthority('UTENTE_NORMALE')")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void annullaPrenotazione(@PathVariable Long ticketId, @AuthenticationPrincipal Utente utente) {
        ticketOneService.annullaPrenotazione(ticketId, utente);
    }
}


