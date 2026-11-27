package com.abishek.salesanalytics.controller;

import com.abishek.salesanalytics.repository.*;
import com.abishek.salesanalytics.service.AnalyticsService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;

@Controller
public class DashboardController {
    private final AnalyticsService analytics; private final SaleRepository sales;
    private final TeamPerformanceRepository team; private final ForecastRepository forecasts;
    public DashboardController(AnalyticsService analytics,SaleRepository sales,TeamPerformanceRepository team,ForecastRepository forecasts){
        this.analytics=analytics;this.sales=sales;this.team=team;this.forecasts=forecasts;
    }
    @GetMapping("/") public String home(){return "redirect:/dashboard";}
    @GetMapping("/dashboard")
    public String dashboard(@RequestParam(required=false) LocalDate start,
                            @RequestParam(required=false) LocalDate end, Model model){
        LocalDate s=start==null?LocalDate.now().withDayOfYear(1):start;
        LocalDate e=end==null?LocalDate.now():end;
        model.addAttribute("data",analytics.dashboard(s,e));
        model.addAttribute("start",s); model.addAttribute("end",e);
        model.addAttribute("team",team.findAll()); model.addAttribute("forecasts",forecasts.findAll());
        return "dashboard/index";
    }
    @GetMapping("/analytics") public String analytics(Model model){
        model.addAttribute("data",analytics.dashboard(LocalDate.now().minusYears(1),LocalDate.now()));
        return "analytics";
    }
    @GetMapping("/team") public String team(Model model){model.addAttribute("team",team.findAll());return "team";}
}
