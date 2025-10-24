package mattiapastorini.GestioneEventi.Payload;

import mattiapastorini.GestioneEventi.Enum.TipoUtente;

import java.time.LocalDate;

public record EventoDTO(String titolo, String descrizione, LocalDate data, String luogo, int postiDisponibili, TipoUtente tipoUtente) {
}
