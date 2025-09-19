package controler;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Transactional
public interface GraRepository extends JpaRepository<Gra, Long> {

    List<Gra> findByWypozyczonaIsFalseAndUsunIsFalse();

    List<Gra> findByWypozyczonaIsTrueAndUsunIsFalse();

    List<Gra> findByUsunIsFalse();


    @Modifying
    @Query("update Gra g set g.usun = true where g.id = :id")
    void usunGre(@Param("id") Long id);
    @Modifying
    @Query("update Gra g set g.wypozyczona = true where g.id = :id")
    void wypoczyczGre(@Param("id") Long id);

    @Modifying
    @Query("update Gra g set g.wypozyczona = false where g.id = :id")
    void zwrocGre(@Param("id") Long id);

  //  List<Wypozyczenie> findByValueINGreaterThanAndValueINLessThan(double ValueIN1, double ValueIN2);

 //   @Query("select walutaIN, sum(prowizja) from Operacja group by  walutaIN")
  //  List<Tuple> SumProwizja();
}
