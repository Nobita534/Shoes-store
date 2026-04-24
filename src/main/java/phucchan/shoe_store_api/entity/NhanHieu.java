package phucchan.shoe_store_api.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "NhanHieu")
public class NhanHieu {
    @Id
    @Column(length = 10)
    private String MANH;

    @Column(length = 100, nullable = false)
    private String TenHang;

    @Column(length = 255)
    private String Icon;

    // Constructors
    public NhanHieu() {
    }

    public NhanHieu(String MANH, String tenHang, String icon) {
        this.MANH = MANH;
        this.TenHang = tenHang;
        this.Icon = icon;
    }

    // Getters and Setters
    public String getMANH() {
        return MANH;
    }

    public void setMANH(String MANH) {
        this.MANH = MANH;
    }

    public String getTenHang() {
        return TenHang;
    }

    public void setTenHang(String tenHang) {
        this.TenHang = tenHang;
    }

    public String getIcon() {
        return Icon;
    }

    public void setIcon(String icon) {
        this.Icon = icon;
    }
}
