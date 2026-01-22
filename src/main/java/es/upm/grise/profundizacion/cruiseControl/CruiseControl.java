package es.upm.grise.profundizacion.cruiseControl;

import es.upm.grise.profundizacion.exceptions.IncorrectSpeedSetException;
import es.upm.grise.profundizacion.exceptions.SpeedSetAboveSpeedLimitException;

public class CruiseControl {

    private int speedSet;    
    private Integer speedLimit; 

    /**
     * Establece la velocidad deseada por el conducttor
     * @param speedSet 
     * @throws IncorrectSpeedSetException 
     * @throws SpeedSetAboveSpeedLimitException 
     */
    public void setSpeedSet(int speedSet) 
            throws IncorrectSpeedSetException, SpeedSetAboveSpeedLimitException {
        
        
        if (speedSet <= 0) {
            throw new IncorrectSpeedSetException("La velocidad debe ser mayor que cero.");
        }

        
        if (speedLimit != null && speedSet > speedLimit) {
            throw new SpeedSetAboveSpeedLimitException("La velocidad deseada supera el límite establecido.");
        }

        
        this.speedSet = speedSet;
    }

    
    public void setSpeedLimit(int speedLimit) {
        this.speedLimit = speedLimit;
    }

    public int getSpeedSet() {
        return speedSet;
    }


    public Integer getSpeedLimit() {
        return speedLimit;
    }
}
