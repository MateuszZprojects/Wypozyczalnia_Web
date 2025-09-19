package controler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;


//Dodanie osob do repozytorium na samym poczatku
@Component
public class DataLoader implements ApplicationRunner {

    private GraRepository graRepository;
    private KlientRepository klientRepository;
    private WydarzenieRepository wydarzenieRepository;
    private WydawcaRepository wydawcaRepository;
    private WypozyczenieRepository wypozyczenieRepository;


    @Autowired
    public DataLoader(GraRepository graRepository, KlientRepository klientRepository,
    WydarzenieRepository wydarzenieRepository, WydawcaRepository wydawcaRepository, WypozyczenieRepository wypozyczenieRepository) {
        this.graRepository = graRepository;
        this.klientRepository = klientRepository;
        this.wydarzenieRepository = wydarzenieRepository;
        this.wydawcaRepository = wydawcaRepository;
        this.wypozyczenieRepository = wypozyczenieRepository;
    }

    public void run(ApplicationArguments args) {

        //gry
        graRepository.save(new Gra("Frogi",2,5,15,25,4,15.00,5.00,1.0,"Rebel"));

        //klient
        klientRepository.save(new Klient("Jan","Nowak","05.04.1997","543159764","jnowak@wp.pl","Krosno","38-400","Lwowska","24"));

        //wydarzenia
        wydarzenieRepository.save(new Wydarzenie("Lokal","0.0.0","Krosno","38-400","Lewakowskiego","18b"));

        //wydawca
        wydawcaRepository.save(new Wydawca("Rebel"));

        //wypozyczenia
        wypozyczenieRepository.save(new Wypozyczenie("2023-01-26","2023-01-29",1,"Frogi",25.00));
        wypozyczenieRepository.save(new Wypozyczenie("2023-01-30",null,1,"Frogi",25.00));

      }
}