package Entity;

import jakarta.persistence.*;

import java.io.Serializable;
import java.math.BigDecimal;

@Entity
public class SiparişÜrünü implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long siparisUrunuId;
    private BigDecimal fiyat;
    private int miktar;

    public SiparişÜrünü() {
    }

    public SiparişÜrünü(BigDecimal fiyat, int miktar) {
        this.fiyat = fiyat;
        this.miktar = miktar;
    }

    public Long getSiparisUrunuId() {
        return siparisUrunuId;
    }

    public BigDecimal getFiyat() {
        return fiyat;
    }

    public void setFiyat(BigDecimal fiyat) {
        this.fiyat = fiyat;
    }

    public int getMiktar() {
        return miktar;
    }

    public void setMiktar(int miktar) {
        this.miktar = miktar;
    }

    @ManyToOne
    @JoinColumn(name="kitapId")
    private Kitap kitap;

    public Kitap getKitap() {
        return kitap;
    }

    public void setKitap(Kitap kitap) {
        this.kitap = kitap;
    }

    @ManyToOne
    @JoinColumn(name = "siparişId")
    private Sipariş sipariş;

    public Sipariş getSipariş() {
        return sipariş;
    }

    public void setSipariş(Sipariş sipariş) {
        this.sipariş = sipariş;
    }
}
