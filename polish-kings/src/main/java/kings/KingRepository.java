package kings;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

// Lab 4, task 2
@Repository
public interface KingRepository extends JpaRepository<King, UUID> {

    // Lab 4, task 2: kings by their dynasty
    List<King> findAllByDynasty(Dynasty dynasty);
}
