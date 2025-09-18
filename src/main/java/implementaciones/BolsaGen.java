package implementaciones;

import excepciones.BolsaException;
import java.util.Arrays;

/**
*Para esta clase estaremos usando el tipo "t" 
 * @param <T>
 */
public class BolsaGen<T> {
    private T[] elementos;
    private int contador;
    /**
     * Para iniciar la capacidad utilizaremos el constructor
     * para defiir si es negativa utilizaremos la exception
     * @param capacidad
     */
    public BolsaGen(int capacidad) {
        if (capacidad < 0) {
            throw new BolsaException("No puede ser capacidad negativa");
        }
        elementos = (T[]) new Object[capacidad];
        contador = 0;
    }

    /**
     * Elemento para agregar
     * @param elemen
     */
    public void agregar(T elemen) {
        if (contador >= elementos.length) {
            elementos = Arrays.copyOf(elementos, elementos.length * 2 + 1);
        }
        elementos[contador++] = elemen;
    }

    /**
     * @param index es el indice
     * @return eel elem dque tiene la posicion
     */
    public T obtener(int index) {
        if (index < 0 || index >= contador) {
            throw new BolsaException("El indice quedo fuera del rango");
        }
        return elementos[index];
    }
    /**
     * @return el tamaño de la bolsa, y para devolverlo sea el caso
     */
    public int size() {
        return contador;
    }
    /**si la bolsa esta vacia marcara retorno
     */
    public boolean isEmpty() {
        return contador == 0;
    }
}
