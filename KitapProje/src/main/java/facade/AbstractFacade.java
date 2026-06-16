package facade;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.Locale;

@Stateless
public abstract class AbstractFacade {
    @PersistenceContext(unitName = "kitapproje") // persistence.xml in adını ver
    protected EntityManager entityManager;
    protected static final Locale TURKISH=Locale.forLanguageTag("tr");


}
