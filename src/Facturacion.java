import java.util.Scanner;

public class Facturacion {
    public static void facturacion(){
        int cantidadComprar;
        final double impuesto = 0.21;
        double saldo;
        String nombreProducto;
        double precioProducto;
        double subtotal;
        double totalAPagar;
        int totalRedondeado;
        boolean puedeComprar= false;

        Scanner scan = new Scanner(System.in);


        System.out.println("Ingrese el nombre del producto: ");

        nombreProducto = scan.nextLine();
        System.out.println("Ingrese el precio del producto: ");
        precioProducto = scan.nextDouble();
        System.out.println("Ingrese la cantidad que quiere comprar: ");
        cantidadComprar = scan.nextInt();
        scan.nextLine();
        System.out.println("Ingrese su saldo: ");
        saldo = scan.nextDouble();

        subtotal = precioProducto * cantidadComprar;
        System.out.println("Subtotal: " + subtotal );
        totalAPagar = (subtotal* impuesto) + subtotal;
        System.out.println("Total a pagar: "+ totalAPagar );
        totalRedondeado  = (int) totalAPagar;
        System.out.println("Total a redondeado: "+ totalRedondeado );
        puedeComprar = totalRedondeado < saldo;
        System.out.println("puede comrprar?: " + puedeComprar);
    }

}

