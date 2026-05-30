package model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

import org.junit.Test;

public class EmpleadoTest {

	@Test
	public void empleadosConElMismoNombreDeberianSerIguales() {
		Empleado e1 = new Empleado("Juan", Roles.PROGRAMADOR, 4);
		Empleado e2 = new Empleado("Juan", Roles.ARQUITECTO, 1);

		assertEquals("Dos empleados con el mismo nombre deben ser iguales", e1, e2);
		assertEquals("El hashCode debe coincidir si los nombres son iguales", e1.hashCode(), e2.hashCode());
	}

	@Test
	public void empleadosConDistintoNombreNoDeberianSerIguales() {
		Empleado e1 = new Empleado("Juan", Roles.PROGRAMADOR, 8);
		Empleado e2 = new Empleado("Pedro", Roles.PROGRAMADOR, 8);

		assertNotEquals("Empleados con distinto nombre no deben ser iguales", e1, e2);
	}
}