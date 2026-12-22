package kings;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;


// Lab 4, task 1: element entity, table "kings"
@Entity
@Table(name = "kings")
public class King implements Comparable<King>, Serializable {



    // Lab 4, task 1
    @Id
    private UUID id;
    private String name;
    @Column(name = "death_year")
    private int deathYear;
    private int banknote;


    @ManyToOne
    @JoinColumn(name = "dynasty")
    private Dynasty dynasty;


    protected King() {
    }

    private King(Builder builder) {
        this.id = UUID.randomUUID();
        this.name = builder.name;
        this.deathYear = builder.deathYear;
        this.banknote = builder.banknote;
    }

    public static Builder builder() {
        return new Builder();
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getDeath_year() {
        return deathYear;
    }

    public int getPower() {
        return banknote;
    }

    public Dynasty getDynasty() {
        return dynasty;
    }

    void setDynasty(Dynasty dynasty) {
        this.dynasty = dynasty;
    }

    // Lab 5, task 2: used by PUT (update)
    void update(String name, int deathYear, int banknote) {
        this.name = name;
        this.deathYear = deathYear;
        this.banknote = banknote;
    }



    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        King king = (King) o;
        return deathYear == king.deathYear
                && Double.compare(banknote, king.banknote) == 0
                && name.equals(king.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, deathYear, banknote);
    }

    @Override
    public int compareTo(King other) {
        int result = name.compareTo(other.name);
        if (result != 0) return result;
        result = Integer.compare(deathYear, other.deathYear);
        if (result != 0) return result;
        return Double.compare(banknote, other.banknote);
    }


    @Override
    public String toString() {
        return "King{name='" + name + "', died in " + deathYear + ", banknote: " + banknote
                + " zl,   Dynasty: " + (dynasty != null ? dynasty.getName() : null) + "}";
    }


    public static class Builder {
        private String name;
        private int deathYear;
        private int banknote;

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

        public King build() {
            return new King(this);
        }
    }
}
