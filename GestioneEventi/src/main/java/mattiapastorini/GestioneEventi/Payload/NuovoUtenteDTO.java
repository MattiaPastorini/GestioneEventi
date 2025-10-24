package mattiapastorini.GestioneEventi.Payload;

import jakarta.validation.constraints.*;
import mattiapastorini.GestioneEventi.Enum.TipoUtente;

public record NuovoUtenteDTO(
        @NotBlank(message = "Cognome obbligatorio")
        @Size(min = 2, max = 30, message = "Il cognome deve avere una lunghezza compresa tra 2 e 30 caratteri")
        String username,
        @NotBlank(message = "Email obbligatoria")
        @Email(message = "L'indirizzo email inserito non è nel formato corretto!")
        String email,
        @NotBlank(message = "Password obbligatoria")
        @Size(min = 4, message = "La password deve avere minimo 4 caratteri")
        String password,
        TipoUtente tipoUtente
) {
}
