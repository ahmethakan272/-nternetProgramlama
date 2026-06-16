package facade;

import Entity.*;
import enums.OdemeDurumEnum;
import enums.SiparisDurumEnum;
import facadeLocal.SiparişFacadeLocal;
import jakarta.ejb.Stateless;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Stateless
public class SiparişFacade extends AbstractFacade implements SiparişFacadeLocal {

    @Override
    public void siparişEkle(Sipariş varlık) { // gerekmeyebilir
        this.entityManager.persist(varlık);
        this.entityManager.flush();
    }

    @Override
    public Sipariş siparişGüncelle(Sipariş varlık) { // gerekmeyebilir
        this.entityManager.merge(varlık);
        this.entityManager.flush();
        return varlık;
    }

    @Override
    public void siparişSil(Sipariş varlık) {
        Sipariş merged=this.entityManager.merge(varlık);
        this.entityManager.remove(merged);
    }



    @Override
    public void siparişSilId(Long siparisId) { // id sine göre sil daha etkili olur arayüzde

        Sipariş siparis = entityManager.find(Sipariş.class, siparisId);
            entityManager.remove(siparis);

    }

    @Override
    public List<Sipariş> siparişListe() { // ayarla

        CriteriaBuilder cb = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Sipariş> cq = cb.createQuery(Sipariş.class);
        Root<Sipariş> root = cq.from(Sipariş.class);

        CriteriaQuery<Sipariş> all = cq.select(root);

        TypedQuery<Sipariş> q = this.entityManager.createQuery(all);

        return q.getResultList();
    }

    @Override
    public Sipariş siparişIdBul(Long id) {
        return this.entityManager.find(Sipariş.class, id);
    }

    @Override
    public List<Sipariş> kullanıcıSiparişleri(Long id) { // geçmiş siparişler

        CriteriaBuilder cb = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Sipariş> cq = cb.createQuery(Sipariş.class);
        Root<Sipariş> root = cq.from(Sipariş.class);

        cq.where(
                cb.equal(root.get("kullanıcı").get("kullaniciId"), id)
        );

        CriteriaQuery<Sipariş> all = cq.select(root);

        TypedQuery<Sipariş> q = this.entityManager.createQuery(all);

        return q.getResultList();
    }



    @Override
    public List<SiparişÜrünü> siparişUrunleriniGetir(Long siparisId) {

        CriteriaBuilder cb = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<SiparişÜrünü> cq = cb.createQuery(SiparişÜrünü.class);
        Root<SiparişÜrünü> root = cq.from(SiparişÜrünü.class);

        cq.where(
                cb.equal(root.get("sipariş").get("siparisId"), siparisId) // kontrol et
        );

        return this.entityManager.createQuery(cq).getResultList();
    }

    @Override
    public void siparişUrunleriSil(Long siparisId) {  // siparişÜrünlerini siler
        entityManager.createQuery(
                        "DELETE FROM SiparişÜrünü s WHERE s.sipariş.siparisId = :id")
                .setParameter("id", siparisId)
                .executeUpdate();

    }


    // Satın Alım İşlemleri
    @Override
    public void direktSatınAl(Kullanıcı kullanıcı, Kitap kitap, int adet) { // kullanıcı direk satın alır

        // 1. Sipariş oluştur
        Sipariş siparis = new Sipariş();
        siparis.setKullanıcı(kullanıcı);
        siparis.setSiparisTarihi(LocalDateTime.now());
        siparis.setDurum(SiparisDurumEnum.TESLIMEDILDI);
        siparis.setToplamFiyat(kitap.getFiyat());

        entityManager.persist(siparis);
        entityManager.flush();

        // 2. SiparişÜrünü oluştur
        SiparişÜrünü urun = new SiparişÜrünü();
        urun.setSipariş(siparis);
        urun.setKitap(kitap);
        urun.setMiktar(adet);
        urun.setFiyat(kitap.getFiyat()); // kitap fiyatını al

        entityManager.persist(urun);

        // 3. Ödeme oluştur
        Ödeme odeme = new Ödeme();
        odeme.setSipariş(siparis);
        odeme.setOdemeTarihi(LocalDateTime.now());
        odeme.setDurum(OdemeDurumEnum.ODENDI);

        entityManager.persist(odeme);
    }

    @Override
    public void checkout(Kullanıcı kullanıcı) { // sepetteki tüm ürünleri al

        // 1. Sipariş
        Sipariş siparis = new Sipariş();
        siparis.setKullanıcı(kullanıcı);
        siparis.setSiparisTarihi(LocalDateTime.now());
        siparis.setDurum(SiparisDurumEnum.TESLIMEDILDI);

        entityManager.persist(siparis);
        entityManager.flush();

        // 🔥 TOPLAM FİYAT (BIGDECIMAL)
        BigDecimal toplamFiyat = BigDecimal.ZERO;

        // 2. Sepet ürünleri
        List<SepetÜrünü> sepetUrunleri = entityManager.createQuery(
                        "SELECT s FROM SepetÜrünü s WHERE s.sepet.kullanıcı.kullaniciId = :id",
                        SepetÜrünü.class)
                .setParameter("id", kullanıcı.getKullaniciId())
                .getResultList();

        // 3. Sipariş ürünleri
        for (SepetÜrünü su : sepetUrunleri) {

            BigDecimal fiyat = su.getKitap().getFiyat();
            BigDecimal miktar = BigDecimal.valueOf(su.getMiktar());

            // 🔥 toplam hesap
            toplamFiyat = toplamFiyat.add(fiyat.multiply(miktar));

            SiparişÜrünü siparisUrunu = new SiparişÜrünü();
            siparisUrunu.setSipariş(siparis);
            siparisUrunu.setKitap(su.getKitap());
            siparisUrunu.setMiktar(su.getMiktar());
            siparisUrunu.setFiyat(fiyat);

            entityManager.persist(siparisUrunu);
        }

        // 🔥 SİPARİŞE TOPLAM FİYAT YAZ
        siparis.setToplamFiyat(toplamFiyat);

        // 4. ödeme
        Ödeme odeme = new Ödeme();
        odeme.setSipariş(siparis);
        odeme.setOdemeTarihi(LocalDateTime.now());
        odeme.setDurum(OdemeDurumEnum.ODENDI);

        entityManager.persist(odeme);

        // 5. sepet temizle
        entityManager.createQuery(
                        "DELETE FROM SepetÜrünü s WHERE s.sepet.kullanıcı.kullaniciId = :id")
                .setParameter("id", kullanıcı.getKullaniciId())
                .executeUpdate();
    }

    @Override
    public void tekUrunSipariseCevir(Long sepetUrunuId) { // tek bir ürün alınır sepetten

        SepetÜrünü su = this.entityManager.find(SepetÜrünü.class, sepetUrunuId);

        if (su == null) {
            return;
        }

        Sipariş siparis = new Sipariş();
        siparis.setSiparisTarihi(LocalDateTime.now());
        siparis.setKullanıcı(su.getSepet().getKullanıcı());
        siparis.setDurum(SiparisDurumEnum.TESLIMEDILDI);
        siparis.setToplamFiyat(su.getKitap().getFiyat()); // kitap fiyatını aktar

        this.entityManager.persist(siparis);

        SiparişÜrünü siparisUrunu = new SiparişÜrünü();
        siparisUrunu.setSipariş(siparis);
        siparisUrunu.setKitap(su.getKitap());
        siparisUrunu.setMiktar(su.getMiktar());
        siparisUrunu.setFiyat(su.getKitap().getFiyat());

        this.entityManager.persist(siparisUrunu);

        // ödeme (opsiyonel ama doğru mimari)
        Ödeme odeme = new Ödeme();
        odeme.setSipariş(siparis);
        odeme.setOdemeTarihi(LocalDateTime.now());
        odeme.setDurum(OdemeDurumEnum.ODENDI);

        this.entityManager.persist(odeme);

        this.entityManager.remove(su);
    }

    @Override
    public void odemeSilBySiparisId(Long siparisId) {
        entityManager.createQuery(
                        "DELETE FROM Ödeme o WHERE o.sipariş.siparisId = :id")
                .setParameter("id", siparisId)
                .executeUpdate();
    }
}
