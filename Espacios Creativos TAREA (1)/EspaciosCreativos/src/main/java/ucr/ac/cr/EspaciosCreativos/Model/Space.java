package ucr.ac.cr.EspaciosCreativos.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.persistence.criteria.CriteriaBuilder;

import java.util.List;

@Entity
@Table (name = "tb_espacios")
public class Space {
@Id
@GeneratedValue (strategy = GenerationType.IDENTITY)

    private Integer id;
@Column (name = "name", nullable = false, length = 100)
    private String name;
    private String location;
    private String type;
    @Column (name = "price", nullable = false)
    private Double price;

    @OneToMany (mappedBy = "space")
    @JsonIgnore
    private List<Reservation> listReservations;

    public Space() {
    }

    public Space(Integer id, String name, String location, String type, Double price) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.type = type;
        this.price = price;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }
}
