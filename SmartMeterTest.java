import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SmartMeterTest {

    @Test
    public void testLoadingTokenReopensClosedValve() {

        SmartMeter meter = new SmartMeter("M101", 40);

        meter.recordConsumption(2);

        assertFalse(meter.isValveOpen());

        meter.loadToken(500);

        assertTrue(meter.isValveOpen());

        assertEquals(500, meter.getCreditBalance(), 0.001);
    }

    @Test
    public void testConsumptionBeyondCreditClosesValve() {

        SmartMeter meter = new SmartMeter("M102", 100);

        boolean result = meter.recordConsumption(3);

        assertFalse(result);

        assertEquals(0, meter.getCreditBalance(), 0.001);

        assertFalse(meter.isValveOpen());
    }
}