package mattiapastorini.GestioneEventi.Services;

import lombok.extern.slf4j.Slf4j;

import mattiapastorini.GestioneEventi.Entities.*;
import mattiapastorini.GestioneEventi.Exceptions.*;
import mattiapastorini.GestioneEventi.Payload.*;
import mattiapastorini.GestioneEventi.Repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class EventoService {

    @Autowired
    private EventoRepository eventoRepository;

    public Evento createEvento(EventoDTO payload, Utente organizzatore) {
        Evento nuovoEvento = new Evento();
        nuovoEvento.setTitolo(payload.titolo());
        nuovoEvento.setDescrizione(payload.descrizione());
        nuovoEvento.setData(payload.data());
        nuovoEvento.setLuogo(payload.luogo());
        nuovoEvento.setPostiDisponibili(payload.postiDisponibili());
        nuovoEvento.setOrganizzatore(organizzatore);

        Evento save = eventoRepository.save(nuovoEvento);
        log.info("Evento creato con ID: {}", save.getId());
        return save;
    }

    public List<Evento> listaEventiDisponibili() {
        return eventoRepository.findByPostiDisponibili(0);
    }

    public Evento findById(Long id) {
        return eventoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Evento non trovato con ID: " + id));
    }

    public Evento findByIdAndUpdate(Long id, EventoDTO payload, Utente organizzatore) {
        Evento found = this.findById(id);

        if (!found.getOrganizzatore().getId().equals(organizzatore.getId())) {
            throw new UnauthorizedException("Non sei l'organizzatore di questo evento");
        }

        if (found.getPostiDisponibili() <= 0) {
            throw new BadRequestException("L'evento non è modificabile: posti esauriti");
        }

        found.setTitolo(payload.titolo());
        found.setDescrizione(payload.descrizione());
        found.setData(payload.data());
        found.setLuogo(payload.luogo());
        found.setPostiDisponibili(payload.postiDisponibili());

        Evento update = eventoRepository.save(found);
        log.info("Evento aggiornato con ID: {}", update.getId());
        return update;
    }

    public void findByIdAndDelete(Long id, Utente organizzatore) {
        Evento found = this.findById(id);

        if (!found.getOrganizzatore().getId().equals(organizzatore.getId())) {
            throw new UnauthorizedException("Non sei l'organizzatore di questo evento");
        }

        if (found.getPostiDisponibili() <= 0) {
            throw new BadRequestException("L'evento non è eliminabile: posti esauriti");
        }

        eventoRepository.delete(found);
        log.info("Evento eliminato con ID: {}", id);
    }
}