package phucchan.shoe_store_api.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "KhachHang")
public class KhachHang {
    @Id
    @Column(length = 10)
    private String MAKH;

    @Column(length = 100)
    private String Hoten;

    @Column(length = 100, unique = true)
    private String Email;

    @Column(length = 255)
    private String Password;

    @Column(length = 10)
    private String GioiTinh;

    private LocalDate Ngaysinh;

    @Column(length = 15)
    private String SDT;

    @ManyToOne
    @JoinColumn(name = "MANUOC")
    private Nuoc nuoc;

    @Column(length = 255)
    private String DiaChi;

    // Constructors
    public KhachHang() {
    }

    public KhachHang(String MAKH, String hoten, String email, String password, String gioiTinh, LocalDate ngaysinh,
            String SDT, Nuoc nuoc, String diaChi) {
        this.MAKH = MAKH;
        this.Hoten = hoten;
        this.Email = email;
        this.Password = password;
        this.GioiTinh = gioiTinh;
        this.Ngaysinh = ngaysinh;
        this.SDT = SDT;
        this.nuoc = nuoc;
        this.DiaChi = diaChi;
    }

    // Getters and Setters
    public String getMAKH() {
        return MAKH;
    }

    public void setMAKH(String MAKH) {
        this.MAKH = MAKH;
    }

    public String getHoten() {
        return Hoten;
    }

    public void setHoten(String hoten) {
        this.Hoten = hoten;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        this.Email = email;
    }

    public String getPassword() {
        return Password;
    }

    public void setPassword(String password) {
        this.Password = password;
    }

    public String getGioiTinh() {
        return GioiTinh;
    }

    public void setGioiTinh(String gioiTinh) {
        this.GioiTinh = gioiTinh;
    }

    public LocalDate getNgaysinh() {
        return Ngaysinh;
    }

    public void setNgaysinh(LocalDate ngaysinh) {
        this.Ngaysinh = ngaysinh;
    }

    public String getSDT() {
        return SDT;
    }

    public void setSDT(String SDT) {
        this.SDT = SDT;
    }

    public Nuoc getNuoc() {
        return nuoc;
    }

    public void setNuoc(Nuoc nuoc) {
        this.nuoc = nuoc;
    }

    public String getDiaChi() {
        return DiaChi;
    }

    public void setDiaChi(String diaChi) {
        this.DiaChi = diaChi;
    }
}
