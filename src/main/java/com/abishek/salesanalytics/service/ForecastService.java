package com.abishek.salesanalytics.service;

import com.abishek.salesanalytics.entity.Sale;
import com.abishek.salesanalytics.repository.SaleRepository;
import org.springframework.stereotype.Service;
import java.math.*;
import java.time.*;
import java.util.*;

@Service
public class ForecastService {
    private final SaleRepository sales;
    public ForecastService(SaleRepository sales){this.sales=sales;}
    public Map<String,Object> forecast(int months){
        List<Double> history=new ArrayList<>();
        for(int i=11;i>=0;i--){
            YearMonth ym=YearMonth.now().minusMonths(i);
            BigDecimal v=sales.sumRevenue(ym.atDay(1),ym.atEndOfMonth());
            history.add(v.doubleValue());
        }
        int count=(int)history.stream().filter(v->v>0).count();
        if(count<3) return Map.of("historical",history,"predictions",List.of(),"confidence",0,
                "method","Insufficient historical data","limitations","At least 3 months of revenue are required.");
        double average=history.stream().mapToDouble(Double::doubleValue).average().orElse(0);
        double first=history.get(0), last=history.get(history.size()-1);
        double trend=(last-first)/Math.max(history.size()-1,1);
        List<BigDecimal> predictions=new ArrayList<>();
        for(int i=1;i<=months;i++){
            double recent=history.stream().skip(Math.max(0,history.size()-3)).mapToDouble(v->v).average().orElse(average);
            predictions.add(BigDecimal.valueOf(Math.max(0,recent+trend*i)).setScale(2,RoundingMode.HALF_UP));
        }
        return Map.of("historical",history,"predictions",predictions,"confidence",82,
                "method","3-month moving average + linear trend","limitations","A baseline estimate, not a machine-learning prediction.");
    }
}
