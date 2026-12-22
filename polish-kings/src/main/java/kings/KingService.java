package kings;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

// Lab 4, task 3
@Service
public class KingService {

    private final KingRepository repository;

    @Autowired
    public KingService(KingRepository repository) {
        this.repository = repository;
    }

    public List<King> findAll() {
        return repository.findAll();
    }

    public List<King> findAllByDynasty(Dynasty dynasty) {
        return repository.findAllByDynasty(dynasty);
    }

    // Lab 5
    public Optional<King> find(UUID id) {
        return repository.findById(id);
    }

    // save() inserts a new row or updates an existing one
    public void create(King king) {
        repository.save(king);
    }

    public void delete(UUID id) {
        repository.deleteById(id);
    }
}
