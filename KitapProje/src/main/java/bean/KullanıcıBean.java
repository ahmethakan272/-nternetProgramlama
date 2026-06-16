package bean;


import Entity.Kullanıcı;
import enums.RolEnum;

import facadeLocal.KullanıcıFacadeLocal;
import jakarta.ejb.EJB;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class KullanıcıBean implements Serializable {
    private Kullanıcı kullanıcı;
    private List<Kullanıcı> kullanıcılar;

    @EJB
    private KullanıcıFacadeLocal kullanıcıFacade;

    public void clearForm(){
        kullanıcı=new Kullanıcı();
    }

    public void kullanıcıEkle(){
        kullanıcı.setRol(RolEnum.KULLANICI);
        kullanıcıFacade.kullanıcıEkle(kullanıcı);
        clearForm();
    }

    public void kullanıcıGüncelle(){

        kullanıcıFacade.kullanıcıGüncelle(kullanıcı);
    }

 /*   public String kullanıcıSil(Kullanıcı kullanıcı){

        kullanıcıFacade.sepetTemizle();
        kullanıcıFacade.kullanıcıSepetleriniSil(kullanıcı);

        kullanıcıFacade.kullanıcıSil(kullanıcı);

        FacesContext.getCurrentInstance()
                .getExternalContext()
                .invalidateSession();

        return "/login.xhtml?faces-redirect=true";
    } */

    public void kullaniciSil(Long id) {

        // 1.sepet ürünleri sil
        kullanıcıFacade.sepetTemizle(id);

        // 2. sepet sil
        kullanıcıFacade.kullaniciSepetleriniSil(id);

        // 3. ödemeler sil
        kullanıcıFacade.kullaniciOdemeleriniSil(id);

        // 4. sipariş ürünleri sil
        kullanıcıFacade.kullaniciSiparisUrunleriniSil(id);

        // 5. siparişleri sil
        kullanıcıFacade.kullaniciSiparisleriniSil(id);

        // 6. kullanıcı sil
        kullanıcıFacade.kullaniciSilId(id);

        FacesContext.getCurrentInstance() // session içi temizle
                .getExternalContext()
                .invalidateSession();
    }



    public void formDoldur(Kullanıcı k){
        this.kullanıcı=k;
    }

    public List<Kullanıcı> getKullanıcılar() { // listele
        kullanıcılar=kullanıcıFacade.kullanıcıListe();
        return kullanıcılar;
    }

    public Kullanıcı getKullanıcı() {
        if (kullanıcı == null) {
            kullanıcı = new Kullanıcı();
        }
        return kullanıcı;
    }

    public void setKullanıcı(Kullanıcı kullanıcı) {
        this.kullanıcı = kullanıcı;
    }

    public List<Kullanıcı> getKullanıcılarList() { // buna gerek yok
        return kullanıcılar;
    }

    public void setKullanıcılar(List<Kullanıcı> kullanıcılar) {
        this.kullanıcılar = kullanıcılar;
    }

    public void ara(String ad) { // admin için
        kullanıcılar = kullanıcıFacade.kullanıcıIsimBul(ad);
    }

}
