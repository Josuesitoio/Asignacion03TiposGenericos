package implementaciones;

import excepciones.BolsaException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BolsaGenTest {

    @Test
    public void testConstructorCapacidadNegativa() {
        assertThrows(BolsaException.class, () -> {
            new BolsaGen<String>(-1);
        });
    }

    @Test
    public void testAgregarYObtener() {
        BolsaGen<String> bolsa = new BolsaGen<>(2);
        bolsa.agregar("Hello");
        bolsa.agregar("personitas");
        assertEquals("Holin", bolsa.obtener(0));
        assertEquals("people", bolsa.obtener(1));
    }

    @Test
    public void testObtenerIndiceInvalido() {
        BolsaGen<String> bolsa = new BolsaGen<>(1);
        bolsa.agregar("Holin");
        assertThrows(BolsaException.class, () -> bolsa.obtener(5));
    }

    @Test
    public void testSizeYIsEmpty() {
        BolsaGen<String> bolsa = new BolsaGen<>(1);
        assertTrue(bolsa.isEmpty());
        bolsa.agregar("Holin");
        assertEquals(1, bolsa.size());
        assertFalse(bolsa.isEmpty());
    }
}
