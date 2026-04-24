package phucchan.shoe_store_api.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "KhuyenMai")
public class KhuyenMai {

    @Id
    @Column(length = 10)
    private String MAKM;

    @Column(length = 255)
    private String ChuongTrinh;

    private Integer PhanTramKhuyenMai;

    private LocalDateTime NgayBD;

    private LocalDateTime NgayKT;

    // Constructors
    public KhuyenMai() {
    }

    public KhuyenMai(String MAKM, String chuongTrinh, Integer phanTramKhuyenMai, LocalDateTime ngayBD,
            LocalDateTime ngayKT) {
        this.MAKM = MAKM;
        this.ChuongTrinh = chuongTrinh;
        this.PhanTramKhuyenMai = phanTramKhuyenMai;
        this.NgayBD = ngayBD;
        this.NgayKT = ngayKT;
    }

    // Getters and Setters
    public String getMAKM() {
        return MAKM;
    }

    public void setMAKM(String MAKM) {
        this.MAKM = MAKM;
    }

    public String getChuongTrinh() {
        return ChuongTrinh;
    }

    public void setChuongTrinh(String chuongTrinh) {
        this.ChuongTrinh = chuongTrinh;
    }

    public Integer getPhanTramKhuyenMai() {
        return PhanTramKhuyenMai;
    }

    public void setPhanTramKhuyenMai(Integer phanTramKhuyenMai) {
        this.PhanTramKhuyenMai = phanTramKhuyenMai;
    }

    public LocalDateTime getNgayBD() {
        return NgayBD;
    }

    public void setNgayBD(LocalDateTime ngayBD) {
        this.NgayBD = ngayBD;
    }

    public LocalDateTime getNgayKT() {
        return NgayKT;
    }

    public void setNgayKT(LocalDateTime ngayKT) {
        this.NgayKT = ngayKT;
    }
}
