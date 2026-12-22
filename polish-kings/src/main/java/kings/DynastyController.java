package kings;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;


@RestController
@RequestMapping("/api/dynasties")
public class DynastyController {


    private final DynastyService service;

    @Autowired
    public DynastyController(DynastyService service) {
        this.service = service;
    }


    @GetMapping
    public List<DynastyListItem> getAll() {
        return service.findAll().stream()
                .map(dynasty -> new DynastyListItem(dynasty.getId(), dynasty.getName()))
                .toList();
    }


    @GetMapping("/{id}")
    public ResponseEntity<DynastyDTO> get(@PathVariable UUID id) {
        Dynasty dynasty = service.find(id).orElse(null);
        if (dynasty == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(DynastyDTO.from(dynasty));
    }


    @PostMapping
    public ResponseEntity<Void> create(@RequestBody DynastyRequest request) {
        Dynasty dynasty = Dynasty.builder().name(request.name()).established(request.established()).build();
        service.create(dynasty);
        return ResponseEntity.created(URI.create("/api/dynasties/" + dynasty.getId())).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> update(@PathVariable UUID id, @RequestBody DynastyRequest request) {
        Dynasty dynasty = service.find(id).orElse(null);
        if (dynasty == null) return ResponseEntity.notFound().build();
        dynasty.update(request.name(), request.established());
        service.create(dynasty);
        return ResponseEntity.noContent().build();
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        if (service.find(id).isEmpty()) return ResponseEntity.notFound().build();
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
