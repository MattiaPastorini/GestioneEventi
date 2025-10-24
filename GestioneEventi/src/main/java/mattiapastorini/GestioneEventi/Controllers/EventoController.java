package mattiapastorini.GestioneEventi.Controllers;

import mattiapastorini.GestioneEventi.Entities.*;
import mattiapastorini.GestioneEventi.Payload.*;
import mattiapastorini.GestioneEventi.Services.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/eventi")
public class EventoController {

    @Autowired
    private EventoService eventoService;

    @PostMapping
    @PreAuthorize("hasAuthority('ORGANIZZATORE_DI_EVENTI')")
    public Evento creaEvento(@AuthenticationPrincipal Utente organizzatore, @RequestBody EventoDTO payload) {
        return eventoService.createEvento(payload, organizzatore);
    }

    @GetMapping
    public List<Evento> listaEventiDisponibili() {
        return eventoService.listaEventiDisponibili();
    }

    @GetMapping("/{id}")
    public Evento dettaglioEvento(@PathVariable Long id) {
        return eventoService.findById(id);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ORGANIZZATORE_DI_EVENTI')")
    public Evento findByIdAndUpdate(@PathVariable Long id, @AuthenticationPrincipal Utente organizzatore, @RequestBody EventoDTO payload) {
        return eventoService.findByIdAndUpdate(id, payload, organizzatore);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ORGANIZZATORE_DI_EVENTI')")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void findByIdAndDelete(@PathVariable Long id, @AuthenticationPrincipal Utente organizzatore) {
        eventoService.findByIdAndDelete(id, organizzatore);
    }
}
