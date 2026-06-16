package Entity;


import jakarta.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

@Entity
public class Kitap implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long kitapId;
    private String baslik;
    private String yazar;
    private BigDecimal fiyat;
    private String ISBN;
    private String aciklama;
    private int stok;

    public Kitap() {
    }

    public Kitap(String baslik, String yazar, BigDecimal fiyat, String ISBN, String aciklama, int stok) {
        this.baslik = baslik;
        this.yazar = yazar;
        this.fiyat = fiyat;
        this.ISBN = ISBN;
        this.aciklama = aciklama;
        this.stok = stok;
    }

    public Long getKitapId() {
        return kitapId;
    }

    public String getBaslik() {
        return baslik;
    }

    public void setBaslik(String baslik) {
        this.baslik = baslik;
    }

    public String getYazar() {
        return yazar;
    }

    public void setYazar(String yazar) {
        this.yazar = yazar;
    }

    public BigDecimal getFiyat() {
        return fiyat;
    }

    public void setFiyat(BigDecimal fiyat) {
        this.fiyat = fiyat;
    }

    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public String getAciklama() {
        return aciklama;
    }

    public void setAciklama(String aciklama) {
        this.aciklama = aciklama;
    }

    public int getStok() {
        return stok;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }

    @ManyToOne
    @JoinColumn(name="kategoriid")
    private Kategori kategori;

    public Kategori getKategori() {
        return kategori;
    }

    public void setKategori(Kategori kategori) {
        this.kategori = kategori;
    }
}
