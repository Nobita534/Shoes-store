package phucchan.shoe_store_api.entity;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "ChitietGioHang")
public class ChitietGioHang {

    @Id
    @Column(length = 10)
    private String MACHITIETGH;

    @ManyToOne
    @JoinColumn(name = "MAGH")
    private GioHang gioHang;

    @ManyToOne
    @JoinColumn(name = "MAKHO")
    private Kho kho;

    @Column(nullable = false)
    private Integer SoLuong;

    @Column(precision = 18, scale = 2)
    private BigDecimal Gia;

    // Constructors
    public ChitietGioHang() {
    }

    public ChitietGioHang(String MACHITIETGH, GioHang gioHang, Kho kho, Integer soLuong, BigDecimal gia) {
        this.MACHITIETGH = MACHITIETGH;
        this.gioHang = gioHang;
        this.kho = kho;
        this.SoLuong = soLuong;
        this.Gia = gia;
    }

    // Getters and Setters
    public String getMACHITIETGH() {
        return MACHITIETGH;
    }

    public void setMACHITIETGH(String MACHITIETGH) {
        this.MACHITIETGH = MACHITIETGH;
    }

    public GioHang getGioHang() {
        return gioHang;
    }

    public void setGioHang(GioHang gioHang) {
        this.gioHang = gioHang;
    }

    public Kho getKho() {
        return kho;
    }

    public void setKho(Kho kho) {
        this.kho = kho;
    }

    public Integer getSoLuong() {
        return SoLuong;
    }

    public void setSoLuong(Integer soLuong) {
        this.SoLuong = soLuong;
    }

    public BigDecimal getGia() {
        return Gia;
    }

    public void setGia(BigDecimal gia) {
        this.Gia = gia;
    }
}
