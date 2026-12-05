package com.ferreteria.ferreteria.repository;

import com.ferreteria.ferreteria.model.Venta;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface VentaRepository extends JpaRepository<Venta, Long> {

    List<Venta> findByFechaBetween(LocalDateTime inicio, LocalDateTime fin);

    List<Venta> findAllByOrderByFechaDesc();
    
    List<Venta> findTop5ByOrderByFechaDesc();

    long countByFechaBetween(LocalDateTime inicio, LocalDateTime fin);

    @Query("SELECT COALESCE(SUM(v.total), 0) FROM Venta v WHERE v.fecha BETWEEN :inicio AND :fin")
    BigDecimal sumarTotalEntre(@Param("inicio") LocalDateTime inicio, @Param("fin") LocalDateTime fin);
    
}