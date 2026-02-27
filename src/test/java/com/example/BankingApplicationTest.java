
package com.example;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class BankingApplicationTest {

    @Test
    void testDepositValidAmount() {
        BankingApplication.Account acc =
                new BankingApplication.Account("John", "123", 2000, 2000);

        acc.deposit(1000);

        assertEquals(3000, acc.balance);
    }

    @Test
    void testDepositInvalidAmount() {
        BankingApplication.Account acc =
                new BankingApplication.Account("John", "123", 2000, 2000);

        acc.deposit(-500);

        assertEquals(2000, acc.balance); // balance should not change
    }

    @Test
    void testWithdrawValidAmount() {
        BankingApplication.Account acc =
                new BankingApplication.Account("John", "123", 5000, 2000);

        acc.withdraw(2000);

        assertEquals(3000, acc.balance);
    }

    @Test
    void testWithdrawBelowMinimumBalance() {
        BankingApplication.Account acc =
                new BankingApplication.Account("John", "123", 3000, 2000);

        acc.withdraw(1500);  // would leave 1500 (below 2000)

        assertEquals(3000, acc.balance); // should not change
    }

    @Test
    void testWithdrawInvalidAmount() {
        BankingApplication.Account acc =
                new BankingApplication.Account("John", "123", 3000, 2000);

        acc.withdraw(-1000);

        assertEquals(3000, acc.balance); // should not change
    }
}