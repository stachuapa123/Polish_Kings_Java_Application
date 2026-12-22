package kings;

import java.util.UUID;


public class DynastyDTO {

    private final UUID id;
    private final String name;
    private final int established;

    private DynastyDTO(UUID id, String name, int established) {
        this.id = id;
        this.name = name;
        this.established = established;
    }

    public static DynastyDTO from(Dynasty dynasty) {
        return new DynastyDTO(dynasty.getId(), dynasty.getName(), dynasty.getEstablished());
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getEstablished() {
        return established;
    }

    @Override
    public String toString() {
        return "DynastyDTO{name='" + name + "', established=" + established + "}";
    }
}
