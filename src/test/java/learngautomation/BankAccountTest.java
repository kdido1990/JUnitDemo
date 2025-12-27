package learngautomation;

import static org.junit.Assert.*;   // JUnit 4 assertions
import org.junit.Before;            // JUnit 4 lifecycle annotation
import org.junit.Test;              // JUnit 4 test annotation

public class BankAccountTest {
    private BankAccount account;

    @Before
    public void setUp() {
        account = new BankAccount(20000); // initialize before each test
    }

    @Test
    public void testDailyMaxWithdraw() {
        account.withdraw(5000);
        // Example assertion: balance after two withdrawals
        assertEquals(15000, account.getBalance()); 
    }

    @Test
    public void testYearlyDeduction() {
        account.yearlyDeduction(); // correct method name
        assertEquals(19875, account.getBalance()); // 15000 - 125
    }

    @Test
    public void testQuarterlyInterests() {
        account.quarterlyInterest(); // correct method name
        assertEquals(20500, account.getBalance()); // 12000 + 2.5%

    }
}
