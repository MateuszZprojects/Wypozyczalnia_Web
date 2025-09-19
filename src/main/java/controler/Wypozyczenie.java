package controler;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Wypozyczenie {

    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    private Long id;

    private String data_wypozyczenia;
    private String doddana;
    private int id_klienta;
    private String nazwa_gry;
    private double koszt;
    private boolean usun;



    public Wypozyczenie(){
        this.data_wypozyczenia = "";
        this.doddana = null;
        this.id_klienta = 0;
        this.nazwa_gry = "";
        this.koszt = 0.0;
        this.usun=false;
    }


    public Wypozyczenie(String data_out, int klient, String gra) {
        this.data_wypozyczenia = data_out;
        this.doddana = null;
        this.id_klienta = klient;
        this.nazwa_gry = gra;
        this.usun=false;
    }

    public Wypozyczenie(String data_out, int klient, String gra, double koszt) {
        this.data_wypozyczenia = data_out;
        this.doddana = null;
        this.id_klienta = klient;
        this.nazwa_gry = gra;
        this.koszt = koszt;
        this.usun=false;
    }

    public Wypozyczenie(String data_out, String data_in, int klient, String gra, double koszt) {
        this.data_wypozyczenia = data_out;
        this.doddana = data_in;
        this.id_klienta = klient;
        this.nazwa_gry = gra;
        this.koszt = koszt;
        this.usun=false;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getData_wypozyczenia() {        return data_wypozyczenia;    }
    public void setData_wypozyczenia(String data_wypozyczenia) {        this.data_wypozyczenia = data_wypozyczenia;    }

    public String getDoddana() {        return doddana;    }
    public void setDoddana(String doddana) {        this.doddana = doddana;    }

    public int getId_klienta() {        return id_klienta;    }
    public void setId_klienta(int id_klienta) {        this.id_klienta = id_klienta;    }

    public String getNazwa_gry() {        return nazwa_gry;    }
    public void setNazwa_gry(String nazwa_gry) {        this.nazwa_gry = nazwa_gry;    }

    public double getKoszt() {        return koszt;    }
    public void setKoszt(double koszt) {        this.koszt = koszt;    }

    public boolean isUsun() {        return usun;    }
    public void setUsun(boolean usun) {        this.usun = usun;    }
}

