package com.abishek.salesanalytics.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity @Table(name="team_performance")
public class TeamPerformance {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(optional=false) @JoinColumn(name="user_id") private User user;
    private int salesCount;
    @Column(precision=14,scale=2) private BigDecimal revenueGenerated;
    private Double conversionRate;
    private int dealsClosed;
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public User getUser(){return user;} public void setUser(User user){this.user=user;}
    public int getSalesCount(){return salesCount;} public void setSalesCount(int v){this.salesCount=v;}
    public BigDecimal getRevenueGenerated(){return revenueGenerated;} public void setRevenueGenerated(BigDecimal v){this.revenueGenerated=v;}
    public Double getConversionRate(){return conversionRate;} public void setConversionRate(Double v){this.conversionRate=v;}
    public int getDealsClosed(){return dealsClosed;} public void setDealsClosed(int v){this.dealsClosed=v;}
}
