package exercice1;

public class MainEx1 {
    public static void main(String[] args) {
        try {
            EntierNaturel e = new EntierNaturel(5);
            e.decrementer();
            System.out.println("Valeur : " + e.getVal());

            e.setVal(-3);
        } catch (NombreNegatifException ex) {
            System.out.println(ex.getMessage());
            System.out.println("Valeur erronée : " + ex.getValeurErronee());
        }
    }
}
