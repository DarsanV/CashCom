

package com.example.CashCom.ExpenseTrack;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document("expenses")
public class Expense {

    @Id
    private String id;

    private String type;
    private double amount;
    private String description;
    private String[] tags;

    private LocalDateTime timestamp;
}
