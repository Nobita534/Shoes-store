package phucchan.shoe_store_api.entity;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "ChitietHoaDon")
public class ChitietHoaDon {

    @Id
    @Column(length = 10)
    private String CTHD;

    @ManyToOne
    @JoinColumn(name = "SOHD")
    private Hoadon hoaDon;

    @ManyToOne
    @JoinColumn(name = "MAKHO")
    private Kho kho;

    @ManyToOne
    @JoinColumn(name = "MAKM")
    private KhuyenMai khuyenMai;

    @Column(nullable = false)
    private Integer SoLuong;

    @Column(precision = 18, scale = 2)
    private BigDecimal Gia;

    @Column(precision = 18, scale = 2)
    private BigDecimal TongTienSanPham;

    @Column(precision = 18, scale = 2)
    private BigDecimal TongTienKhuyenMai;

    // Constructors
    public ChitietHoaDon() {
    }

    public ChitietHoaDon(String CTHD, Hoadon hoaDon, Kho kho, KhuyenMai khuyenMai, Integer soLuong, BigDecimal gia,
            BigDecimal tongTienSanPham, BigDecimal tongTienKhuyenMai) {
        this.CTHD = CTHD;
        this.hoaDon = hoaDon;
        this.kho = kho;
        this.khuyenMai = khuyenMai;
        this.SoLuong = soLuong;
        this.Gia = gia;
        this.TongTienSanPham = tongTienSanPham;
        this.TongTienKhuyenMai = tongTienKhuyenMai;
    }

    // Getters and Setters
    public String getCTHD() {
        return CTHD;
    }

    public void setCTHD(String CTHD) {
        this.CTHD = CTHD;
    }

    public Hoadon getHoaDon() {
        return hoaDon;
    }

    public void setHoaDon(Hoadon hoaDon) {
        this.hoaDon = hoaDon;
    }

    public Kho getKho() {
        return kho;
    }

    public void setKho(Kho kho) {
        this.kho = kho;
    }

    public KhuyenMai getKhuyenMai() {
        return khuyenMai;
    }

    public void setKhuyenMai(KhuyenMai khuyenMai) {
        this.khuyenMai = khuyenMai;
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

    public BigDecimal getTongTienSanPham() {
        return TongTienSanPham;
    }

    public void setTongTienSanPham(BigDecimal tongTienSanPham) {
        this.TongTienSanPham = tongTienSanPham;
    }

    public BigDecimal getTongTienKhuyenMai() {
        return TongTienKhuyenMai;
    }

    public void setTongTienKhuyenMai(BigDecimal tongTienKhuyenMai) {
        this.TongTienKhuyenMai = tongTienKhuyenMai;
    }
}
