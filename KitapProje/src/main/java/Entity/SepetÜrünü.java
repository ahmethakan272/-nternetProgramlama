package Entity;


import jakarta.persistence.*;
import java.io.Serializable;

@Entity
public class SepetÜrünü implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long sepetUrunuId;
    private int miktar;

    public SepetÜrünü() {
    }

    public SepetÜrünü(int miktar) {
        this.miktar = miktar;
    }

    public Long getSepetUrunuId() {
        return sepetUrunuId;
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
    @JoinColumn(name = "sepetId")
    private Sepet sepet;

    public Sepet getSepet() {
        return sepet;
    }

    public void setSepet(Sepet sepet) {
        this.sepet = sepet;
    }
}
