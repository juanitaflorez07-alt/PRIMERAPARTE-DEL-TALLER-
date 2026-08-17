public class Ejercicio5 {

    public static void main(String[] args) {
        
        double parcial1;
        double parcial2;
        double parcial3;
        double examenfinal;
        double trabajofinal;
        double promedioparciales;
        double notafinal;

        System.out.println("ingrese la primeera nota parcial:");
        parcial1=Double.parseDouble(System.console().readLine());
        
        System.out.println("ingrese la segunda nota parcial:");
        parcial2=Double.parseDouble(System.console().readLine());
        
        System.out.println("ingrese la tercera nota parcial:");
        parcial3=Double.parseDouble(System.console().readLine());
        
        System.out.println("ingrese la nota de trabajo final:");
        examenfinal=Double.parseDouble(System.console().readLine());
        
        System.out.println("ingrese la nota del trabajo final:");
        trabajofinal=Double.parseDouble(System.console().readLine());


        promedioparciales=(parcial1+parcial2+parcial3)/3;
        notafinal=(promedioparciales*0.55)+(examenfinal*0.30)+(trabajofinal*0.15);

        System.out.println("la nota final es:"+notafinal);
    }
    
    
}
