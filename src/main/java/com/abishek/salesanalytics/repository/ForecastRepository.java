package com.abishek.salesanalytics.repository;
import com.abishek.salesanalytics.entity.Forecast;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ForecastRepository extends JpaRepository<Forecast,Long>{}
