package net.project.assignment2;

import org.springframework.stereotype.Service;

import java.time.YearMonth;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class SalesAnalyzer {

    public double totalRevenue(List<SalesRecord> records) {
        return records.stream()
                .mapToDouble(SalesRecord::getTotal)
                .reduce(0.0, Double::sum);
    }

    public Map<String, Integer> quantityByProduct(List<SalesRecord> records) {
        return records.stream()
                .collect(Collectors.groupingBy(
                        SalesRecord::getProduct,
                        Collectors.summingInt(SalesRecord::getQuantity)
                ));
    }

    public Map<String, Double> revenueByProduct(List<SalesRecord> records) {
        return records.stream()
                .collect(Collectors.groupingBy(
                        SalesRecord::getProduct,
                        Collectors.summingDouble(SalesRecord::getTotal)
                ));
    }

    public Map<YearMonth, Double> monthlyRevenue(List<SalesRecord> records) {
        return records.stream()
                .collect(Collectors.groupingBy(
                        r -> YearMonth.from(r.getDate()),
                        Collectors.summingDouble(SalesRecord::getTotal)
                ));
    }

    public List<Map.Entry<String, Double>> topNProducts(List<SalesRecord> records, int n) {
        return revenueByProduct(records).entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .limit(n)
                .collect(Collectors.toList());
    }
}

