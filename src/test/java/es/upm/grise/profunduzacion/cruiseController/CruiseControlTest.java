package es.upm.grise.profunduzacion.cruiseController;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import es.upm.grise.profundizacion.cruiseControl.CruiseControl;
import es.upm.grise.profundizacion.cruiseControl.Speedometer;
import es.upm.grise.profundizacion.exceptions.IncorrectSpeedSetException;
import es.upm.grise.profundizacion.exceptions.SpeedSetAboveSpeedLimitException;

class CruiseControlTest {
	
	@Test
    public void speedSetInicialEsNull() {
        Speedometer speedometer = null;
        CruiseControl cruiseControl = new CruiseControl(speedometer);
        assertNull(cruiseControl.getSpeedSet());
    }

    @Test
    public void speedLimitInicialEsNull() {
        Speedometer speedometer = null;
        CruiseControl cruiseControl = new CruiseControl(speedometer);
        assertNull(cruiseControl.getSpeedLimit());
    }

    @Test
    public void setSpeedSetNoCero() {
        Speedometer speedometer = null;
        CruiseControl cruiseControl = new CruiseControl(speedometer);
        assertThrows(IncorrectSpeedSetException.class,
                    () -> cruiseControl.setSpeedSet(0));
    }

    @Test
    public void setSpeedSetNoNegativa() {
        Speedometer speedometer = null;
        CruiseControl cruiseControl = new CruiseControl(speedometer);
        assertThrows(IncorrectSpeedSetException.class,
                    () -> cruiseControl.setSpeedSet(-10));
    }

    @Test
    void setSpeedSetMayorQueSpeedLimit() {
        Speedometer speedometer = null;
        CruiseControl cruiseControl = new CruiseControl(speedometer);
        cruiseControl.setSpeedLimit(100);
        assertThrows(SpeedSetAboveSpeedLimitException.class,
                    () -> cruiseControl.setSpeedSet(120));
    }







}
