package net.project.assignment2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

@Component
public class Client {
    @Autowired private CsvService csvService;
    @Autowired private SalesAnalyzer analyzer;

    @PostConstruct
    public void run() throws InterruptedException {
        String filePath = "src/main/resources/sales.csv";

        // Load CSV
        List<SalesRecord> sales = csvService.loadSalesData(filePath);

        System.out.println("=== TOTAL REVENUE ===");
        System.out.println(analyzer.totalRevenue(sales));

        System.out.println("\n=== QUANTITY BY PRODUCT ===");
        print(analyzer.quantityByProduct(sales));

        System.out.println("\n=== REVENUE BY PRODUCT ===");
        print(analyzer.revenueByProduct(sales));

        System.out.println("\n=== MONTHLY REVENUE ===");
        print(analyzer.monthlyRevenue(sales));

        System.out.println("\n=== TOP 3 PRODUCTS BY REVENUE ===");
        print(analyzer.topNProducts(sales, 3));

    }

    private static void print(Object obj) {
        System.out.println(obj);
    }
}
