package in.finance.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.finance.entities.MonthlySummary;
import in.finance.repository.MonthlySummaryRepository;

@Service
public class AnalyticsServiceImpl implements AnalyticsService {
	
	 @Autowired
	 private MonthlySummaryRepository repository;


	@Override
	public List<MonthlySummary> getSummary(Long userId) {
		// TODO Auto-generated method stub
		return repository.findAll()
                .stream()
                .filter(s -> s.getUserId().equals(userId))
                .toList();
	}

	@Override
	public Double getNetBalance(Long userId) {
		// TODO Auto-generated method stub
		List<MonthlySummary> list = getSummary(userId);

        double income = list.stream().mapToDouble(MonthlySummary::getTotalIncome).sum();
        double expense = list.stream().mapToDouble(MonthlySummary::getTotalExpense).sum();

        return income - expense;
	}

}
