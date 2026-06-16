package facade;

import Entity.Kategori;
import Entity.Kitap;

import facadeLocal.KitapFacadeLocal;
import jakarta.ejb.Stateless;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

import java.util.List;

@Stateless
public class KitapFacade extends AbstractFacade implements KitapFacadeLocal {

    @Override
    public void kitapEkle(Kitap varlık) {
        this.entityManager.persist(varlık);
        this.entityManager.flush();
    }

    @Override
    public Kitap kitapGüncelle(Kitap varlık) {
        this.entityManager.merge(varlık);
        this.entityManager.flush();
        return varlık;
    }

    @Override
    public void kitapSil(Kitap varlık) {
        Kitap merged=this.entityManager.merge(varlık);
        this.entityManager.remove(merged);
    }

    @Override
    public List<Kitap> kitapListe() {
        CriteriaBuilder cb = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Kitap> cq = cb.createQuery(Kitap.class);
        Root<Kitap> root = cq.from(Kitap.class);

        cq.select(root);

        TypedQuery<Kitap> query = this.entityManager.createQuery(cq);

        return query.getResultList();
    }

    @Override
    public Kitap kitapIdBul(Long id) {

        return this.entityManager.find(Kitap.class, id);
    }

    @Override
    public List<Kitap> kitapIsimBul(String ad) {
        CriteriaBuilder cb = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Kitap> cq = cb.createQuery(Kitap.class);
        Root<Kitap> root = cq.from(Kitap.class);

        cq.where(
                cb.like(
                        cb.lower(root.get("baslik")),
                        "%" + ad.toLowerCase() + "%"
                )
        );

        return this.entityManager.createQuery(cq).getResultList();
    }

    @Override
    public List<Kitap> kategoriyeGoreListe(Kategori kategori) {
        CriteriaBuilder cb = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Kitap> cq = cb.createQuery(Kitap.class);
        Root<Kitap> root = cq.from(Kitap.class);

        cq.where(
                cb.equal(root.get("kategori"), kategori)
        );

        return this.entityManager.createQuery(cq).getResultList();

    }

    @Override
    public List<Kitap> kategoriyeGoreListele(Long kategoriId) {

        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Kitap> cq = cb.createQuery(Kitap.class);
        Root<Kitap> root = cq.from(Kitap.class);

        cq.where(
                cb.equal(root.get("kategori").get("kategoriId"), kategoriId)
        );

        return entityManager.createQuery(cq).getResultList();
    }
}
