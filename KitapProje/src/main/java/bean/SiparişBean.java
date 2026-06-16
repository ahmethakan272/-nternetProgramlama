package bean;

import Entity.Kullanıcı;
import Entity.Sepet;
import Entity.Sipariş;
import Entity.SiparişÜrünü;
import facadeLocal.SiparişFacadeLocal;
import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class SiparişBean implements Serializable {

    private Sipariş sipariş;
    private List<Sipariş> siparişler;

    private List<SiparişÜrünü> siparişÜrünleri;

    @EJB
    private SiparişFacadeLocal siparişFacade;

    //Temel  Sipariş İşlemleri
    public void siparişEkle() {
        siparişFacade.siparişEkle(sipariş);
    }

    public void siparişGüncelle() {
        siparişFacade.siparişGüncelle(sipariş);
    }

    public void siparişSil(Sipariş s) {

        siparişFacade.siparişSil(s);
    }

    public void siparişSilId(Long siparisId) { // id ye göre sipariş siler
        siparişFacade.siparişUrunleriSil(siparisId);
        siparişFacade.odemeSilBySiparisId(siparisId); // önce ödeme siler
        siparişFacade.siparişSilId(siparisId);

    }

    public void siparisVeSiparisÜrünleriSil(Long siparisId){ // sipariş ve ürünleri aynı anda siler
        // 1. önce sipariş ürünleri sil
        siparişFacade.siparişUrunleriSil(siparisId);

        // 2. sonra siparişi sil
        siparişFacade.siparişSilId(siparisId);

    }



    public void siparişleriGetir() {
        siparişler = siparişFacade.siparişListe();
    }

    public void siparişUrunleriSil(Long siparisId) { // sipariş ürünlerini siler
        siparişFacade.siparişUrunleriSil(siparisId);
    }


    public void kullanıcıSiparişleri(Long kullanıcıId){
        siparişler=siparişFacade.kullanıcıSiparişleri(kullanıcıId);
    }

    public void siparişGetir(Long siparişId){ // tek bi siparişi bulur
        sipariş=siparişFacade.siparişIdBul(siparişId);
    }

    public void siparişUrunleriniGetir(Long siparisId) { // siparişÜrünlerini getirir
        siparişÜrünleri = siparişFacade.siparişUrunleriniGetir(siparisId);
    }


    // Satın Alım İşlemleri
    public void checkout(Kullanıcı kullanıcı, Sepet sepet){ // Sepetteki tüm ürünleri alır
        siparişFacade.checkout(kullanıcı);
    }

    public void direktSatınAl(Kullanıcı kullanıcı, Entity.Kitap kitap, int adet) { //
        siparişFacade.direktSatınAl(kullanıcı, kitap, adet);
    }

    public void tekUrunSipariseCevir(Long sepetUrunuId) { // tek bir ürün alınır sepetten
        siparişFacade.tekUrunSipariseCevir(sepetUrunuId);
    }



    // getter setterlar
    public List<Sipariş> getSiparişler() {
        return siparişler;
    }

    public void setSiparişler(List<Sipariş> siparişler) {
        this.siparişler = siparişler;
    }

    public Sipariş getSipariş() {
        return sipariş;
    }

    public void setSipariş(Sipariş sipariş) {
        this.sipariş = sipariş;
    }

    public List<SiparişÜrünü> getSiparişÜrünleri() {
        return siparişÜrünleri;
    }

    public void setSiparişÜrünleri(List<SiparişÜrünü> siparişÜrünleri) {
        this.siparişÜrünleri = siparişÜrünleri;
    }
}
