package es.upm.grise.profunduzacion.cruiseController;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import es.upm.grise.profundizacion.cruiseControl.CruiseControl;
import es.upm.grise.profundizacion.cruiseControl.Speedometer;
import es.upm.grise.profundizacion.exceptions.IncorrectSpeedSetException;
import es.upm.grise.profundizacion.exceptions.SpeedSetAboveSpeedLimitException;

class CruiseControlTest {

    private CruiseControl cruiseControl;

    @BeforeEach
    void setUp() {
        Speedometer speedometer = new Speedometer();
        cruiseControl = new CruiseControl(speedometer);
    }

    @Test
    void setSpeed_validValue_speedIsStored()
            throws IncorrectSpeedSetException, SpeedSetAboveSpeedLimitException {

        cruiseControl.setSpeedSet(80);

        assertEquals(80, cruiseControl.getSpeedSet());
    }

    @Test
    void setSpeed_zero_throwsIncorrectSpeedException() {

        assertThrows(
            IncorrectSpeedSetException.class,
            () -> cruiseControl.setSpeedSet(0)
        );
    }

    @Test
    void setSpeed_aboveLimit_throwsSpeedAboveLimitException() {

        cruiseControl.setSpeedLimit(100);

        assertThrows(
            SpeedSetAboveSpeedLimitException.class,
            () -> cruiseControl.setSpeedSet(150)
        );
    }
}



    

  

    
	
