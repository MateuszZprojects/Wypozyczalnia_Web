package controler;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.Tuple;

@Transactional
public interface WypozyczenieRepository extends JpaRepository<Wypozyczenie, Long> {

    List<Wypozyczenie> findByDoddanaIsNull();
    List<Wypozyczenie> findByUsunIsFalse();

    @Modifying
    @Query("update Wypozyczenie w set w.usun = true where w.id = :id")
    void usunWypozyczenie(@Param("id") Long id);

    @Modifying
    @Query("update Wypozyczenie w set w.doddana = :data where w.id = :id")
    void oddajGre(@Param("id") Long id, @Param("data") String data);

  //  List<Wypozyczenie> findByValueINGreaterThanAndValueINLessThan(double ValueIN1, double ValueIN2);

 //   @Query("select walutaIN, sum(prowizja) from Operacja group by  walutaIN")
  //  List<Tuple> SumProwizja();
}
