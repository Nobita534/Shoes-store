package phucchan.shoe_store_api.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "GioHang")
public class GioHang {

    @Id
    @Column(length = 10)
    private String MAGH;

    @ManyToOne
    @JoinColumn(name = "MAKH")
    private KhachHang khachHang;

    @OneToMany(mappedBy = "gioHang", cascade = CascadeType.ALL)
    private List<ChitietGioHang> chiTietGioHangs;

    // Constructors
    public GioHang() {
    }

    public GioHang(String MAGH, KhachHang khachHang) {
        this.MAGH = MAGH;
        this.khachHang = khachHang;
    }

    // Getters and Setters
    public String getMAGH() {
        return MAGH;
    }

    public void setMAGH(String MAGH) {
        this.MAGH = MAGH;
    }

    public KhachHang getKhachHang() {
        return khachHang;
    }

    public void setKhachHang(KhachHang khachHang) {
        this.khachHang = khachHang;
    }

    public List<ChitietGioHang> getChiTietGioHangs() {
        return chiTietGioHangs;
    }

    public void setChiTietGioHangs(List<ChitietGioHang> chiTietGioHangs) {
        this.chiTietGioHangs = chiTietGioHangs;
    }
}
