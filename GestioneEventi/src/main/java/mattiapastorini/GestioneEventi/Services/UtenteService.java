package mattiapastorini.GestioneEventi.Services;

import lombok.extern.slf4j.Slf4j;

import mattiapastorini.GestioneEventi.Entities.*;
import mattiapastorini.GestioneEventi.Exceptions.*;
import mattiapastorini.GestioneEventi.Payload.*;
import mattiapastorini.GestioneEventi.Repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class UtenteService {

    @Autowired
    private UtenteRepository utenteRepository;

    public Utente registra(UtenteDTO payload) {
        utenteRepository.findByUsername(payload.username()).ifPresent(u -> {
            throw new BadRequestException("Lo username " + u.getUsername() + " è già in uso!");
        });

        Utente nuovoUtente = new Utente();
        nuovoUtente.setUsername(payload.username());
        nuovoUtente.setPassword(payload.password());
        nuovoUtente.setTipoUtente(payload.tipoUtente());

        Utente save = utenteRepository.save(nuovoUtente);
        log.info("Utente registrato con ID: {}", save.getId());

        return save;
    }

    public Utente findById(Long id) {
        return utenteRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Utente non trovato con ID: " + id));
    }

    public Utente findByIdAndUpdate(Long id, UtenteDTO payload) {
        Utente found = this.findById(id);

        if (!found.getUsername().equals(payload.username())) {
            utenteRepository.findByUsername(payload.username()).ifPresent(u -> {
                throw new BadRequestException("Lo username " + u.getUsername() + " è già in uso!");
            });
        }

        found.setUsername(payload.username());
        found.setPassword(payload.password());
        found.setTipoUtente(payload.tipoUtente());

        Utente aggiornato = utenteRepository.save(found);
        log.info("Utente aggiornato con ID: {}", aggiornato.getId());

        return aggiornato;
    }

    public void findByIdAndDelete(Long id) {
        Utente utente = findById(id);
        utenteRepository.delete(utente);
        log.info("Utente eliminato con ID: {}", id);
    }

    public Utente findByUsername(String username) {
        return utenteRepository.findByUsername(username)
                .orElseThrow(() -> new NotFoundException("Utente non trovato con username: " + username));
    }
}

