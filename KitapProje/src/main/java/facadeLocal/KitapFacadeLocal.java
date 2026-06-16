package facadeLocal;

import Entity.Kategori;
import Entity.Kitap;
import jakarta.ejb.Local;

import java.util.List;

@Local
public interface KitapFacadeLocal {
    void kitapEkle(Kitap varlık);
    Kitap kitapGüncelle(Kitap varlık);
    void kitapSil(Kitap kitap);
    List<Kitap> kitapListe();

    Kitap kitapIdBul(Long id); // sistem için
    List<Kitap> kitapIsimBul(String ad); // arayüz için

    List<Kitap> kategoriyeGoreListe(Kategori kategori); // kategoriyo göre aramak için
    List<Kitap> kategoriyeGoreListele(Long kategoriId);
}
