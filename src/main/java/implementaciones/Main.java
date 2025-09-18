package implementaciones;
/***
 * @author Alejandra
 * El main para probar
 */
public class Main {
    public static void main(String[] args) {
        BolsaGen<String> bolsaStrings = new BolsaGen<>(4);
        bolsaStrings.agregar("Holiwi");   
        bolsaStrings.agregar("personitas");
        System.out.println("Elemento inicia en [0]: " + bolsaStrings.obtener(0));
        System.out.println("Tamanio de la bolsa: " + bolsaStrings.size());

        BolsaGenNum<Integer> bolsaNumeros = new BolsaGenNum<>(10);
        bolsaNumeros.agregar(12);
        bolsaNumeros.agregar(4);
        bolsaNumeros.agregar(17);

        System.out.println("La suma es: " + bolsaNumeros.suma());
        System.out.println("El promedio es: " + bolsaNumeros.promedio());
        System.out.println("Los mayores al promedio son: " + bolsaNumeros.mayores());
    }
}
