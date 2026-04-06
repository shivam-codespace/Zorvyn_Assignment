package in.finance.rest;

import in.finance.entities.MonthlySummary;
import in.finance.service.AnalyticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/dashboard")
public class AnalyticsController {

    @Autowired
    private AnalyticsService service;

    @GetMapping("/summary/{userId}")
    public List<MonthlySummary> getSummary(@PathVariable Long userId) {
        return service.getSummary(userId);
    }

    @GetMapping("/balance/{userId}")
    public Double getBalance(@PathVariable Long userId) {
        return service.getNetBalance(userId);
    }
}