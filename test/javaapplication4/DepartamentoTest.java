package javaapplication4;

import static org.junit.Assert.*;
import org.junit.Test;

public class DepartamentoTest {

    @Test
    public void testAgregarEmpleado() throws Exception {
        Departamento d = new Departamento("Sistemas");
        Empleado e = new EmpleadoTemporal(1, "Ana", 1500, 6);

        d.agregarEmpleado(e);

        assertEquals(1, d.getEmpleados().size());
    }
}