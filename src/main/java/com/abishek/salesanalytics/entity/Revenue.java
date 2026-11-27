package com.abishek.salesanalytics.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity @Table(name="revenue")
public class Revenue {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false) private LocalDate date;
    @Column(nullable=false,precision=14,scale=2) private BigDecimal totalRevenue;
    @Column(nullable=false,precision=14,scale=2) private BigDecimal targetRevenue;
    private Double growthPercentage;
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public LocalDate getDate(){return date;} public void setDate(LocalDate date){this.date=date;}
    public BigDecimal getTotalRevenue(){return totalRevenue;} public void setTotalRevenue(BigDecimal v){this.totalRevenue=v;}
    public BigDecimal getTargetRevenue(){return targetRevenue;} public void setTargetRevenue(BigDecimal v){this.targetRevenue=v;}
    public Double getGrowthPercentage(){return growthPercentage;} public void setGrowthPercentage(Double v){this.growthPercentage=v;}
}
