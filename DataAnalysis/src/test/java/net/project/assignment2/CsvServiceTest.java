package net.project.assignment2;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class CsvServiceTest {

    @Autowired private CsvService csvService;

    @Test
    void testLoadSalesData() {
        String testFilePath = "src/test/resources/test_sales.csv";
        List<SalesRecord> records = csvService.loadSalesData(testFilePath);

        assertEquals(3, records.size());

        SalesRecord first = records.get(0);
        assertEquals("Laptop", first.getProduct());
        assertEquals(3, first.getQuantity());
        assertEquals(55000, first.getUnitPrice());
        assertEquals(LocalDate.of(2025, 1, 5), first.getDate());
    }
}
