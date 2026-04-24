package phucchan.shoe_store_api.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "Kho")
public class Kho {

    @Id
    @Column(length = 10)
    private String MAKHO;

    @ManyToOne
    @JoinColumn(name = "MASP")
    private SanPham sanPham;

    @ManyToOne
    @JoinColumn(name = "MASIZE")
    private Size size;

    @Column(nullable = false)
    private Integer SoLuongTon = 0;

    // Constructors
    public Kho() {
    }

    public Kho(String MAKHO, SanPham sanPham, Size size, Integer soLuongTon) {
        this.MAKHO = MAKHO;
        this.sanPham = sanPham;
        this.size = size;
        this.SoLuongTon = soLuongTon;
    }

    // Getters and Setters
    public String getMAKHO() {
        return MAKHO;
    }

    public void setMAKHO(String MAKHO) {
        this.MAKHO = MAKHO;
    }

    public SanPham getSanPham() {
        return sanPham;
    }

    public void setSanPham(SanPham sanPham) {
        this.sanPham = sanPham;
    }

    public Size getSize() {
        return size;
    }

    public void setSize(Size size) {
        this.size = size;
    }

    public Integer getSoLuongTon() {
        return SoLuongTon;
    }

    public void setSoLuongTon(Integer soLuongTon) {
        this.SoLuongTon = soLuongTon;
    }
}
