package es.upm.grise.profunduzacion.cruiseController;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import es.upm.grise.profundizacion.cruiseControl.CruiseControl;
import es.upm.grise.profundizacion.cruiseControl.Speedometer;

class CruiseControlTest {
	

    @Test
    public void smokeTest() {

        Speedometer speedometer = new Speedometer();
        CruiseControl cruiseControl = new CruiseControl(speedometer);    
        assertEquals(0, cruiseControl.getSpeedSet() == null ? 0 : cruiseControl.getSpeedSet());
    }

    @Test
    public void valorDeSpeedSetNegativo(){
        int speedSet = -50;

        Speedometer speedometer = new Speedometer();
        CruiseControl cruiseControl = new CruiseControl(speedometer);
        try {
            cruiseControl.setSpeedSet(speedSet);
        } catch (Exception e) {
            assertEquals("IncorrectSpeedSetException", e.getClass().getSimpleName());
        }
    }

    @Test
    public void speedLimitMayorSpeedSet(){
        int speedSet = 90;
        int speedLimit = 100;

        Speedometer speedometer = new Speedometer();
        CruiseControl cruiseControl = new CruiseControl(speedometer);
        try {
            cruiseControl.setSpeedSet(speedSet);
            cruiseControl.setSpeedLimit(speedLimit);
            assertEquals(speedSet, cruiseControl.getSpeedSet());
        } catch (Exception e) {
            assertEquals("SpeedSetAboveSpeedLimitException",e.getClass().getSimpleName());
        }
    }
}
