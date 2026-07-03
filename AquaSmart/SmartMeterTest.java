import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class SmartMeterTest {

    @Test
    public void loadingTokenReopensClosedValve() {
        SmartMeter meter = new SmartMeter("MTR-001", 100.0);

        // Drain the credit completely so the valve closes
        meter.recordConsumption(2); // costs 100, balance -> 0, valve closes
        assertFalse(meter.isValveOpen(), "Valve should be closed when credit hits zero");

        // Load a new token
        double newBalance = meter.loadToken(300.0);

        assertTrue(meter.isValveOpen(), "Valve should re-open after loading a token");
        assertEquals(300.0, newBalance, 0.001, "Balance should reflect the loaded token amount");
    }

    @Test
    public void consumptionBeyondCreditClosesValve() {
        SmartMeter meter = new SmartMeter("MTR-002", 80.0);

        // 2 litres costs 100 UGX, but only 80 UGX available
        boolean dispensed = meter.recordConsumption(2);

        assertEquals(true, dispensed, "Water should still be dispensed for this request since valve was open");
        assertFalse(meter.isValveOpen(), "Valve should close once credit is exhausted");
        assertEquals(0.0, meter.getCreditBalance(), 0.001, "Balance should be clamped to 0, not negative");
    }
}