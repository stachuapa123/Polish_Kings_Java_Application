package kings;

import java.util.Objects;
import java.util.UUID;

// Lab 3 DTO, also used in Lab 5, task 1 as the "read" DTO of one king
public class KingDTO implements Comparable<KingDTO> {

    private final UUID id;
    private final String name;
    private final int deathYear;
    private final int banknote;
    private final String dynastyName;

    private KingDTO(Builder builder) {
        this.id = builder.id;
        this.name = builder.name;
        this.deathYear = builder.deathYear;
        this.banknote = builder.banknote;
        this.dynastyName = builder.dynastyName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static KingDTO from(King king) {
        return builder()
                .id(king.getId())
                .name(king.getName())
                .deathYear(king.getDeath_year())
                .banknote(king.getPower())
                .dynastyName(king.getDynasty().getName())
                .build();
    }

    // Lab 5: getters decide the JSON field names (getId -> "id", getBanknote -> "banknote", ...)
    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getDeathYear() {
        return deathYear;
    }

    public int getBanknote() {
        return banknote;
    }

    public String getDynastyName() {
        return dynastyName;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        KingDTO dto = (KingDTO) o;
        return deathYear == dto.deathYear
                && Integer.compare(banknote, dto.banknote) == 0
                && name.equals(dto.name)
                && dynastyName.equals(dto.dynastyName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, deathYear, banknote, dynastyName);
    }

    @Override
    public int compareTo(KingDTO other) {
        int result = name.compareTo(other.name);
        if (result != 0) return result;
        result = Integer.compare(deathYear, other.deathYear);
        if (result != 0) return result;
        result = Integer.compare(banknote, other.banknote);
        if (result != 0) return result;
        return dynastyName.compareTo(other.dynastyName);
    }

    @Override
    public String toString() {
        return "KingDTO{name='" + name + "', died in " + deathYear + ", banknote: " + banknote
                + ", ruled in '" + dynastyName + "'}";
    }

    public static class Builder {
        private UUID id;
        private String name;
        private int deathYear;
        private int banknote;
        private String dynastyName;

        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder deathYear(int deathYear) {
            this.deathYear = deathYear;
            return this;
        }

        public Builder banknote(int banknote) {
            this.banknote = banknote;
            return this;
        }

        public Builder dynastyName(String dynastyName) {
            this.dynastyName = dynastyName;
            return this;
        }

        public KingDTO build() {
            return new KingDTO(this);
        }
    }
}