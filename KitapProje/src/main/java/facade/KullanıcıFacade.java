package facade;

import Entity.Kitap;
import Entity.Kullanıcı;
import Entity.Sepet;
import Entity.SepetÜrünü;
import facadeLocal.KullanıcıFacadeLocal;
import jakarta.ejb.Stateless;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaDelete;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

import java.util.List;

@Stateless
public class KullanıcıFacade extends AbstractFacade implements KullanıcıFacadeLocal {

    // Kullanıcı Crud
    @Override
    public void kullanıcıEkle(Kullanıcı varlık) { // sepet burda oluşturulabilir
        this.entityManager.persist(varlık);
        this.entityManager.flush();

        //  kullanıcı ile birlikte sepet oluşur
        Sepet sepet = new Sepet();
        sepet.setKullanıcı(varlık);

        this.entityManager.persist(sepet);
    }

    @Override
    public Kullanıcı kullanıcıGüncelle(Kullanıcı varlık) {
        this.entityManager.merge(varlık);
        this.entityManager.flush();
        return varlık;
    }

    @Override
    public void kullanıcıSil(Kullanıcı varlık) {
        Kullanıcı merged=this.entityManager.merge(varlık);
        this.entityManager.remove(merged);
    }

    @Override
    public void kullaniciSilId(Long id) {

        Kullanıcı kullanici = entityManager.find(Kullanıcı.class, id);

        if (kullanici != null) {
            entityManager.remove(kullanici);
        }
    }

    @Override
    public List<Kullanıcı> kullanıcıListe() {
        CriteriaBuilder cb = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Kullanıcı> cq = cb.createQuery(Kullanıcı.class);
        Root<Kullanıcı> root = cq.from(Kullanıcı.class);

        CriteriaQuery<Kullanıcı> all = cq.select(root);

        TypedQuery<Kullanıcı> q = this.entityManager.createQuery(all);

        return q.getResultList();
    }

    // kullanıcı işlemleri
    @Override
    public Kullanıcı girişYap(String email, String password) {
        CriteriaBuilder cb = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Kullanıcı> cq = cb.createQuery(Kullanıcı.class);
        Root<Kullanıcı> root = cq.from(Kullanıcı.class);

        cq.where(
                cb.equal(root.get("email"), email),
                cb.equal(root.get("sifre"), password)
        );

        CriteriaQuery<Kullanıcı> all = cq.select(root);

        TypedQuery<Kullanıcı> q = this.entityManager.createQuery(all);

        List<Kullanıcı> found = q.getResultList(); // sonucu çekiyo

        if (found.isEmpty()) {
            return null;
        } else {
            return found.getFirst();
        }
    }


    @Override
    public Kullanıcı kullanıcıIdBul(Long id) {
        return this.entityManager.find(Kullanıcı.class, id);
    }

    @Override
    public List<Kullanıcı> kullanıcıIsimBul(String ad) {
        CriteriaBuilder cb = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Kullanıcı> cq = cb.createQuery(Kullanıcı.class);
        Root<Kullanıcı> root = cq.from(Kullanıcı.class);

        cq.where(
                cb.like(
                        cb.lower(root.get("kullaniciAdi")),
                        "%" + ad.toLowerCase() + "%"
                )
        );

        TypedQuery<Kullanıcı> query = this.entityManager.createQuery(cq);

        return query.getResultList();
    }


    // Sepet İşlemleri
    @Override
    public void sepetOlustur(Kullanıcı kullanıcı) {
        Sepet sepet = new Sepet();
        sepet.setKullanıcı(kullanıcı);

        this.entityManager.persist(sepet);
    }


    @Override
    public void kullaniciSepetleriniSil(Long kullaniciId) {

        entityManager.createQuery(
                        "DELETE FROM Sepet s WHERE s.kullanıcı.kullaniciId = :id")
                .setParameter("id", kullaniciId) // :id boş kutu placeholder o boş kutu doldururlur
                .executeUpdate();
    }

    @Override
    public void kullaniciSiparisleriniSil(Long kullaniciId) { // kullanıcının siparişlerini sil

        Query q = entityManager.createQuery(
                "DELETE FROM Sipariş s WHERE s.kullanıcı.kullaniciId = :id"
        );

        q.setParameter("id", kullaniciId);
        q.executeUpdate();
    }

    @Override
    public void kullaniciSiparisUrunleriniSil(Long kullaniciId) {

        Query q = entityManager.createQuery(
                "DELETE FROM SiparişÜrünü su " +
                        "WHERE su.sipariş.kullanıcı.kullaniciId = :id"
        );

        q.setParameter("id", kullaniciId);
        q.executeUpdate();
    }

    @Override
    public void kullaniciOdemeleriniSil(Long kullaniciId) {

        Query q = entityManager.createQuery(
                "DELETE FROM Ödeme o WHERE o.sipariş.kullanıcı.kullaniciId = :id"
        );

        q.setParameter("id", kullaniciId);
        q.executeUpdate();
    }

    @Override
    public Sepet sepetGetir(Long kullaniciId) { // kaldırılabilir

        CriteriaBuilder cb = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Sepet> cq = cb.createQuery(Sepet.class);
        Root<Sepet> root = cq.from(Sepet.class);

        cq.where(
                cb.equal(root.get("kullanıcı").get("kullaniciId"), kullaniciId)
        );

        CriteriaQuery<Sepet> all = cq.select(root);

        TypedQuery<Sepet> q = this.entityManager.createQuery(all);

        return q.getSingleResult();
    }

    @Override
    public void sepeteUrunEkle(Long kullaniciId, Kitap kitap, int adet) {

        Sepet sepet = sepetGetir(kullaniciId);

        SepetÜrünü urun = new SepetÜrünü();
        urun.setKitap(kitap);
        urun.setMiktar(adet);
        urun.setSepet(sepet);

        this.entityManager.persist(urun);
    }

    @Override
    public void sepettenUrunSil(Long urunId) {

        SepetÜrünü urun = this.entityManager.find(SepetÜrünü.class, urunId);

        if (urun != null) {
            this.entityManager.remove(urun);
        }
    }

    @Override
    public List<SepetÜrünü> sepetUrunleriniGetir(Long kullaniciId) {

        Sepet sepet = sepetGetir(kullaniciId);

        CriteriaBuilder cb = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<SepetÜrünü> cq = cb.createQuery(SepetÜrünü.class);
        Root<SepetÜrünü> root = cq.from(SepetÜrünü.class);

        cq.where(
                cb.equal(root.get("sepet").get("sepetId"), sepet.getSepetId()) // kontrol et
        );

        return this.entityManager.createQuery(cq).getResultList();
    }

    @Override
    public void sepetTemizle(Long kullaniciId) {

        Sepet sepet = sepetGetir(kullaniciId);

        CriteriaBuilder cb = this.entityManager.getCriteriaBuilder();
        CriteriaDelete<SepetÜrünü> cd = cb.createCriteriaDelete(SepetÜrünü.class);
        Root<SepetÜrünü> root = cd.from(SepetÜrünü.class);

        cd.where(
                cb.equal(root.get("sepet").get("sepetId"), sepet.getSepetId())
        );

        this.entityManager.createQuery(cd).executeUpdate();
    }
}
