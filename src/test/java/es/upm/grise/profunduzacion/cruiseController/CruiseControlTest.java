package es.upm.grise.profunduzacion.cruiseController;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import es.upm.grise.profundizacion.cruiseControl.CruiseControl;
import es.upm.grise.profundizacion.cruiseControl.Speedometer;
import es.upm.grise.profundizacion.exceptions.IncorrectSpeedSetException;
import es.upm.grise.profundizacion.exceptions.SpeedSetAboveSpeedLimitException;

class CruiseControlTest {
	
	private CruiseControl cruiseControl;
	private Speedometer speedometer;
	
	@BeforeEach
	public void setUp() {
		speedometer = mock(Speedometer.class);
		cruiseControl = new CruiseControl(speedometer);
	}
	
	// Tests for setSpeedSet with valid values
	@Test
	public void testSetSpeedSetWithValidPositiveValue() throws IncorrectSpeedSetException, SpeedSetAboveSpeedLimitException {
		cruiseControl.setSpeedSet(100);
		assertEquals(100, cruiseControl.getSpeedSet());
	}
	
	@Test
	public void testSetSpeedSetWithSmallPositiveValue() throws IncorrectSpeedSetException, SpeedSetAboveSpeedLimitException {
		cruiseControl.setSpeedSet(1);
		assertEquals(1, cruiseControl.getSpeedSet());
	}
	
	// Tests for setSpeedSet with invalid values (zero or negative)
	@Test
	public void testSetSpeedSetWithZero() {
		assertThrows(IncorrectSpeedSetException.class, () -> {
			cruiseControl.setSpeedSet(0);
		});
	}
	
	@Test
	public void testSetSpeedSetWithNegativeValue() {
		assertThrows(IncorrectSpeedSetException.class, () -> {
			cruiseControl.setSpeedSet(-50);
		});
	}
	
	// Tests for setSpeedSet respecting speedLimit
	@Test
	public void testSetSpeedSetBelowSpeedLimit() throws IncorrectSpeedSetException, SpeedSetAboveSpeedLimitException {
		cruiseControl.setSpeedLimit(150);
		cruiseControl.setSpeedSet(100);
		assertEquals(100, cruiseControl.getSpeedSet());
	}
	
	@Test
	public void testSetSpeedSetEqualToSpeedLimit() throws IncorrectSpeedSetException, SpeedSetAboveSpeedLimitException {
		cruiseControl.setSpeedLimit(120);
		cruiseControl.setSpeedSet(120);
		assertEquals(120, cruiseControl.getSpeedSet());
	}
	
	@Test
	public void testSetSpeedSetAboveSpeedLimit() {
		cruiseControl.setSpeedLimit(120);
		assertThrows(SpeedSetAboveSpeedLimitException.class, () -> {
			cruiseControl.setSpeedSet(150);
		});
	}
	
	// Tests for setSpeedSet without speedLimit set
	@Test
	public void testSetSpeedSetWithoutSpeedLimitSet() throws IncorrectSpeedSetException, SpeedSetAboveSpeedLimitException {
		cruiseControl.setSpeedSet(200);
		assertEquals(200, cruiseControl.getSpeedSet());
	}
	
	// Tests for initialization
	@Test
	public void testInitializationSpeedSetIsNull() {
		assertNull(cruiseControl.getSpeedSet());
	}
	
	@Test
	public void testInitializationSpeedLimitIsNull() {
		assertNull(cruiseControl.getSpeedLimit());
	}
	
	// Additional edge case tests
	@Test
	public void testSetSpeedLimitThenSetSpeedSet() throws IncorrectSpeedSetException, SpeedSetAboveSpeedLimitException {
		cruiseControl.setSpeedLimit(100);
		cruiseControl.setSpeedSet(80);
		assertEquals(80, cruiseControl.getSpeedSet());
		assertEquals(100, cruiseControl.getSpeedLimit());
	}
	
	@Test
	public void testModifySpeedSetMultipleTimes() throws IncorrectSpeedSetException, SpeedSetAboveSpeedLimitException {
		cruiseControl.setSpeedSet(100);
		assertEquals(100, cruiseControl.getSpeedSet());
		
		cruiseControl.setSpeedSet(120);
		assertEquals(120, cruiseControl.getSpeedSet());
	}
	
}