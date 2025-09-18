package implementaciones;
import excepciones.BolsaException;
/**
 * @param <T> el tipo de nunmero
 */
public class BolsaGenNum<T extends Number> extends BolsaGen<T> {
    /**
     * El contructor para la capacidad
     * @param capacidad
     */
    public BolsaGenNum(int capacidad) {
        super(capacidad);
    }
    /**
     * Realizamos la parte de las sumas
     * @return 
     */
    public double suma() {
        if (isEmpty()) {
            throw new BolsaException("La bolsa se encuentra vacia");
        }
        double suma = 0;
        for (int i = 0; i < size(); i++) {
            suma += obtener(i).doubleValue();
        }
        return suma;
    }
    /**
     * Claculamos promedio
     * @return 
     */
    public double promedio() {
        if (isEmpty()) {
            throw new BolsaException("La bolsa se encuentra vacia");
        }
        return suma() / size();
    }
    /**
     * Se devolveran los numeros que sean mayores
     * a los que tenemos promedio 
     * @return 
     */
    public int mayores() {
        if (isEmpty()) {
            throw new BolsaException("La bolsa se encuentra vacia");
        }
        double prom = promedio();
        int count = 0;
        for (int i = 0; i < size(); i++) {
            if (obtener(i).doubleValue() > prom) {
                count++;
            }
        }
        return count;
    }
}
