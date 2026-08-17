public class Ejercicio2 {
    public static void main(String[] args) {
        double capital;
        double intereses;
        double total;

        System.out.println("ingrese el capital invertido:");
        capital=Double.parseDouble(System.console().readLine());
        
        intereses= capital*0.02;
        total= capital+intereses;

        System.out.println("el interes ganado es:"+ intereses);
        System.out.println("el interes ganado es:"+ total);
        
    }
}