package com.abishek.salesanalytics.controller;

import com.abishek.salesanalytics.entity.Sale;
import com.abishek.salesanalytics.repository.SaleRepository;
import com.abishek.salesanalytics.repository.TeamPerformanceRepository;
import com.abishek.salesanalytics.service.*;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;

@RestController @RequestMapping("/api")
public class ApiController {
    private final AnalyticsService analytics; private final SaleRepository sales;
    private final TeamPerformanceRepository team; private final ForecastService forecasts;
    public ApiController(AnalyticsService analytics,SaleRepository sales,TeamPerformanceRepository team,ForecastService forecasts){
        this.analytics=analytics;this.sales=sales;this.team=team;this.forecasts=forecasts;
    }
    @GetMapping("/dashboard/summary") public Object summary(){return analytics.dashboard(LocalDate.now().withDayOfYear(1),LocalDate.now());}
    @GetMapping("/sales") public Object getSales(){return sales.findAll();}
    @PostMapping("/sales") public ResponseEntity<Sale> add(@Valid @RequestBody Sale sale){
        return ResponseEntity.status(HttpStatus.CREATED).body(sales.save(sale));
    }
    @PutMapping("/sales/{id}") public Sale update(@PathVariable Long id,@Valid @RequestBody Sale sale){sale.setId(id);return sales.save(sale);}
    @DeleteMapping("/sales/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){sales.deleteById(id);return ResponseEntity.noContent().build();}
    @GetMapping("/team/performance") public Object performance(){return team.findAll();}
    @GetMapping("/forecast") public Object forecast(){return forecasts.forecast(6);}
    @GetMapping("/analytics/revenue") public Object revenue(){return analytics.dashboard(LocalDate.now().minusYears(1),LocalDate.now());}
}
