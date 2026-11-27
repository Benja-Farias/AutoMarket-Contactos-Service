package cl.automarket.contactos.api;

import cl.automarket.contactos.model.ContactMessage;
import cl.automarket.contactos.repo.ContactRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/api")
public class ContactController {
    private final ContactRepository repository;

    public ContactController(ContactRepository repository) {
        this.repository = repository;
    }

    public record ContactInput(
            @NotBlank @Size(max = 100) String nombre,
            @NotBlank @Email String correo,
            @NotBlank @Size(max = 2000) String comentario
    ) {}

    public record ContactView(
            String id, String nombre, String correo, String comentario, Instant creadoEn
    ) {
        static ContactView from(ContactMessage contact) {
            return new ContactView(contact.id, contact.nombre, contact.correo,
                    contact.comentario, contact.creadoEn);
        }
    }

    @PostMapping({"/contacto", "/v1/contacto"})
    public ResponseEntity<Map<String, Object>> send(@Valid @RequestBody ContactInput input) {
        ContactMessage message = new ContactMessage();
        message.nombre = input.nombre().trim();
        message.correo = input.correo().trim();
        message.comentario = input.comentario().trim();
        repository.save(message);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("id", message.id, "mensaje", "Consulta recibida"));
    }

    @GetMapping("/admin/contactos")
    @SecurityRequirement(name = "bearerAuth")
    public List<Dtos.ContactView> all() {
        return repo.findAll()
                .stream()
                .map(Dtos.ContactView::from)
                .toList();
    }
}
