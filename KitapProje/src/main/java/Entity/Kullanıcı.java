package Entity;

import enums.RolEnum;
import java.io.Serializable;
import java.util.List;

import jakarta.persistence.*;

@Entity
public class Kullanıcı implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long kullaniciId;
    private String kullaniciAdi;
    private String sifre;
    private String email;
    @Enumerated(EnumType.STRING)
    private RolEnum rol;

    public Kullanıcı() {
    }

    public Kullanıcı(String kullaniciAdi, String sifre, String email, RolEnum rol) {
        this.kullaniciAdi = kullaniciAdi;
        this.sifre = sifre;
        this.email = email;
        this.rol = rol;
    }

    public Long getKullaniciId() {
        return kullaniciId;
    }

    public String getKullaniciAdi() {
        return kullaniciAdi;
    }

    public void setKullaniciAdi(String kullaniciAdi) {
        this.kullaniciAdi = kullaniciAdi;
    }

    public String getSifre() {
        return sifre;
    }

    public void setSifre(String sifre) {
        this.sifre = sifre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public RolEnum getRol() {
        return rol;
    }

    public void setRol(RolEnum rol) {
        this.rol = rol;
    }

    @OneToOne(mappedBy = "kullanıcı",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private Sepet sepet;

    @OneToMany(mappedBy = "kullanıcı",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private List<Sipariş> siparişler;
}
