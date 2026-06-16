package bean;

import Entity.Kullanıcı;
import facadeLocal.KullanıcıFacadeLocal;
import jakarta.ejb.EJB;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;

@Named
@ViewScoped
public class GirişBean implements Serializable {

    private Kullanıcı kullanıcı;

    @EJB
    private KullanıcıFacadeLocal kullanıcıFacade;

    @Inject
    FacesContext facesContext;

    // LOGIN
    public String girişYap() {

        String email = kullanıcı.getEmail() != null ? kullanıcı.getEmail().trim() : null;
        String şifre = kullanıcı.getSifre();

        Kullanıcı k = kullanıcıFacade.girişYap(email, şifre);

        if (k != null) {
            FacesContext.getCurrentInstance().getExternalContext().getSessionMap().put("kullanıcı", k);
            return "/panel/index.xhtml?faces-redirect=true";
        }
        else {
            FacesMessage msg = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Login failed", "Email veya parola hatali.");
            facesContext.addMessage(null, msg);
            return null;
        }
    }

    public String cıkısYap() {

        FacesContext.getCurrentInstance()
                .getExternalContext()
                .invalidateSession(); // session sil

        return "/login.xhtml?faces-redirect=true";
    }

    // GETTER - SETTER
    public Kullanıcı getKullanıcı() {
        if (kullanıcı == null) {
            kullanıcı = new Kullanıcı();
        }
        return kullanıcı;
    }

    public void setKullanıcı(Kullanıcı kullanıcı) {
        this.kullanıcı = kullanıcı;
    }
}