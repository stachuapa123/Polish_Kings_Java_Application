package kings;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

// Lab 4, task 4: fills the database through the services after startup
@Component
public class InitializeData {

    private final DynastyService dynastyService;
    private final KingService kingService;

    @Autowired
    public InitializeData(DynastyService dynastyService, KingService kingService) {
        this.dynastyService = dynastyService;
        this.kingService = kingService;
    }

    @PostConstruct
    public void init() {
        Main.createDynasties().forEach(dynasty -> {
            dynastyService.create(dynasty);
            dynasty.getKings().forEach(king -> kingService.create(king));
        });
    }
}
