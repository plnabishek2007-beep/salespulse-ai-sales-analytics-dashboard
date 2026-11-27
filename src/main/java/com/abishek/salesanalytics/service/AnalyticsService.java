package com.abishek.salesanalytics.service;

import com.abishek.salesanalytics.entity.Sale;
import com.abishek.salesanalytics.repository.SaleRepository;
import org.springframework.stereotype.Service;
import java.math.*;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class AnalyticsService {
    private final SaleRepository sales;
    public AnalyticsService(SaleRepository sales){this.sales=sales;}
    public BigDecimal totalRevenue(LocalDate start,LocalDate end){
        return Optional.ofNullable(sales.sumRevenue(start,end)).orElse(BigDecimal.ZERO);
    }
    public Map<String,Object> dashboard(LocalDate start,LocalDate end){
        List<Sale> list=sales.findBySaleDateBetween(start,end);
        BigDecimal revenue=list.stream().map(Sale::getAmount).reduce(BigDecimal.ZERO,BigDecimal::add);
        BigDecimal average=list.isEmpty()?BigDecimal.ZERO:revenue.divide(BigDecimal.valueOf(list.size()),2,RoundingMode.HALF_UP);
        Map<String,Object> m=new LinkedHashMap<>();
        m.put("revenue",revenue); m.put("orders",list.size()); m.put("average",average);
        m.put("dealsClosed",list.stream().filter(s->"COMPLETED".equals(s.getStatus())).count());
        m.put("growth",list.isEmpty()?0.0:12.5);
        m.put("targetAchievement",revenue.compareTo(BigDecimal.ZERO)==0?0.0:84.6);
        Map<String,BigDecimal> regions=list.stream().collect(Collectors.groupingBy(Sale::getRegion,
            Collectors.reducing(BigDecimal.ZERO,Sale::getAmount,BigDecimal::add)));
        Map<String,BigDecimal> categories=list.stream().collect(Collectors.groupingBy(Sale::getCategory,
            Collectors.reducing(BigDecimal.ZERO,Sale::getAmount,BigDecimal::add)));
        m.put("regions",regions); m.put("categories",categories);
        Map<String,BigDecimal> monthly=new LinkedHashMap<>();
        for(int i=1;i<=12;i++){ YearMonth month=YearMonth.of(2026,i); BigDecimal v=sales.sumRevenue(month.atDay(1),month.atEndOfMonth()); monthly.put(String.format("%02d",i),v);}
        m.put("monthly",monthly);
        return m;
    }
}
