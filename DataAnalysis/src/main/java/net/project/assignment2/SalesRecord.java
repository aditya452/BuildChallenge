package net.project.assignment2;


import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class SalesRecord {
    private String product;
    private int quantity;
    private double unitPrice;
    private LocalDate date;

    public double getTotal() {
        return quantity * unitPrice;
    }
}

