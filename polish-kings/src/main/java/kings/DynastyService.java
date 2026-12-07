package kings;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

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
}
