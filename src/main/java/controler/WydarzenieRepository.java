package controler;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface WydarzenieRepository extends JpaRepository<Wydarzenie, Long> {

    List<Wydarzenie> findByUsunIsFalse();
    @Modifying
    @Query("update Wydarzenie w set w.usun = false where w.id = :id")
    void usunWydarzenie(@Param("id") Long id);
  //  List<Wypozyczenie> findByValueINGreaterThanEqual(double valueIN);

  //  List<Wypozyczenie> findByValueINGreaterThanAndValueINLessThan(double ValueIN1, double ValueIN2);

 //   @Query("select walutaIN, sum(prowizja) from Operacja group by  walutaIN")
  //  List<Tuple> SumProwizja();
}
