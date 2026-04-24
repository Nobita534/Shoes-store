package phucchan.shoe_store_api.entity;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "SanPham")
public class SanPham {

    @Id
    @Column(length = 10)
    private String MASP;

    @ManyToOne
    @JoinColumn(name = "MANH")
    private NhanHieu nhanHieu;

    @ManyToOne
    @JoinColumn(name = "MALOAI")
    private Loaisanpham loaiSanPham;

    @Column(length = 200, nullable = false)
    private String TenSp;

    @Column(columnDefinition = "TEXT")
    private String MoTa;

    @Column(precision = 18, scale = 2)
    private BigDecimal GiaNiemYet;

    @Column(length = 255)
    private String Hinhanh;

    // Constructors
    public SanPham() {
    }

    public SanPham(String MASP, NhanHieu nhanHieu, Loaisanpham loaiSanPham, String tenSp, String moTa,
            BigDecimal giaNiemYet, String hinhanh) {
        this.MASP = MASP;
        this.nhanHieu = nhanHieu;
        this.loaiSanPham = loaiSanPham;
        this.TenSp = tenSp;
        this.MoTa = moTa;
        this.GiaNiemYet = giaNiemYet;
        this.Hinhanh = hinhanh;
    }

    // Getters and Setters
    public String getMASP() {
        return MASP;
    }

    public void setMASP(String MASP) {
        this.MASP = MASP;
    }

    public NhanHieu getNhanHieu() {
        return nhanHieu;
    }

    public void setNhanHieu(NhanHieu nhanHieu) {
        this.nhanHieu = nhanHieu;
    }

    public Loaisanpham getLoaiSanPham() {
        return loaiSanPham;
    }

    public void setLoaiSanPham(Loaisanpham loaiSanPham) {
        this.loaiSanPham = loaiSanPham;
    }

    public String getTenSp() {
        return TenSp;
    }

    public void setTenSp(String tenSp) {
        this.TenSp = tenSp;
    }

    public String getMoTa() {
        return MoTa;
    }

    public void setMoTa(String moTa) {
        this.MoTa = moTa;
    }

    public BigDecimal getGiaNiemYet() {
        return GiaNiemYet;
    }

    public void setGiaNiemYet(BigDecimal giaNiemYet) {
        this.GiaNiemYet = giaNiemYet;
    }

    public String getHinhanh() {
        return Hinhanh;
    }

    public void setHinhanh(String hinhanh) {
        this.Hinhanh = hinhanh;
    }
}
