package ra.demo.bai4;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ra.demo.bai3.LedgerBalanceCalculator;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LedgerBalanceCalculatorTest {
    private LedgerBalanceCalculator calculator;

    @BeforeEach
    void setup() {
        calculator =
                new LedgerBalanceCalculator();
    }

    @Test
    void should_ReturnZero_When_AccountListIsNull() {
        double result =
                calculator.calculateTotalBalance(
                        null,
                        "HN",
                        true);

        assertEquals(0.0, result);
    }

    @Test
    void should_ReturnZero_When_AccountListIsEmpty() {
        double result =
                calculator.calculateTotalBalance(
                        List.of(),
                        "HN",
                        true);

        assertEquals(0.0, result);
    }

    @Test
    void should_IgnoreNegativeBalance_When_Calculating() {

        Account account = mock(Account.class);

        when(account.getBranch()).thenReturn("HN");
        when(account.getStatus()).thenReturn("ACTIVE");
        when(account.getBalance()).thenReturn(-1000.0);

        double result =
                calculator.calculateTotalBalance(
                        List.of(account),
                        "HN",
                        true);

        assertEquals(0.0, result);
    }

    @Test
    void should_CalculateOnlyActiveAccounts_When_ActiveOnlyIsTrue() {
        Account active = mock(Account.class);
        when(active.getBranch()).thenReturn("HN");
        when(active.getStatus()).thenReturn("ACTIVE");
        when(active.getBalance()).thenReturn(1000.0);

        Account inactive = mock(Account.class);
        when(inactive.getBranch()).thenReturn("HN");
        when(inactive.getStatus()).thenReturn("INACTIVE");
        when(inactive.getBalance()).thenReturn(500.0);

        double result =
                calculator.calculateTotalBalance(
                        List.of(active, inactive),
                        "HN",
                        true);

        assertEquals(1000.0, result);
    }

    @Test
    void should_CalculateAllAccounts_When_ActiveOnlyIsFalse() {
        Account active = mock(Account.class);
        when(active.getBranch()).thenReturn("HN");
        when(active.getStatus()).thenReturn("ACTIVE");
        when(active.getBalance()).thenReturn(1000.0);

        Account inactive = mock(Account.class);
        when(inactive.getBranch()).thenReturn("HN");
        when(inactive.getStatus()).thenReturn("INACTIVE");
        when(inactive.getBalance()).thenReturn(500.0);

        double result =
                calculator.calculateTotalBalance(
                        List.of(active, inactive),
                        "HN",
                        false);

        assertEquals(1500.0, result);
    }
}