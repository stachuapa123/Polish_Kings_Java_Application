package kings;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.CascadeType;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;



@Entity
@Table(name = "dynasties")
public class Dynasty implements Comparable<Dynasty>, Serializable {



    @Id
    private UUID id;
    private String name;
    private int established;


    // Lab 5, task 2
    @OneToMany(mappedBy = "dynasty", fetch = FetchType.LAZY, cascade = {CascadeType.MERGE, CascadeType.REMOVE})
    private List<King> kings = new ArrayList<>();


    protected Dynasty() {
    }


    private Dynasty(Builder builder) {
        this.id = UUID.randomUUID();
        this.name = builder.name;
        this.established = builder.established;
    }

    public static Builder builder() {
        return new Builder();
    }

    public void addKing(King king) {
        kings.add(king);
        king.setDynasty(this);
    }

    public UUID getId() {
        return id;
    }


    void update(String name, int established) {
        this.name = name;
        this.established = established;
    }

    public String getName() {
        return name;
    }

    public int getEstablished() {
        return established;
    }

    public List<King> getKings() {
        return Collections.unmodifiableList(kings);
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Dynasty dynasty = (Dynasty) o;
        return established == dynasty.established && name.equals(dynasty.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, established);
    }


    @Override
    public int compareTo(Dynasty other) {
        int result = name.compareTo(other.name);
        if (result != 0) return result;
        return Integer.compare(established, other.established);
    }

    @Override
    public String toString() {
        return "Dynasty { name='" + name + "', established=" + established + " }";
    }


    public static class Builder {
        private String name;
        private int established;

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder established(int established) {
            this.established = established;
            return this;
        }

        public Dynasty build() {
            return new Dynasty(this);
        }
    }
}