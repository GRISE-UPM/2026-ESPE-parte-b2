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
	
	// Tests para la inicialización
	@Test
	public void testSpeedSetIsNullAfterInitialization() {
		System.out.println("\n=== Test: speedSet es null tras inicialización ===");
		System.out.println("Verificando que speedSet = null...");
		assertNull(cruiseControl.getSpeedSet(), "speedSet debe ser null tras la inicialización");
		System.out.println("✓ ÉXITO: speedSet es null como se esperaba");
	}
	
	@Test
	public void testSpeedLimitIsNullAfterInitialization() {
		System.out.println("\n=== Test: speedLimit es null tras inicialización ===");
		System.out.println("Verificando que speedLimit = null...");
		assertNull(cruiseControl.getSpeedLimit(), "speedLimit debe ser null tras la inicialización");
		System.out.println("✓ ÉXITO: speedLimit es null como se esperaba");
	}
	
	// Tests para setSpeedSet con valores válidos
	@Test
	public void testSetSpeedSetWithPositiveValue() throws IncorrectSpeedSetException, SpeedSetAboveSpeedLimitException {
		System.out.println("\n=== Test: establecer speedSet con valor positivo ===");
		int speedValue = 50;
		System.out.println("Ingresando speedSet = " + speedValue);
		cruiseControl.setSpeedSet(speedValue);
		assertEquals(50, cruiseControl.getSpeedSet(), "speedSet debe ser 50");
		System.out.println("✓ ÉXITO: speedSet establecido correctamente en " + cruiseControl.getSpeedSet());
	}
	
	@Test
	public void testSetSpeedSetWithMinimumPositiveValue() throws IncorrectSpeedSetException, SpeedSetAboveSpeedLimitException {
		System.out.println("\n=== Test: establecer speedSet con valor mínimo positivo ===");
		int speedValue = 1;
		System.out.println("Ingresando speedSet = " + speedValue);
		cruiseControl.setSpeedSet(speedValue);
		assertEquals(1, cruiseControl.getSpeedSet(), "speedSet debe ser 1");
		System.out.println("✓ ÉXITO: speedSet establecido correctamente en " + cruiseControl.getSpeedSet());
	}
	
	// Tests para setSpeedSet con valores inválidos (cero o negativos)
	@Test
	public void testSetSpeedSetWithZeroThrowsException() {
		System.out.println("\n=== Test: establecer speedSet con valor cero ===");
		int speedValue = 0;
		System.out.println("Ingresando speedSet = " + speedValue + " (valor inválido)");
		try {
			cruiseControl.setSpeedSet(speedValue);
			System.out.println("✗ ERROR: No se lanzó la excepción esperada");
		} catch (IncorrectSpeedSetException e) {
			System.out.println("✓ ÉXITO: Se lanzó IncorrectSpeedSetException como se esperaba");
		} catch (Exception e) {
			System.out.println("✗ ERROR: Se lanzó una excepción incorrecta: " + e.getClass().getName());
		}
		assertThrows(IncorrectSpeedSetException.class, () -> {
			cruiseControl.setSpeedSet(0);
		}, "Debe lanzar IncorrectSpeedSetException cuando speedSet es 0");
	}
	
	@Test
	public void testSetSpeedSetWithNegativeValueThrowsException() {
		System.out.println("\n=== Test: establecer speedSet con valor negativo ===");
		int speedValue = -10;
		System.out.println("Ingresando speedSet = " + speedValue + " (valor inválido)");
		try {
			cruiseControl.setSpeedSet(speedValue);
			System.out.println("✗ ERROR: No se lanzó la excepción esperada");
		} catch (IncorrectSpeedSetException e) {
			System.out.println("✓ ÉXITO: Se lanzó IncorrectSpeedSetException como se esperaba");
		} catch (Exception e) {
			System.out.println("✗ ERROR: Se lanzó una excepción incorrecta: " + e.getClass().getName());
		}
		assertThrows(IncorrectSpeedSetException.class, () -> {
			cruiseControl.setSpeedSet(-10);
		}, "Debe lanzar IncorrectSpeedSetException cuando speedSet es negativo");
	}
	
	@Test
	public void testSetSpeedSetWithNegativeValueMinusOneThrowsException() {
		System.out.println("\n=== Test: establecer speedSet con valor -1 ===");
		int speedValue = -1;
		System.out.println("Ingresando speedSet = " + speedValue + " (valor inválido)");
		try {
			cruiseControl.setSpeedSet(speedValue);
			System.out.println("✗ ERROR: No se lanzó la excepción esperada");
		} catch (IncorrectSpeedSetException e) {
			System.out.println("✓ ÉXITO: Se lanzó IncorrectSpeedSetException como se esperaba");
		} catch (Exception e) {
			System.out.println("✗ ERROR: Se lanzó una excepción incorrecta: " + e.getClass().getName());
		}
		assertThrows(IncorrectSpeedSetException.class, () -> {
			cruiseControl.setSpeedSet(-1);
		}, "Debe lanzar IncorrectSpeedSetException cuando speedSet es -1");
	}
	
	// Tests para setSpeedSet cuando speedLimit está establecido
	@Test
	public void testSetSpeedSetEqualToSpeedLimit() throws IncorrectSpeedSetException, SpeedSetAboveSpeedLimitException {
		System.out.println("\n=== Test: speedSet igual a speedLimit ===");
		int limitValue = 100;
		int speedValue = 100;
		System.out.println("Estableciendo speedLimit = " + limitValue);
		cruiseControl.setSpeedLimit(limitValue);
		System.out.println("Ingresando speedSet = " + speedValue);
		cruiseControl.setSpeedSet(speedValue);
		assertEquals(100, cruiseControl.getSpeedSet(), "speedSet debe poder ser igual a speedLimit");
		System.out.println("✓ ÉXITO: speedSet = " + cruiseControl.getSpeedSet() + " es igual a speedLimit = " + cruiseControl.getSpeedLimit());
	}
	
	@Test
	public void testSetSpeedSetBelowSpeedLimit() throws IncorrectSpeedSetException, SpeedSetAboveSpeedLimitException {
		System.out.println("\n=== Test: speedSet menor que speedLimit ===");
		int limitValue = 100;
		int speedValue = 80;
		System.out.println("Estableciendo speedLimit = " + limitValue);
		cruiseControl.setSpeedLimit(limitValue);
		System.out.println("Ingresando speedSet = " + speedValue);
		cruiseControl.setSpeedSet(speedValue);
		assertEquals(80, cruiseControl.getSpeedSet(), "speedSet debe poder ser menor que speedLimit");
		System.out.println("✓ ÉXITO: speedSet = " + cruiseControl.getSpeedSet() + " es menor que speedLimit = " + cruiseControl.getSpeedLimit());
	}
	
	@Test
	public void testSetSpeedSetAboveSpeedLimitThrowsException() {
		System.out.println("\n=== Test: speedSet supera speedLimit ===");
		int limitValue = 100;
		int speedValue = 101;
		System.out.println("Estableciendo speedLimit = " + limitValue);
		cruiseControl.setSpeedLimit(limitValue);
		System.out.println("Ingresando speedSet = " + speedValue + " (supera el límite)");
		try {
			cruiseControl.setSpeedSet(speedValue);
			System.out.println("✗ ERROR: No se lanzó la excepción esperada");
		} catch (SpeedSetAboveSpeedLimitException e) {
			System.out.println("✓ ÉXITO: Se lanzó SpeedSetAboveSpeedLimitException como se esperaba");
		} catch (Exception e) {
			System.out.println("✗ ERROR: Se lanzó una excepción incorrecta: " + e.getClass().getName());
		}
		assertThrows(SpeedSetAboveSpeedLimitException.class, () -> {
			cruiseControl.setSpeedSet(101);
		}, "Debe lanzar SpeedSetAboveSpeedLimitException cuando speedSet supera speedLimit");
	}
	
	@Test
	public void testSetSpeedSetAboveSpeedLimitWithLargeDifferenceThrowsException() {
		System.out.println("\n=== Test: speedSet supera significativamente speedLimit ===");
		int limitValue = 100;
		int speedValue = 150;
		System.out.println("Estableciendo speedLimit = " + limitValue);
		cruiseControl.setSpeedLimit(limitValue);
		System.out.println("Ingresando speedSet = " + speedValue + " (supera significativamente el límite)");
		try {
			cruiseControl.setSpeedSet(speedValue);
			System.out.println("✗ ERROR: No se lanzó la excepción esperada");
		} catch (SpeedSetAboveSpeedLimitException e) {
			System.out.println("✓ ÉXITO: Se lanzó SpeedSetAboveSpeedLimitException como se esperaba");
		} catch (Exception e) {
			System.out.println("✗ ERROR: Se lanzó una excepción incorrecta: " + e.getClass().getName());
		}
		assertThrows(SpeedSetAboveSpeedLimitException.class, () -> {
			cruiseControl.setSpeedSet(150);
		}, "Debe lanzar SpeedSetAboveSpeedLimitException cuando speedSet supera significativamente speedLimit");
	}
	
	// Test para verificar que speedSet puede establecerse sin speedLimit
	@Test
	public void testSetSpeedSetWithoutSpeedLimitSet() throws IncorrectSpeedSetException, SpeedSetAboveSpeedLimitException {
		System.out.println("\n=== Test: establecer speedSet sin speedLimit definido ===");
		int speedValue = 120;
		System.out.println("speedLimit no está establecido (null)");
		System.out.println("Ingresando speedSet = " + speedValue);
		cruiseControl.setSpeedSet(speedValue);
		assertEquals(120, cruiseControl.getSpeedSet(), "speedSet debe poder establecerse sin un speedLimit definido");
		System.out.println("✓ ÉXITO: speedSet = " + cruiseControl.getSpeedSet() + " establecido sin restricción de speedLimit");
	}
	
	// Smoke test - Prueba básica de funcionamiento
	@Test
	public void smokeTest() throws IncorrectSpeedSetException, SpeedSetAboveSpeedLimitException {
		System.out.println("\n=== Smoke Test: Funcionalidad básica del sistema ===");
		Speedometer speedometer = new Speedometer();
		CruiseControl cruiseControl = new CruiseControl(speedometer);
		int speedValue = 60;
		System.out.println("Creando instancias de Speedometer y CruiseControl");
		System.out.println("Ingresando speedSet = " + speedValue);
		cruiseControl.setSpeedSet(speedValue);
		assertEquals(60, cruiseControl.getSpeedSet(), "El sistema básico debe funcionar correctamente");
		System.out.println("✓ ÉXITO: Sistema básico funciona correctamente, speedSet = " + cruiseControl.getSpeedSet());
	}
	
}