package com.abishek.salesanalytics.config;

import com.abishek.salesanalytics.entity.*;
import com.abishek.salesanalytics.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Random;

@Configuration
public class DataInitializer {
    @Bean
    public CommandLineRunner seed(UserRepository users, SaleRepository sales, RevenueRepository revenues,
                                  TeamPerformanceRepository performance, SalesTargetRepository targets,
                                  ForecastRepository forecasts, PasswordEncoder encoder) {
        return args -> {
            if (users.count()>0) return;
            User admin=new User(); admin.setName("Admin"); admin.setEmail("admin@salespulse.local");
            admin.setPassword(encoder.encode("admin123")); admin.setRole(User.Role.ADMIN); admin.setDepartment("Executive");
            users.save(admin);
            String[] names={"John Smith","Sarah Johnson","Michael Brown","Emily Davis","David Wilson"};
            List<User> reps=new java.util.ArrayList<>();
            for(int i=0;i<names.length;i++){
                User u=new User(); u.setName(names[i]); u.setEmail("rep"+(i+1)+"@salespulse.local");
                u.setPassword(encoder.encode("rep123")); u.setRole(i==0?User.Role.MANAGER:User.Role.USER);
                u.setDepartment("Sales"); users.save(u); reps.add(u);
            }
            String[] products={"Analytics Pro","CRM Suite","Cloud Platform","Support Desk","Data Connector"};
            String[] categories={"Software","SaaS","Cloud","Services","Integration"};
            String[] regions={"North","South","East","West","Central"};
            Random rnd=new Random(42);
            for(int m=0;m<12;m++){
                for(int d=0;d<18;d++){
                    int ri=rnd.nextInt(reps.size());
                    Sale s=new Sale(); s.setUser(reps.get(ri));
                    s.setAmount(BigDecimal.valueOf(1500+rnd.nextInt(8500)));
                    int pi=rnd.nextInt(products.length); s.setProduct(products[pi]); s.setCategory(categories[pi]);
                    s.setRegion(regions[rnd.nextInt(regions.length)]); s.setQuantity(1+rnd.nextInt(8));
                    s.setCustomerName("Customer "+(100+d)); s.setStatus("COMPLETED");
                    s.setSaleDate(LocalDate.of(2026, m+1, 1+d*1)); sales.save(s);
                }
            }
            for(int m=1;m<=12;m++){
                YearMonth month=YearMonth.of(2026,m);
                BigDecimal revenue=sales.sumRevenue(month.atDay(1),month.atEndOfMonth());
                Revenue r=new Revenue(); r.setDate(LocalDate.of(2026,m,1)); r.setTotalRevenue(revenue);
                r.setTargetRevenue(BigDecimal.valueOf(95000)); r.setGrowthPercentage(m==1?0.0:((m*1.8)-1.5));
                revenues.save(r);
            }
            for(User u:reps){
                BigDecimal generated=sales.findAll().stream().filter(s->s.getUser().getId().equals(u.getId())).map(Sale::getAmount).reduce(BigDecimal.ZERO,BigDecimal::add);
                int count=(int)sales.findAll().stream().filter(s->s.getUser().getId().equals(u.getId())).count();
                TeamPerformance p=new TeamPerformance(); p.setUser(u); p.setSalesCount(count);
                p.setRevenueGenerated(generated); p.setDealsClosed(count/3); p.setConversionRate(18.0+(count%10));
                performance.save(p);
                SalesTarget t=new SalesTarget(); t.setUser(u); t.setPeriod(LocalDate.of(2026,12,1));
                t.setTargetAmount(BigDecimal.valueOf(120000)); t.setAchievedAmount(generated); targets.save(t);
            }
            Forecast f=new Forecast(); f.setPeriod(LocalDate.of(2027,1,1)); f.setPredictedRevenue(BigDecimal.valueOf(112500));
            f.setConfidenceScore(82.0); forecasts.save(f);
        };
    }
}
