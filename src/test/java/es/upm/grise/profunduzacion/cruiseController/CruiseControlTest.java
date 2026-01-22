package es.upm.grise.profundizacion.cruiseController;

import es.upm.grise.profundizacion.cruiseControl.CruiseControl;
import es.upm.grise.profundizacion.exceptions.IncorrectSpeedSetException;
import es.upm.grise.profundizacion.exceptions.SpeedSetAboveSpeedLimitException;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CruiseControlTest {

    @Test
    void testSpeedSetZeroThrowsException() {
        CruiseControl cc = new CruiseControl();
        assertThrows(IncorrectSpeedSetException.class, () -> {
            cc.setSpeedSet(0);
        });
    }

    @Test
    void testSpeedSetNegativeThrowsException() {
        CruiseControl cc = new CruiseControl();
        assertThrows(IncorrectSpeedSetException.class, () -> {
            cc.setSpeedSet(-10);
        });
    }

    @Test
    void testSpeedSetAboveLimitThrowsException() {
        CruiseControl cc = new CruiseControl();
        cc.setSpeedLimit(100);
        assertThrows(SpeedSetAboveSpeedLimitException.class, () -> {
            cc.setSpeedSet(120);
        });
    }

    @Test
    void testSpeedSetValidWithinLimit() throws Exception {
        CruiseControl cc = new CruiseControl();
        cc.setSpeedLimit(120);
        cc.setSpeedSet(100);
        assertEquals(100, cc.getSpeedSet());
    }

    @Test
    void testSpeedSetValidWithoutLimit() throws Exception {
        CruiseControl cc = new CruiseControl();
        cc.setSpeedSet(80);
        assertEquals(80, cc.getSpeedSet());
    }
}
