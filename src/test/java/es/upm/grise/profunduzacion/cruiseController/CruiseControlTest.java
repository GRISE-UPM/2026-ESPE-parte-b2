package es.upm.grise.profunduzacion.cruiseController;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import es.upm.grise.profundizacion.cruiseControl.CruiseControl;
import es.upm.grise.profundizacion.cruiseControl.Speedometer;
import es.upm.grise.profundizacion.exceptions.IncorrectSpeedSetException;
import es.upm.grise.profundizacion.exceptions.SpeedSetAboveSpeedLimitException;

class CruiseControlTest {

    @Test
    void smokeTest() {
    }

    @Test
    void setValidSpeedSet() throws Exception {
        CruiseControl cc = new CruiseControl(new Speedometer());
        cc.setSpeedSet(60);
        assertEquals(60, cc.getSpeedSet());
    }

    @Test
    void speedSetZeroThrowsException() {
        CruiseControl cc = new CruiseControl(new Speedometer());
        assertThrows(IncorrectSpeedSetException.class, () -> cc.setSpeedSet(0));
    }

    @Test
    void speedSetNegativeThrowsException() {
        CruiseControl cc = new CruiseControl(new Speedometer());
        assertThrows(IncorrectSpeedSetException.class, () -> cc.setSpeedSet(-10));
    }

    @Test
    void speedSetAboveLimitThrowsException() {
        CruiseControl cc = new CruiseControl(new Speedometer());
        cc.setSpeedLimit(80);
        assertThrows(SpeedSetAboveSpeedLimitException.class, () -> cc.setSpeedSet(100));
    }
}
