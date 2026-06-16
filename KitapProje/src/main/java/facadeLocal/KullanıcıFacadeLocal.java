package facadeLocal;

import Entity.Kitap;
import Entity.Kullanıcı;
import Entity.Sepet;
import Entity.SepetÜrünü;
import jakarta.ejb.Local;
import java.util.List;

@Local
public interface KullanıcıFacadeLocal {
    void kullanıcıEkle(Kullanıcı varlık);
    void kullaniciSilId(Long id);
    Kullanıcı kullanıcıGüncelle(Kullanıcı varlık);
    void kullanıcıSil(Kullanıcı varlık);
    List<Kullanıcı> kullanıcıListe();
    Kullanıcı girişYap(String email,String password);
    Kullanıcı kullanıcıIdBul(Long id);
    List<Kullanıcı> kullanıcıIsimBul(String ad); // arayüz için

    void kullaniciSiparisleriniSil(Long kullaniciId); // kullanıcı siparişlerini sil

     void kullaniciOdemeleriniSil(Long kullaniciId);

     void kullaniciSiparisUrunleriniSil(Long kullaniciId);

    // sepet işlemleri
     void sepetOlustur(Kullanıcı kullanıcı);
     Sepet sepetGetir(Long kullaniciId);
    void kullaniciSepetleriniSil(Long kullaniciId);

     void sepeteUrunEkle(Long kullaniciId, Kitap kitap, int adet);
     void sepettenUrunSil(Long urunId);
     void sepetTemizle(Long kullaniciId);
     List<SepetÜrünü> sepetUrunleriniGetir(Long kullaniciId); // sepetteki ürünleri listeler
}
