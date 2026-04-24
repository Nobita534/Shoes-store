package phucchan.shoe_store_api.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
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
@Table(name = "Hoadon")
public class Hoadon {

    @Id
    @Column(length = 10)
    private String SOHD;

    @ManyToOne
    @JoinColumn(name = "MAKH")
    private KhachHang khachHang;

    @Column(length = 50)
    private String TrangThai;

    @Column(length = 50)
    private String PhuongThuc;

    @Column(nullable = false)
    private LocalDateTime NgayLap = LocalDateTime.now();

    @Column(precision = 18, scale = 2)
    private BigDecimal TongThanhToan;

    @OneToMany(mappedBy = "hoaDon", cascade = CascadeType.ALL)
    private List<ChitietHoaDon> chiTietHoaDons;

    // Constructors
    public Hoadon() {
    }

    public Hoadon(String SOHD, KhachHang khachHang, String trangThai, String phuongThuc, LocalDateTime ngayLap,
            BigDecimal tongThanhToan) {
        this.SOHD = SOHD;
        this.khachHang = khachHang;
        this.TrangThai = trangThai;
        this.PhuongThuc = phuongThuc;
        this.NgayLap = ngayLap;
        this.TongThanhToan = tongThanhToan;
    }

    // Getters and Setters
    public String getSOHD() {
        return SOHD;
    }

    public void setSOHD(String SOHD) {
        this.SOHD = SOHD;
    }

    public KhachHang getKhachHang() {
        return khachHang;
    }

    public void setKhachHang(KhachHang khachHang) {
        this.khachHang = khachHang;
    }

    public String getTrangThai() {
        return TrangThai;
    }

    public void setTrangThai(String trangThai) {
        this.TrangThai = trangThai;
    }

    public String getPhuongThuc() {
        return PhuongThuc;
    }

    public void setPhuongThuc(String phuongThuc) {
        this.PhuongThuc = phuongThuc;
    }

    public LocalDateTime getNgayLap() {
        return NgayLap;
    }

    public void setNgayLap(LocalDateTime ngayLap) {
        this.NgayLap = ngayLap;
    }

    public BigDecimal getTongThanhToan() {
        return TongThanhToan;
    }

    public void setTongThanhToan(BigDecimal tongThanhToan) {
        this.TongThanhToan = tongThanhToan;
    }

    public List<ChitietHoaDon> getChiTietHoaDons() {
        return chiTietHoaDons;
    }

    public void setChiTietHoaDons(List<ChitietHoaDon> chiTietHoaDons) {
        this.chiTietHoaDons = chiTietHoaDons;
    }
}
