package phucchan.shoe_store_api.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "LoaiSanPham")
public class Loaisanpham {
    @Id
    @Column(length = 10)
    private String MALOAI;

    @Column(length = 100, nullable = false)
    private String TenLoai;

    @Column(length = 255)
    private String MoTa;

    // Constructors
    public Loaisanpham() {
    }

    public Loaisanpham(String MALOAI, String tenLoai, String moTa) {
        this.MALOAI = MALOAI;
        this.TenLoai = tenLoai;
        this.MoTa = moTa;
    }

    // Getters and Setters
    public String getMALOAI() {
        return MALOAI;
    }

    public void setMALOAI(String MALOAI) {
        this.MALOAI = MALOAI;
    }

    public String getTenLoai() {
        return TenLoai;
    }

    public void setTenLoai(String tenLoai) {
        this.TenLoai = tenLoai;
    }

    public String getMoTa() {
        return MoTa;
    }

    public void setMoTa(String moTa) {
        this.MoTa = moTa;
    }
}
