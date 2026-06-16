package Entity;


import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
public class Sepet implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long sepetId;
    private LocalDateTime createdAt;

    public Sepet() {
    }

    public Sepet(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Long getSepetId() {
        return sepetId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @OneToOne
    @JoinColumn(name = "kullanıcıId")
    private Kullanıcı kullanıcı;

    public Kullanıcı getKullanıcı() {
        return kullanıcı;
    }

    public void setKullanıcı(Kullanıcı kullanıcı) {
        this.kullanıcı = kullanıcı;
    }


}
