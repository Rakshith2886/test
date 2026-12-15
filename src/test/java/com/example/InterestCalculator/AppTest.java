package com.example.InterestCalculator;



import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AppTest {

    @Test
    public void testStandardSimpleInterest() {
        double interest = App.calculateSimpleInterest(1000.0, 5.0, 2.0);
        assertEquals(100.0, interest, 0.001);
    }

    @Test
    public void testTotalAmount() {
        double total = App.calculateTotalAmount(1000.0, 5.0, 2.0);
        assertEquals(1100.0, total, 0.001);
    }

    @Test
    public void testZeroValues() {
        assertEquals(0.0, App.calculateSimpleInterest(0.0, 5.0, 2.0), 0.001);
        assertEquals(0.0, App.calculateSimpleInterest(1000.0, 0.0, 2.0), 0.001);
        assertEquals(0.0, App.calculateSimpleInterest(1000.0, 5.0, 0.0), 0.001);
    }

    @Test
    public void testDecimalValues() {
        double interest = App.calculateSimpleInterest(2500.50, 4.5, 1.5);
        assertEquals(168.78375, interest, 0.001);
    }

    @Test
    public void testNegativeInputThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            App.calculateSimpleInterest(-1000.0, 5.0, 2.0);
        });
    }
}
