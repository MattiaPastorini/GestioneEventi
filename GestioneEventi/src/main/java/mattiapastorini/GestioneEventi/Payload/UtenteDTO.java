package mattiapastorini.GestioneEventi.Payload;

import mattiapastorini.GestioneEventi.Enum.TipoUtente;

public record UtenteDTO(String username, String email, String password, TipoUtente tipoUtente) {
}
