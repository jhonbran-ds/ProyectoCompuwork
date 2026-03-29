package javaapplication4;
import static org.junit.Assert.*;
import org.junit.Test;

public class EmpleadoTest {

    @Test
    public void testSalarioPermanente() {
        Empleado e = new EmpleadoPermanente(1, "Carlos", 2000, 500);
        assertEquals(2500, e.calcularSalario(), 0);
    }

    @Test
    public void testSalarioTemporal() {
        Empleado e = new EmpleadoTemporal(2, "Ana", 1500, 6);
        assertEquals(1500, e.calcularSalario(), 0);
    }
}