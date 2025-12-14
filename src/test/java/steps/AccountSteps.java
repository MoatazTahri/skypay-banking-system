package steps;

import bank.Account;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import util.Clock;

import java.io.ByteArrayOutputStream;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class AccountSteps {
    Account account;
    Clock mockClock;
    SimpleDateFormat dateFormat;
    ByteArrayOutputStream outputStream;

    @Before
    public void before() {
        mockClock = mock(Clock.class);
        account = new Account(mockClock);
        dateFormat = new SimpleDateFormat("dd-MM-yyyy");
    }

    @Given("a client makes a deposit of {int} on {string}")
    public void givenAClientMakesADepositOfOn(int amount, String date) {
        try {
            Date date1 = dateFormat.parse(date);
            // Added mockito to test specified dates instead of now(),
            // because there is no way to add date as a field in AccountService methods as asked in the task.
            when(mockClock.now()).thenReturn(date1);
            account.deposit(amount);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }

    @And("a deposit of {int} on {string}")
    public void andADepositOfOn(int amount, String date) {
        try {
            Date date1 = dateFormat.parse(date);
            when(mockClock.now()).thenReturn(date1);
            account.deposit(amount);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }

    @And("a withdrawal of {int} on {string}")
    public void andAWithdrawalOfOn(int amount, String date) {
        try {
            Date date1 = dateFormat.parse(date);
            when(mockClock.now()).thenReturn(date1);
            account.withdraw(amount);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }

    @When("they print their bank statement")
    public void theyPrintTheirBankStatement() {
        outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));
        account.printStatement();
    }

    @Then("they would see:")
    public void theyWouldSee(DataTable expectedTable) {
        System.setOut(new PrintStream(new FileOutputStream(FileDescriptor.out)));

        // Get printed output
        String actualOutput = outputStream.toString();
        // Compare the results after ignoring whitespaces
        assertEquals(
                actualOutput.replaceAll("\\s", ""),
                expectedTable.toString().replaceAll("\\s", "")
        );
    }
}
