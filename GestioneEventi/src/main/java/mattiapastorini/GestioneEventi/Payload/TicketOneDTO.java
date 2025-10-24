package mattiapastorini.GestioneEventi.Payload;

import java.time.LocalDate;

public record TicketOneDTO(Long id, Long eventoId, String titoloEvento, LocalDate dataEvento, String luogoEvento) {
}
