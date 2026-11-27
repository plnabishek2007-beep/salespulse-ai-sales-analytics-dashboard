package com.abishek.salesanalytics.repository;
import com.abishek.salesanalytics.entity.Sale;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;
import java.util.List;
public interface SaleRepository extends JpaRepository<Sale,Long>{
    List<Sale> findBySaleDateBetween(LocalDate start,LocalDate end);
    @Query("select coalesce(sum(s.amount),0) from Sale s where s.saleDate between :start and :end")
    java.math.BigDecimal sumRevenue(@Param("start")LocalDate start,@Param("end")LocalDate end);
}
