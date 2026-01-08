import java.util.Collections;
import java.util.Scanner;

public class principal {
    public static void main(String[] args) {
        Scanner lectura = new Scanner(System.in);
        System.out.println("Escribe el limite de la tarjeta");
        double limite = lectura.nextDouble();
        TarjetaDeCredito tarjeta = new TarjetaDeCredito(limite);

        int salir = 1;
        while (salir != 0) {
            System.out.println("Escribe la descripcion de la compra");
            String descripcion = lectura.next();

            System.out.println("Escriba el valor de la compra: ");
            double valor = Double.valueOf(lectura.next());

            Compra compra = new Compra(valor, descripcion);
            boolean compraRealizada = tarjeta.lanzarCompra(compra);
            if (compraRealizada) {
                System.out.println("Compra realizada!");
                System.out.println("Escriba 0 psra salir o 1 para continuar");
                salir = lectura.nextInt();
            }else{
                System.out.println("Saldo insuficiente!");
                salir = 0;
            }
        }
        System.out.println("_______________");
        System.out.println("COMPRA REALIZADA: \n");
Collections.sort(tarjeta.getListaDeCompra());
        for (Compra compra : tarjeta.getListaDeCompra()){
            System.out.println(compra.getDescripcion() + "-" +compra.getValor());
        }
        System.out.println("_______________");
        System.out.println("\n saldo de la tarjeta: " + tarjeta.getSaldo());

    }
}
