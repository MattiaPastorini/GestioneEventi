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
public class TicketOneService {

    @Autowired
    private TicketOneRepository ticketRepository;

    @Autowired
    private EventoRepository eventoRepository;

    public TicketOne prenotaEvento(Long eventoId, Utente utente) {
        Evento evento = eventoRepository.findById(eventoId)
                .orElseThrow(() -> new NotFoundException("Evento non trovato con ID: " + eventoId));

        if (evento.getPostiDisponibili() <= 0) {
            throw new BadRequestException("Posti esauriti per l'evento: " + evento.getTitolo());
        }

        // Decrementa posti disponibili
        evento.setPostiDisponibili(evento.getPostiDisponibili() - 1);
        eventoRepository.save(evento);

        // Crea ticket
        TicketOne ticket = new TicketOne();
        ticket.setUtente(utente);
        ticket.setEvento(evento);

        TicketOne salvato = ticketRepository.save(ticket);
        log.info("Prenotazione effettuata: Ticket ID {}", salvato.getId());
        return salvato;
    }

    public List<TicketOne> listaPrenotazioni(Utente utente) {
        return ticketRepository.findByUtente(utente);
    }

    public void annullaPrenotazione(Long ticketId, Utente utente) {
        TicketOne ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new NotFoundException("Ticket non trovato con ID: " + ticketId));

        if (!ticket.getUtente().getId().equals(utente.getId())) {
            throw new UnauthorizedException("Non puoi annullare una prenotazione che non ti appartiene");
        }

        // Ripristina posto disponibile
        Evento evento = ticket.getEvento();
        evento.setPostiDisponibili(evento.getPostiDisponibili() + 1);
        eventoRepository.save(evento);

        ticketRepository.delete(ticket);
        log.info("Prenotazione annullata: Ticket ID {}", ticketId);
    }
}