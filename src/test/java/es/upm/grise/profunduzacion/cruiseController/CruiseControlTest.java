package es.upm.grise.profunduzacion.cruiseController;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import es.upm.grise.profundizacion.cruiseControl.CruiseControl;
import es.upm.grise.profundizacion.cruiseControl.Speedometer;
import es.upm.grise.profundizacion.exceptions.IncorrectSpeedSetException;
import es.upm.grise.profundizacion.exceptions.SpeedSetAboveSpeedLimitException;

/**
 * Pruebas unitarias para CruiseControl
 */
class CruiseControlTest {
	
	private CruiseControl cruiseControl;
	private Speedometer speedometer;
	
	@BeforeEach
	public void setUp() {
		speedometer = new Speedometer();
		cruiseControl = new CruiseControl(speedometer);
	}
	
	
	@Test
	public void testInicializacionSpeedSetEsNull() {
		assertNull(cruiseControl.getSpeedSet());
	}
	
	@Test
	public void testInicializacionSpeedLimitEsNull() {
		assertNull(cruiseControl.getSpeedLimit());
	}
	
	
	@Test
	public void testSetSpeedSetPositivo() throws Exception {
		cruiseControl.setSpeedSet(50);
		assertEquals(50, cruiseControl.getSpeedSet());
	}
	
	@Test
	public void testSetSpeedSetValorUno() throws Exception {
		cruiseControl.setSpeedSet(1);
		assertEquals(1, cruiseControl.getSpeedSet());
	}
	
	@Test
	public void testSetSpeedSetValorGrande() throws Exception {
		cruiseControl.setSpeedSet(200);
		assertEquals(200, cruiseControl.getSpeedSet());
	}
	
	@Test
	public void testSetSpeedSetSinSpeedLimitEstablecido() throws Exception {
		assertNull(cruiseControl.getSpeedLimit());
		cruiseControl.setSpeedSet(150);
		assertEquals(150, cruiseControl.getSpeedSet());
	}
	
	
	@Test
	public void testSetSpeedSetCeroLanzaExcepcion() {
		assertThrows(IncorrectSpeedSetException.class, () -> {
			cruiseControl.setSpeedSet(0);
		});
	}
	
	@Test
	public void testSetSpeedSetNegativoLanzaExcepcion() {
		assertThrows(IncorrectSpeedSetException.class, () -> {
			cruiseControl.setSpeedSet(-10);
		});
	}
	
	@Test
	public void testSetSpeedSetNegativoGrandeLanzaExcepcion() {
		assertThrows(IncorrectSpeedSetException.class, () -> {
			cruiseControl.setSpeedSet(-100);
		});
	}
	
	@Test
	public void testSetSpeedSetCeroNoModificaValor() {
		try {
			cruiseControl.setSpeedSet(0);
			fail("Debería haber lanzado IncorrectSpeedSetException");
		} catch (IncorrectSpeedSetException e) {
			assertNull(cruiseControl.getSpeedSet());
		} catch (Exception e) {
			fail("Lanzó excepción incorrecta: " + e.getClass().getName());
		}
	}
	
	
	@Test
	public void testSetSpeedSetMayorQueSpeedLimitLanzaExcepcion() {
		cruiseControl.setSpeedLimit(100);
		
		assertThrows(SpeedSetAboveSpeedLimitException.class, () -> {
			cruiseControl.setSpeedSet(101);
		});
	}
	
	@Test
	public void testSetSpeedSetMuchoMayorQueSpeedLimitLanzaExcepcion() {
		cruiseControl.setSpeedLimit(50);
		
		assertThrows(SpeedSetAboveSpeedLimitException.class, () -> {
			cruiseControl.setSpeedSet(200);
		});
	}
	
	@Test
	public void testSetSpeedSetMayorQueSpeedLimitNoModificaValor() {
		cruiseControl.setSpeedLimit(100);
		
		try {
			cruiseControl.setSpeedSet(150);
			fail("Debería haber lanzado SpeedSetAboveSpeedLimitException");
		} catch (SpeedSetAboveSpeedLimitException e) {
			assertNull(cruiseControl.getSpeedSet());
		} catch (Exception e) {
			fail("Lanzó excepción incorrecta: " + e.getClass().getName());
		}
	}
	
	
	@Test
	public void testSetSpeedSetIgualASpeedLimit() throws Exception {
		cruiseControl.setSpeedLimit(100);
		cruiseControl.setSpeedSet(100);
		assertEquals(100, cruiseControl.getSpeedSet());
	}
	
	@Test
	public void testSetSpeedSetMenorQueSpeedLimit() throws Exception {
		cruiseControl.setSpeedLimit(100);
		cruiseControl.setSpeedSet(80);
		assertEquals(80, cruiseControl.getSpeedSet());
	}
	
	@Test
	public void testSetSpeedSetMuchoMenorQueSpeedLimit() throws Exception {
		cruiseControl.setSpeedLimit(200);
		cruiseControl.setSpeedSet(10);
		assertEquals(10, cruiseControl.getSpeedSet());
	}
		
	@Test
	public void testSetSpeedSetJustoPorDebajoDeSpeedLimit() throws Exception {
		cruiseControl.setSpeedLimit(100);
		cruiseControl.setSpeedSet(99);
		assertEquals(99, cruiseControl.getSpeedSet());
	}
	
	@Test
	public void testSetSpeedSetJustoPorEncimaDeSpeedLimitLanzaExcepcion() {
		cruiseControl.setSpeedLimit(100);
		
		assertThrows(SpeedSetAboveSpeedLimitException.class, () -> {
			cruiseControl.setSpeedSet(101);
		});
	}
	
	@Test
	public void testCambiarSpeedSetMultiplesVeces() throws Exception {
		cruiseControl.setSpeedSet(50);
		assertEquals(50, cruiseControl.getSpeedSet());
		
		cruiseControl.setSpeedSet(75);
		assertEquals(75, cruiseControl.getSpeedSet());
		
		cruiseControl.setSpeedSet(30);
		assertEquals(30, cruiseControl.getSpeedSet());
	}
	
	@Test
	public void testEstablecerSpeedLimitDespuesDeSpeedSet() throws Exception {
		cruiseControl.setSpeedSet(80);
		assertEquals(80, cruiseControl.getSpeedSet());
		
		cruiseControl.setSpeedLimit(100);
		assertEquals(80, cruiseControl.getSpeedSet());
	}
}
