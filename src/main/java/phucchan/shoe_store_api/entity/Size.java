package phucchan.shoe_store_api.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Size")
public class Size {
    @Id
    @Column(length = 10)
    private String MASIZE;

    @Column(nullable = false)
    private Float Size;

    // Constructors
    public Size() {
    }

    public Size(String MASIZE, Float size) {
        this.MASIZE = MASIZE;
        this.Size = size;
    }

    // Getters and Setters
    public String getMASIZE() {
        return MASIZE;
    }

    public void setMASIZE(String MASIZE) {
        this.MASIZE = MASIZE;
    }

    public Float getSize() {
        return Size;
    }

    public void setSize(Float size) {
        this.Size = size;
    }
}
