package com.abishek.salesanalytics.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity @Table(name="sales_targets")
public class SalesTarget {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(optional=false) @JoinColumn(name="user_id") private User user;
    private LocalDate period;
    @Column(precision=14,scale=2) private BigDecimal targetAmount;
    @Column(precision=14,scale=2) private BigDecimal achievedAmount;
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public User getUser(){return user;} public void setUser(User user){this.user=user;}
    public LocalDate getPeriod(){return period;} public void setPeriod(LocalDate v){this.period=v;}
    public BigDecimal getTargetAmount(){return targetAmount;} public void setTargetAmount(BigDecimal v){this.targetAmount=v;}
    public BigDecimal getAchievedAmount(){return achievedAmount;} public void setAchievedAmount(BigDecimal v){this.achievedAmount=v;}
}
