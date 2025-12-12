package net.project.assignment2;

import com.opencsv.CSVReader;
import org.springframework.stereotype.Service;

import java.io.FileReader;
import java.io.InputStreamReader;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class CsvService {

    public List<SalesRecord> loadSalesData(String filePath) {
        try {
            CSVReader reader = new CSVReader(new FileReader(filePath));

            List<SalesRecord> records = new ArrayList<>();
            String[] values;
            reader.readNext(); // skip header

            while ((values = reader.readNext()) != null) {
                records.add(new SalesRecord(
                        values[0],
                        Integer.parseInt(values[1]),
                        Double.parseDouble(values[2]),
                        LocalDate.parse(values[3])
                ));
            }

            return records;

        } catch (Exception e) {
            throw new RuntimeException("Error reading CSV", e);
        }
    }
}
