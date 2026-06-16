package facadeLocal;

import Entity.*;
import jakarta.ejb.Local;

import java.util.List;

@Local
public interface SiparişFacadeLocal {
    void siparişEkle(Sipariş varlık);
    Sipariş siparişGüncelle(Sipariş varlık);
    void siparişSil(Sipariş varlık);
    List<Sipariş> siparişListe();

    Sipariş siparişIdBul(Long id);
    List<Sipariş> kullanıcıSiparişleri(Long id); // bura kullanıcı ismide olabilir


    List<SiparişÜrünü> siparişUrunleriniGetir(Long siparisId); // sipariş ürünlerini listeler
    void siparişUrunleriSil(Long siparisId);
    void siparişSilId(Long siparisId);


    // Satın alma işlemleri
    void direktSatınAl(Kullanıcı kullanıcı, Kitap kitap, int adet);
    public void checkout(Kullanıcı kullanıcı);
    void tekUrunSipariseCevir(Long sepetUrunuId);
    void odemeSilBySiparisId(Long siparisId);
}
