package facadeLocal;

import Entity.Kategori;
import jakarta.ejb.Local;

import java.util.List;

@Local
public interface KategoriFacadeLocal {
    void kategoriEkle(Kategori varlık);
    Kategori kategoriGüncelle(Kategori varlık);
    void kategoriSil(Kategori varlık);
    List<Kategori> kategoriListe();

    List<Kategori> kategoriIsımBul(String ad);
    Kategori kategoriIdBul(Long id);
}
