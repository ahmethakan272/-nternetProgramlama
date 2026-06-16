package bean;

import Entity.Kategori;
import Entity.Kitap;
import facadeLocal.KategoriFacadeLocal;
import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class KategoriBean implements Serializable {

    private Kategori kategori;
    private List<Kategori> kategoriler;

    @EJB // server kategorifacade ı buna ekle
    private KategoriFacadeLocal kategoriFacade; // bağımlılığı azaltmak için

    public void clearForm(){
        kategori=new Kategori();
    }

    public void kategoriEkle(){
        kategoriFacade.kategoriEkle(kategori);
        clearForm();
    }

    public void kategoriGüncelle(){
        kategoriFacade.kategoriGüncelle(kategori);
    }

    public void kategoriSil(Kategori k){
        kategoriFacade.kategoriSil(k);
    }

    public void formDoldur(Kategori k){
        this.kategori=k;
    }

    // getter - setterlar
    public Kategori getKategori() {
        if(kategori==null){
            kategori=new Kategori();
        }
        return kategori;
    }

    public void setKategori(Kategori kategori) {
        this.kategori = kategori;
    }

    public List<Kategori> getKategoriler() {
        kategoriler=kategoriFacade.kategoriListe(); // listeleme methodunu kullan
        return kategoriler;
    }

    public void setKategoriler(List<Kategori> kategoriler) {
        this.kategoriler = kategoriler;
    }


}
