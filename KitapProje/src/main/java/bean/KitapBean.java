package bean;

import Entity.Kategori;
import Entity.Kitap;
import facadeLocal.KitapFacadeLocal;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class KitapBean implements Serializable {
    private Kitap kitap;
    private List<Kitap> kitaplar;



    private String arama;

    private Long seciliKategoriId;

    @EJB
    private KitapFacadeLocal kitapFacade;

    public void clearForm(){
        kitap=new Kitap();
    }



    @PostConstruct
    public void init() {
        kitaplar = kitapFacade.kitapListe();
    }

    public void kitapEkle(){
        kitapFacade.kitapEkle(kitap);
        clearForm();
    }

    public void kitapGüncelle(){
        kitapFacade.kitapGüncelle(kitap);
    }

    public void kitapSil(Kitap k){
        kitapFacade.kitapSil(k);
    }

    public void formDoldur(Kitap k){
        this.kitap=k;
    }

    public List<Kitap> getKitaplar() { // listele
        return kitaplar;
    }

    public void kitapAra(String ad){
        kitaplar=kitapFacade.kitapIsimBul(ad);
    }

    public void kitaplariYukle() {


        if (arama != null && !arama.trim().isEmpty()) {
            kitaplar = kitapFacade.kitapIsimBul(arama);
        } else {
            kitaplar = kitapFacade.kitapListe();
        }
    }

    public void kategoriyeGöreListele(Kategori kategori){
        kitaplar=kitapFacade.kategoriyeGoreListe(kategori);
    }

    // getter setter
    public Kitap getKitap() {
        if (kitap == null) {
            kitap = new Kitap();
            kitap.setKategori(new Kategori()); // 🔥 BU EKLENECEK
        }
        return kitap;
    }

    public void kitaplariFiltrele() {
   //     System.out.println("SECİLİ KATEGORİ: " + seciliKategoriId);
        if (seciliKategoriId != null) {
            this.kitaplar = kitapFacade.kategoriyeGoreListele(seciliKategoriId);
        } else {
            this.kitaplar = kitapFacade.kitapListe();
        }
    }

/*    public List<Kitap> kategoriyeGoreFiltrele() {

        if (seciliKategoriId != null) {
            return kitapFacade.kategoriyeGoreListele(seciliKategoriId);
        } else {
            return kitapFacade.kitapListe();
        }
    }  */

    public void setKitap(Kitap kitap) {
        this.kitap = kitap;
    }



    public void setKitaplar(List<Kitap> kitaplar) {
        this.kitaplar = kitaplar;
    }

    public String getArama() {
        return arama;
    }

    public void setArama(String arama) {
        this.arama = arama;
    }

    public Long getSeciliKategoriId() {
        return seciliKategoriId;
    }

    public void setSeciliKategoriId(Long seciliKategoriId) {
        this.seciliKategoriId = seciliKategoriId;
    }
}
