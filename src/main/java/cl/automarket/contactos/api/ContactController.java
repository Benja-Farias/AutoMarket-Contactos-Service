package cl.automarket.contactos.api;

import cl.automarket.contactos.model.ContactMessage;
import cl.automarket.contactos.service.ContactService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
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

@RestController
@RequestMapping("/api")
public class ContactController {
    private final ContactService service;

    public ContactController(ContactService service) {
        this.service = service;
    }

    public record ContactInput(
            @NotBlank @Size(max = 100) String nombre,
            @NotBlank @Email @Size(max = 100) String correo,
            @NotBlank @Size(max = 2000) String comentario
    ) {}

    public record ContactView(
            String id, String nombre, String correo, String comentario, Instant creadoEn
    ) {
        public static ContactView from(ContactMessage contact) {
            return new ContactView(contact.id, contact.nombre, contact.correo,
                    contact.comentario, contact.creadoEn);
        }
    }

    @PostMapping({"/contacto", "/v1/contacto"})
    public ResponseEntity<Map<String, Object>> send(@Valid @RequestBody ContactInput input) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.send(input));
    }

    @SecurityRequirement(name = "bearerAuth")
    @GetMapping({"/admin/contactos", "/v1/admin/contactos"})
    public List<ContactView> list() {
        return service.list();
    }
}
