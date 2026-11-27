package com.abishek.salesanalytics.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity @Table(name="sales", indexes={@Index(name="idx_sale_date",columnList="saleDate"),@Index(name="idx_sale_region",columnList="region")})
public class Sale {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(optional=false, fetch=FetchType.EAGER) @JoinColumn(name="user_id") private User user;
    @NotNull @DecimalMin("0.01") @Column(nullable=false, precision=14, scale=2) private BigDecimal amount;
    @NotBlank private String product;
    @NotBlank private String category;
    @NotBlank private String region;
    @NotNull private LocalDate saleDate;
    @Min(1) private int quantity;
    @NotBlank private String customerName;
    @NotBlank private String status = "COMPLETED";
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public User getUser(){return user;} public void setUser(User user){this.user=user;}
    public BigDecimal getAmount(){return amount;} public void setAmount(BigDecimal amount){this.amount=amount;}
    public String getProduct(){return product;} public void setProduct(String product){this.product=product;}
    public String getCategory(){return category;} public void setCategory(String category){this.category=category;}
    public String getRegion(){return region;} public void setRegion(String region){this.region=region;}
    public LocalDate getSaleDate(){return saleDate;} public void setSaleDate(LocalDate saleDate){this.saleDate=saleDate;}
    public int getQuantity(){return quantity;} public void setQuantity(int quantity){this.quantity=quantity;}
    public String getCustomerName(){return customerName;} public void setCustomerName(String customerName){this.customerName=customerName;}
    public String getStatus(){return status;} public void setStatus(String status){this.status=status;}
}
