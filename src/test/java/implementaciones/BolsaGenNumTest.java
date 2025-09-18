package implementaciones;

import excepciones.BolsaException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BolsaGenNumTest {

    @Test
    public void testSumaPromedioMayores() {
        BolsaGenNum<Integer> bolsa = new BolsaGenNum<>(5);
        bolsa.agregar(10);
        bolsa.agregar(20);
        bolsa.agregar(30);

        assertEquals(60.0, bolsa.suma());
        assertEquals(20.0, bolsa.promedio());
        assertEquals(1, bolsa.mayores());
    }

    @Test
    public void testExcepcionSiVacia() {
        BolsaGenNum<Double> bolsa = new BolsaGenNum<>(3);
        assertThrows(BolsaException.class, () -> bolsa.suma());
        assertThrows(BolsaException.class, () -> bolsa.promedio());
        assertThrows(BolsaException.class, () -> bolsa.mayores());
    }
}
