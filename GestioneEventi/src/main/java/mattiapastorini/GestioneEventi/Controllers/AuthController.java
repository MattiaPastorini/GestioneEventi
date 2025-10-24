package mattiapastorini.GestioneEventi.Controllers;

import mattiapastorini.GestioneEventi.Entities.Utente;
import mattiapastorini.GestioneEventi.Exceptions.ValidationException;
import mattiapastorini.GestioneEventi.Payload.*;
import mattiapastorini.GestioneEventi.Services.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Autowired
    private UtenteService utenteService;

    @PostMapping("/login")
    public LoginResponseDTO login(@RequestBody LoginDTO body) {
        String token = authService.checkCredentialsAndGenerateToken(body);
        return new LoginResponseDTO(token);
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public Utente createUtente(@RequestBody @Validated NuovoUtenteDTO payload, BindingResult validationResult) {
        if (validationResult.hasErrors()) {
            throw new ValidationException(validationResult.getFieldErrors()
                    .stream().map(FieldError::getDefaultMessage).toList());
        }
        return utenteService.save(payload);
    }
}