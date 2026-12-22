package kings;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;


@RestController
public class KingController {



    private final KingService kingService;
    private final DynastyService dynastyService;

    @Autowired
    public KingController(KingService kingService, DynastyService dynastyService) {
        this.kingService = kingService;
        this.dynastyService = dynastyService;
    }


    @GetMapping("/api/kings")
    public List<KingListItem> getAll() {
        return toList(kingService.findAll());
    }


    @GetMapping("/api/dynasties/{dynastyId}/kings")
    public ResponseEntity<List<KingListItem>> getByDynasty(@PathVariable UUID dynastyId) {
        Dynasty dynasty = dynastyService.find(dynastyId).orElse(null);
        if (dynasty == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(toList(kingService.findAllByDynasty(dynasty)));
    }


    @GetMapping("/api/kings/{id}")
    public ResponseEntity<KingDTO> get(@PathVariable UUID id) {
        King king = kingService.find(id).orElse(null);
        if (king == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(KingDTO.from(king));
    }


    @PostMapping("/api/dynasties/{dynastyId}/kings")
    public ResponseEntity<Void> create(@PathVariable UUID dynastyId, @RequestBody KingRequest request) {
        Dynasty dynasty = dynastyService.find(dynastyId).orElse(null);
        if (dynasty == null) return ResponseEntity.notFound().build();
        King king = King.builder().name(request.name()).deathYear(request.deathYear()).banknote(request.banknote()).build();
        king.setDynasty(dynasty);
        kingService.create(king);
        return ResponseEntity.created(URI.create("/api/kings/" + king.getId())).build();
    }


    @PutMapping("/api/kings/{id}")
    public ResponseEntity<Void> update(@PathVariable UUID id, @RequestBody KingRequest request) {
        King king = kingService.find(id).orElse(null);
        if (king == null) return ResponseEntity.notFound().build();
        king.update(request.name(), request.deathYear(), request.banknote());
        kingService.create(king);
        return ResponseEntity.noContent().build();
    }


    @DeleteMapping("/api/kings/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        if (kingService.find(id).isEmpty()) return ResponseEntity.notFound().build();
        kingService.delete(id);
        return ResponseEntity.noContent().build();
    }


    private List<KingListItem> toList(List<King> kings) {
        return kings.stream().map(king -> new KingListItem(king.getId(), king.getName())).toList();
    }
}
