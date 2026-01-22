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
	
	private CruiseControl control;
	private Speedometer speedometer;
	
	@BeforeEach
	public void setUp() {
		speedometer = mock(Speedometer.class);
		control = new CruiseControl(speedometer);
	}
	
	@Test
	public void cuandoAsignoVelocidadValidaDeberiaGuardarla() throws Exception {
		control.setSpeedSet(50);
		assertEquals(50, control.getSpeedSet());
	}
	
	@Test
	public void noDeberiaPermitirVelocidadCeroONegativa() {
		assertThrows(IncorrectSpeedSetException.class, () -> {
			control.setSpeedSet(0);
		});
		
		assertThrows(IncorrectSpeedSetException.class, () -> {
			control.setSpeedSet(-10);
		});
	}
	
	@Test
	public void noDeberiaDejarPasarElLimite() {
		control.setSpeedLimit(100);
		assertThrows(SpeedSetAboveSpeedLimitException.class, () -> {
			control.setSpeedSet(120);
		});
	}
	
	
	@Test
	public void alInicioNoHayVelocidadConfigurada() {
		assertNull(control.getSpeedSet());
	}
	
}