package facade;

import Entity.Kategori;
import facadeLocal.KategoriFacadeLocal;
import jakarta.ejb.Stateless;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

import java.util.List;

@Stateless
public class KategoriFacade extends AbstractFacade implements KategoriFacadeLocal {

    @Override
    public void kategoriEkle(Kategori varlık) {
        this.entityManager.persist(varlık);
        this.entityManager.flush();
    }

    @Override
    public Kategori kategoriGüncelle(Kategori varlık) {
        this.entityManager.merge(varlık);
        this.entityManager.flush();
        return varlık;
    }

    @Override
    public void kategoriSil(Kategori varlık) {
        Kategori merged=this.entityManager.merge(varlık);
        this.entityManager.remove(merged);
    }

    @Override
    public List<Kategori> kategoriListe() {
        CriteriaBuilder cb = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Kategori> cq = cb.createQuery(Kategori.class);
        Root<Kategori> root = cq.from(Kategori.class);

        cq.select(root);

        TypedQuery<Kategori> query = this.entityManager.createQuery(cq);

        return query.getResultList();
    }

    @Override
    public List<Kategori> kategoriIsımBul(String ad) {
        CriteriaBuilder cb = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Kategori> cq = cb.createQuery(Kategori.class);
        Root<Kategori> root = cq.from(Kategori.class);

        cq.where(
                cb.like(
                        cb.lower(root.get("kategoriAdi")),
                        "%" + ad.toLowerCase() + "%"
                )
        );

        return this.entityManager.createQuery(cq).getResultList();

    }

    @Override
    public Kategori kategoriIdBul(Long id) {
        return this.entityManager.find(Kategori.class, id);
    }
}
