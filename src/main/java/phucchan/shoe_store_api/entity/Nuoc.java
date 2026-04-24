package phucchan.shoe_store_api.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Nuoc")
public class Nuoc {
    @Id
    @Column(length = 10)
    private String MANUOC;

    @Column(length = 100, nullable = false)
    private String TenNuoc;

    // Constructors
    public Nuoc() {
    }

    public Nuoc(String MANUOC, String tenNuoc) {
        this.MANUOC = MANUOC;
        this.TenNuoc = tenNuoc;
    }

    // Getters and Setters
    public String getMANUOC() {
        return MANUOC;
    }

    public void setMANUOC(String MANUOC) {
        this.MANUOC = MANUOC;
    }

    public String getTenNuoc() {
        return TenNuoc;
    }

    public void setTenNuoc(String tenNuoc) {
        this.TenNuoc = tenNuoc;
    }
}
