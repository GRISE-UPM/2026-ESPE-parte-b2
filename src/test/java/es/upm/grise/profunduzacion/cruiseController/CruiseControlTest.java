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
	private Speedometer speedometer;
	
	@BeforeEach
	public void setUp() {
		speedometer = new Speedometer();
		cruiseControl = new CruiseControl(speedometer);
	}
	
	@Test
	public void smokeTest() {}
	
	@Test
	public void testSetSpeedSet_ZeroSpeed_ThrowsException() {
		assertThrows(IncorrectSpeedSetException.class, () -> {
			cruiseControl.setSpeedSet(0);
		}, "Debería lanzar IncorrectSpeedSetException cuando speedSet es 0");
	}
	
	@Test
	public void testSetSpeedSet_NegativeSpeed_ThrowsException() {
		assertThrows(IncorrectSpeedSetException.class, () -> {
			cruiseControl.setSpeedSet(-10);
		}, "Debería lanzar IncorrectSpeedSetException cuando speedSet es negativo");
	}
	
	@Test
	public void testSetSpeedSet_ZeroSpeed_DoesNotModifySpeedSet() {
		try {
			cruiseControl.setSpeedSet(0);
		} catch (Exception e) {
			
		}
		assertNull(cruiseControl.getSpeedSet(), "speedSet debería permanecer null tras una excepción");
	}
	
	@Test
	public void testSetSpeedSet_AboveSpeedLimit_ThrowsException() {
		cruiseControl.setSpeedLimit(100);
		assertThrows(SpeedSetAboveSpeedLimitException.class, () -> {
			cruiseControl.setSpeedSet(120);
		}, "Debería lanzar SpeedSetAboveSpeedLimitException cuando speedSet > speedLimit");
	}
	
	@Test
	public void testSetSpeedSet_AboveSpeedLimit_DoesNotModifySpeedSet() {
		cruiseControl.setSpeedLimit(100);
		try {
			cruiseControl.setSpeedSet(120);
		} catch (Exception e) {
			// Esperamos la excepción
		}
		assertNull(cruiseControl.getSpeedSet(), "speedSet no debería modificarse cuando se excede el límite");
	}
	
	@Test
	public void testSetSpeedSet_OneLessThanLimit_Succeeds() throws Exception {
		cruiseControl.setSpeedLimit(100);
		cruiseControl.setSpeedSet(99);
		assertEquals(99, cruiseControl.getSpeedSet(), "speedSet debería ser 99");
	}
	
	@Test
	public void testSetSpeedSet_OneMoreThanLimit_ThrowsException() {
		cruiseControl.setSpeedLimit(100);
		assertThrows(SpeedSetAboveSpeedLimitException.class, () -> {
			cruiseControl.setSpeedSet(101);
		}, "Debería lanzar excepción cuando speedSet es 1 más que el límite");
	}
	
	@Test
	public void testSetSpeedSet_CanBeModified() throws Exception {
		cruiseControl.setSpeedSet(80);
		assertEquals(80, cruiseControl.getSpeedSet());
		
		cruiseControl.setSpeedSet(100);
		assertEquals(100, cruiseControl.getSpeedSet(), "speedSet debería actualizarse al nuevo valor");
	}
	
	@Test
	public void testSetSpeedSet_AfterSettingSpeedLimit() throws Exception {
		cruiseControl.setSpeedSet(150);
		assertEquals(150, cruiseControl.getSpeedSet());
		
		cruiseControl.setSpeedLimit(120);
		cruiseControl.setSpeedSet(100);
		assertEquals(100, cruiseControl.getSpeedSet(), "speedSet debería cambiar respetando el nuevo límite");
	}

}