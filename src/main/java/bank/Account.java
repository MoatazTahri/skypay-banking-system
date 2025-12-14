package bank;

import lombok.Getter;
import services.AccountService;
import util.Clock;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class Account implements AccountService {

    @Getter
    private int balance;
    private final List<Transaction> transactions;
    private final Clock clock;

    public Account(Clock clock) {
        this.balance = 0;
        this.transactions = new ArrayList<>();
        this.clock = clock;
    }

    @Override
    public void deposit(int amount) {
        this.balance += amount;
        transactions.add(new Transaction(clock.now(), amount, balance));
    }

    @Override
    public void withdraw(int amount) {
        this.balance -= amount;
        transactions.add(new Transaction(clock.now(), -amount, balance));
    }

    @Override
    public void printStatement() {
        StringBuilder sb = new StringBuilder("| Date       | Amount | Balance |\n");
        DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        ListIterator<Transaction> iterator = transactions.listIterator(transactions.size());
        // To print transactions from the last to the first.
        while (iterator.hasPrevious()) {
            Transaction transaction = iterator.previous();
            sb.append("| ")
                    .append(dateFormat.format(transaction.getDate()))
                    .append(" | ")
                    .append(transaction.getAmount())
                    .append("   | ")
                    .append(transaction.getBalance())
                    .append("|   \n");
        }
        System.out.println(sb);
    }
}
