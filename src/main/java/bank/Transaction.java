package bank;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Date;

@AllArgsConstructor
@Data
public class Transaction {
    private Date date;
    private int amount;
    private int balance;
}
