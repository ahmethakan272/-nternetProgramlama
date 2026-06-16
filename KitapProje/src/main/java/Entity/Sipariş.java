package Entity;

import enums.SiparisDurumEnum;
import jakarta.persistence.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
public class Sipariş implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long siparisId;
    private LocalDateTime siparisTarihi;
    private BigDecimal toplamFiyat;
    @Enumerated(EnumType.STRING)
    private SiparisDurumEnum durum;

    public Sipariş() {
    }

    public Sipariş(LocalDateTime siparisTarihi, BigDecimal toplamFiyat, SiparisDurumEnum durum) {
        this.siparisTarihi = siparisTarihi;
        this.toplamFiyat = toplamFiyat;
        this.durum = durum;
    }

    public Long getSiparisId() {
        return siparisId;
    }

    public LocalDateTime getSiparisTarihi() {
        return siparisTarihi;
    }

    public void setSiparisTarihi(LocalDateTime siparisTarihi) {
        this.siparisTarihi = siparisTarihi;
    }

    public BigDecimal getToplamFiyat() {
        return toplamFiyat;
    }

    public void setToplamFiyat(BigDecimal toplamFiyat) {
        this.toplamFiyat = toplamFiyat;
    }

    public SiparisDurumEnum getDurum() {
        return durum;
    }

    public void setDurum(SiparisDurumEnum durum) {
        this.durum = durum;
    }

    @ManyToOne
    @JoinColumn(name = "kullanıcıId")
    private Kullanıcı kullanıcı;

    @OneToMany(mappedBy = "sipariş",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private List<SiparişÜrünü> siparişÜrünleri;

    @OneToOne(mappedBy = "sipariş", cascade = CascadeType.ALL, orphanRemoval = true)
    private Ödeme ödeme;

    public Kullanıcı getKullanıcı() {
        return kullanıcı;
    }

    public void setKullanıcı(Kullanıcı kullanıcı) {
        this.kullanıcı = kullanıcı;
    }
}
