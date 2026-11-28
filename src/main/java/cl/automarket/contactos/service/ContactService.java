package cl.automarket.contactos.service;

import cl.automarket.contactos.api.ContactController.ContactInput;
import cl.automarket.contactos.api.ContactController.ContactView;
import cl.automarket.contactos.model.ContactMessage;
import cl.automarket.contactos.repo.ContactRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ContactService {
    private final ContactRepository repository;

    public ContactService(ContactRepository repository) {
        this.repository = repository;
    }

    public Map<String, Object> send(ContactInput input) {
        ContactMessage message = new ContactMessage();
        message.nombre = input.nombre().trim();
        message.correo = input.correo().trim().toLowerCase();
        message.comentario = input.comentario().trim();
        repository.save(message);
        return Map.of("id", message.id, "mensaje", "Consulta recibida");
    }

    public List<ContactView> list() {
        return repository.findAll().stream().map(ContactView::from).toList();
    }
}
