package Entity;

import enums.OdemeDurumEnum;
import jakarta.persistence.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
public class Ödeme implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long odemeId;
    private LocalDateTime odemeTarihi;
    @Enumerated(EnumType.STRING)
    private OdemeDurumEnum durum;

    public Ödeme() {
    }

    public Ödeme(LocalDateTime odemeTarihi, OdemeDurumEnum durum) {
        this.odemeTarihi = odemeTarihi;
        this.durum = durum;
    }

    public Long getOdemeId() {
        return odemeId;
    }

    public LocalDateTime getOdemeTarihi() {
        return odemeTarihi;
    }

    public void setOdemeTarihi(LocalDateTime odemeTarihi) {
        this.odemeTarihi = odemeTarihi;
    }

    public OdemeDurumEnum getDurum() {
        return durum;
    }

    public void setDurum(OdemeDurumEnum durum) {
        this.durum = durum;
    }

    @OneToOne
    @JoinColumn(name = "siparişId")
    private Sipariş sipariş;

    public Sipariş getSipariş() {
        return sipariş;
    }

    public void setSipariş(Sipariş sipariş) {
        this.sipariş = sipariş;
    }
}
