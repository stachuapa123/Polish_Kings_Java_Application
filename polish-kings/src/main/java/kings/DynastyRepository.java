package kings;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

// Lab 4, task 2
@Repository
public interface DynastyRepository extends JpaRepository<Dynasty, UUID> {
}
