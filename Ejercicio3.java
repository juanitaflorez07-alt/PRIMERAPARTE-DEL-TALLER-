public class Ejercicio3 {
    
    public static void main(String[] args) {
        double sueldoBase;
        double venta1;
        double venta2;
        double venta3;
        double totalventas;
        double comision;
        double sueldototal;

        System.out.println("Ingrese el sueldo base:");
        sueldoBase=Double.parseDouble(System.console().readLine());

        System.out.println("Ingrese venta 1:");
        venta1=Double.parseDouble(System.console().readLine());

        System.out.println("Ingrese venta 2:");
        venta2=Double.parseDouble(System.console().readLine());

        System.out.println("Ingrese venta 3:");
        venta3=Double.parseDouble(System.console().readLine());

        totalventas=venta1+venta2+venta3;
        comision=totalventas*0.10;
        sueldototal= sueldoBase+comision;

        System.err.println("la comision es de:"+comision);
        System.out.println("El sueldo totales."+sueldototal);
           
}
}