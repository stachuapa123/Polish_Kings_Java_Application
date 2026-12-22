package kings;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

// Lab 4, task 3
@Service
public class DynastyService {

    private final DynastyRepository repository;

    @Autowired
    public DynastyService(DynastyRepository repository) {
        this.repository = repository;
    }

    public List<Dynasty> findAll() {
        return repository.findAll();
    }

    public void create(Dynasty dynasty) {
        repository.save(dynasty);
    }

    // Lab 5
    public Optional<Dynasty> find(UUID id) {
        return repository.findById(id);
    }

    public void delete(UUID id) {
        repository.deleteById(id);
    }
}
