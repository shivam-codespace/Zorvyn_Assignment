package in.finance.service;

import java.util.List;

import in.finance.entities.MonthlySummary;

public interface AnalyticsService {
	 public List<MonthlySummary> getSummary(Long userId);
	 
	 public Double getNetBalance(Long userId);

}
