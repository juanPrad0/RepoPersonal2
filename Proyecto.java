import java.util.Scanner;
public class Proyecto{
    public static void main(String[]args){
        Carrito miCarro = new Carrito("",0);
        System.out.println("Hola mundo");
        int opcion;
        String linea;
        Scanner e = new Scanner(System.in);
        do{
            System.out.println("1)Agregar");
            System.out.println("2)Quitar");
            System.out.println("3)Mostrar articulos");
            System.out.println("4)Salir");
            System.out.print(">");
            opcion=e.nextInt();
            e.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Dame tu articulo: ");
                    miCarro.articulo= e.nextLine();
                    System.out.print("Dame el precio de tu articulo: ");
                    miCarro.precio = Integer.parseInt(e.nextLine());
                    miCarro.carro();
                    break;
                case 2:
                    System.out.println("Que articulo quieres borrar?");
                    miCarro.verCarro();
                    System.out.print("Escribe el nombre >");
                    linea= e.nextLine();
                    miCarro.eliminarCarro(linea);
                    break;
                case 3:
                    miCarro.verCarro();
                    break;
                case 4:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion no valida");
                    break;
                    }
                }while(opcion!=4);
    e.close();
    }
}