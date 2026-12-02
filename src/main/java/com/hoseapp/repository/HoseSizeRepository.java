package com.hoseapp.repository;

import com.hoseapp.model.HoseSize;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.math.BigDecimal;
import java.util.List;

@Repository
public interface HoseSizeRepository extends JpaRepository<HoseSize, Long> {

    // Busca exata: valor esta dentro do intervalo da bitola
    @Query("SELECT h FROM HoseSize h WHERE :mm BETWEEN h.mmMin AND h.mmMax")
    List<HoseSize> findByMmRange(@Param("mm") BigDecimal mm);

    // Fallback: 3 bitolas com menor distancia ao valor nominal
    @Query(value = "SELECT * FROM hose_size ORDER BY ABS(mm_nominal - :mm) ASC LIMIT 3",
           nativeQuery = true)
    List<HoseSize> findClosest(@Param("mm") BigDecimal mm);

    @Query("SELECT h FROM HoseSize h ORDER BY h.mmNominal ASC")
    List<HoseSize> findAllOrderedBySize();
}
