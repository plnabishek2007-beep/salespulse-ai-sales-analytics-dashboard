package com.abishek.salesanalytics.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity @Table(name="forecasts")
public class Forecast {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    private LocalDate period;
    @Column(precision=14,scale=2) private BigDecimal predictedRevenue;
    private Double confidenceScore;
    @Column(precision=14,scale=2) private BigDecimal actualRevenue;
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public LocalDate getPeriod(){return period;} public void setPeriod(LocalDate v){this.period=v;}
    public BigDecimal getPredictedRevenue(){return predictedRevenue;} public void setPredictedRevenue(BigDecimal v){this.predictedRevenue=v;}
    public Double getConfidenceScore(){return confidenceScore;} public void setConfidenceScore(Double v){this.confidenceScore=v;}
    public BigDecimal getActualRevenue(){return actualRevenue;} public void setActualRevenue(BigDecimal v){this.actualRevenue=v;}
}
