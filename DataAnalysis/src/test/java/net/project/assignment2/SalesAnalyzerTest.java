package net.project.assignment2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class SalesAnalyzerTest {

    @Autowired private SalesAnalyzer analyzer;
    private List<SalesRecord> data;

    @BeforeEach
    void setup() {
        data = Arrays.asList(
                new SalesRecord("Laptop", 2, 50000, LocalDate.of(2025, 1, 10)),
                new SalesRecord("Mouse", 10, 500, LocalDate.of(2025, 1, 12)),
                new SalesRecord("Laptop", 1, 52000, LocalDate.of(2025, 2, 5)),
                new SalesRecord("Keyboard", 4, 1500, LocalDate.of(2025, 2, 15))
        );
    }

    @Test
    void testTotalRevenue() {
        double expected = (2 * 50000) + (10 * 500)  + (52000) + (4 * 1500);
        assertEquals(expected, analyzer.totalRevenue(data));
    }

    @Test
    void testQuantityByProduct() {
        Map<String, Integer> map = analyzer.quantityByProduct(data);

        assertEquals(3, map.get("Laptop"));
        assertEquals(10, map.get("Mouse"));
        assertEquals(4, map.get("Keyboard"));
    }

    @Test
    void testRevenueByProduct() {
        Map<String, Double> map = analyzer.revenueByProduct(data);

        assertEquals((2 * 50000) + (1 * 52000), map.get("Laptop"));
        assertEquals(10 * 500, map.get("Mouse"));
        assertEquals(4 * 1500, map.get("Keyboard"));
    }

    @Test
    void testMonthlyRevenue() {
        Map<YearMonth, Double> map = analyzer.monthlyRevenue(data);

        YearMonth jan = YearMonth.of(2025, 1);
        YearMonth feb = YearMonth.of(2025, 2);

        assertEquals((2 * 50000) + (10 * 500), map.get(jan));
        assertEquals((1 * 52000) + (4 * 1500), map.get(feb));
    }

    @Test
    void testTopNProducts() {
        List<Map.Entry<String, Double>> list = analyzer.topNProducts(data, 2);

        assertEquals(2, list.size());

        // Highest revenue product must be Laptop
        assertEquals("Laptop", list.get(0).getKey());

        // Second highest must be Mouse OR Keyboard depending on revenue
        String second = list.get(1).getKey();
        assertTrue(second.equals("Mouse") || second.equals("Keyboard"));
    }
}
