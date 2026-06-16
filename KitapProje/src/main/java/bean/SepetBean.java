package bean;

import Entity.Kitap;
import Entity.Kullanıcı;
import Entity.Sepet;
import Entity.SepetÜrünü;
import facadeLocal.KullanıcıFacadeLocal;
import facadeLocal.SiparişFacadeLocal;
import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class SepetBean implements Serializable {
    private Sepet sepet;
    private List<SepetÜrünü> sepetÜrünleri;

    @EJB
    private KullanıcıFacadeLocal kullanıcıFacade;

    @EJB
    private SiparişFacadeLocal siparişFacade;

    //kullanıcı facade
    public void sepeteEkle(Long kullanıcıId, Kitap kitap,int adet){ // sepete ürün ekler
        kullanıcıFacade.sepeteUrunEkle(kullanıcıId,kitap,adet);
    }

    public void sepetGetir(Long kullanıcıId){ // sepeti getirir
        sepet=kullanıcıFacade.sepetGetir(kullanıcıId);
    }

    public void sepetÜrünleriListele(Long kullaniciId) { // sepet ürünlerini listeler
        sepetÜrünleri = kullanıcıFacade.sepetUrunleriniGetir(kullaniciId);
    }

    public void ürünSil(Long ürünId){ // sepetten ürün siler
        kullanıcıFacade.sepettenUrunSil(ürünId);
    }

    public void sepetTemizle(Long kullanıcıId){
        kullanıcıFacade.sepetTemizle(kullanıcıId);
    }


    // sipariş facade

    public void checkout(Kullanıcı kullanıcı){ // siparişe çevir
        siparişFacade.checkout(kullanıcı);
    }

    public void tekUrunSipariseCevir(Long sepetUrunuId) {
        siparişFacade.tekUrunSipariseCevir(sepetUrunuId);
    }


    // getter setterlar
    public Sepet getSepet() {
        if(sepet==null){
            sepet=new Sepet();
        }
        return sepet;
    }

    public void setSepet(Sepet sepet) {
        this.sepet = sepet;
    }

    public List<SepetÜrünü> getSepetUrunleri() {
        return sepetÜrünleri;
    }

    public void setSepetUrunleri(List<SepetÜrünü> sepetUrunleri) { // kullanmayabilrisin
        this.sepetÜrünleri = sepetUrunleri;
    }
}
