package controler;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Wydawca {

    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    private Long id;

  private String nazwa_wydawcy;
  private boolean usun;

    public Wydawca(){
       this.nazwa_wydawcy="";
       this.usun=false;
    }

    public Wydawca(String nazwa) {
        this.nazwa_wydawcy=nazwa;
        this.usun=false;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getNazwa_wydawcy() {        return nazwa_wydawcy;    }
    public void setNazwa_wydawcy(String nazwa_wydawcy) {        this.nazwa_wydawcy = nazwa_wydawcy;    }

    public boolean isUsun() {        return usun;    }
    public void setUsun(boolean usun) {        this.usun = usun;    }
}

