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
	
	// ========== TESTS DE INICIALIZACION ==========
	
	@Test
	public void testInicializacionSpeedSetEsNull() {
		// Al inicializar, speedSet debe ser null
		assertNull(cruiseControl.getSpeedSet());
	}
	
	@Test
	public void testInicializacionSpeedLimitEsNull() {
		// Al inicializar, speedLimit debe ser null
		assertNull(cruiseControl.getSpeedLimit());
	}
	
	// ========== TESTS DE setSpeedSet VALIDO ==========
	
	@Test
	public void testSetSpeedSetPositivo() throws Exception {
		cruiseControl.setSpeedSet(50);
		assertEquals(50, cruiseControl.getSpeedSet());
	}
	
	@Test
	public void testSetSpeedSetValorUno() throws Exception {
		// El valor mínimo válido es 1 (estrictamente mayor que cero)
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
		// Si no hay speedLimit, cualquier valor positivo es válido
		assertNull(cruiseControl.getSpeedLimit());
		cruiseControl.setSpeedSet(150);
		assertEquals(150, cruiseControl.getSpeedSet());
	}
	
	// ========== TESTS DE IncorrectSpeedSetException ==========
	
	@Test
	public void testSetSpeedSetCeroLanzaExcepcion() {
		// speedSet = 0 debe lanzar IncorrectSpeedSetException
		assertThrows(IncorrectSpeedSetException.class, () -> {
			cruiseControl.setSpeedSet(0);
		});
	}
	
	@Test
	public void testSetSpeedSetNegativoLanzaExcepcion() {
		// speedSet negativo debe lanzar IncorrectSpeedSetException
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
			// Verificar que speedSet sigue siendo null
			assertNull(cruiseControl.getSpeedSet());
		} catch (Exception e) {
			fail("Lanzó excepción incorrecta: " + e.getClass().getName());
		}
	}
	
	// ========== TESTS DE SpeedSetAboveSpeedLimitException ==========
	
	@Test
	public void testSetSpeedSetMayorQueSpeedLimitLanzaExcepcion() {
		// Establecer límite primero
		cruiseControl.setSpeedLimit(100);
		
		// Intentar establecer speedSet mayor que speedLimit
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
			// Verificar que speedSet sigue siendo null
			assertNull(cruiseControl.getSpeedSet());
		} catch (Exception e) {
			fail("Lanzó excepción incorrecta: " + e.getClass().getName());
		}
	}
	
	// ========== TESTS DE speedSet CON speedLimit ==========
	
	@Test
	public void testSetSpeedSetIgualASpeedLimit() throws Exception {
		// speedSet puede ser igual a speedLimit
		cruiseControl.setSpeedLimit(100);
		cruiseControl.setSpeedSet(100);
		assertEquals(100, cruiseControl.getSpeedSet());
	}
	
	@Test
	public void testSetSpeedSetMenorQueSpeedLimit() throws Exception {
		// speedSet puede ser menor que speedLimit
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
	
	// ========== TESTS DE CASOS LIMITE ==========
	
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
		// Primero establecer speedSet
		cruiseControl.setSpeedSet(80);
		assertEquals(80, cruiseControl.getSpeedSet());
		
		// Luego establecer speedLimit (no debería afectar el speedSet ya establecido)
		cruiseControl.setSpeedLimit(100);
		assertEquals(80, cruiseControl.getSpeedSet());
	}
}
