package com.abishek.salesanalytics.controller;

import com.abishek.salesanalytics.service.ForecastService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ForecastController {
    private final ForecastService forecasts;
    public ForecastController(ForecastService forecasts){this.forecasts=forecasts;}
    @GetMapping("/forecasts")
    public String page(@RequestParam(defaultValue="6") int months,Model model){
        model.addAttribute("forecast",forecasts.forecast(months));model.addAttribute("months",months);return "forecasts";
    }
}
