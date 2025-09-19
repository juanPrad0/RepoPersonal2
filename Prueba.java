//import java.util.ArrayList;
import java.util.Scanner;
import java.util.LinkedList;

public class Prueba{
    public static void main(String[]args){
        LinkedList <Integer> lista = new LinkedList<Integer>();
        Scanner e = new Scanner(System.in);
        for(String val:args){
            lista.add(Integer.parseInt(val));
        }
        System.out.print("Dame un numero extra: ");
        int opcion = e.nextInt();
        e.nextLine();////////////Limpia el scanner despues de nextInt nadamas
        int res= suma(lista.get(0),lista.get(1),lista.get(2),opcion);
        System.out.println("El resultado de tu suma es: "+ res);
        //Uso de la clase Operaciones el metodo suma en el objeto "o"
        Operaciones o = new Operaciones(lista.get(1), lista.get(2));
        System.out.println(o.suma());
        //Uso del metodo static resta de la clase Operaciones
        System.out.println(Operaciones.resta(opcion,lista.get(0)));
        System.out.print("Dame un string: ");
        String linea = e.nextLine();
        System.out.println("Tu linea es: "+ linea);
        linea="";
        do{
            o.menu();
            opcion=e.nextInt();
            e.nextLine();
            switch (opcion) {
                case 1:
                    System.out.print("Dame tu nombre: ");
                    linea += e.nextLine();
                    break;
                case 2:
                    System.out.print("Dame tu apellido: ");
                    linea += " " + e.nextLine();
                    break;
                case 3:
                    System.out.print("Dame tu edad: ");
                    linea += " ,edad " + e.nextLine();
                    break;
                case 4:
                    System.out.println("Tus datos son:");
                    System.out.println(linea);
                    System.out.println("Saliendo...");
                    break;
                default:
                    break;
            }
        }while(opcion!=4);
        e.close();
    }

    public static int suma(int a,int b, int c,int d){
        int res=a + b + c + d;
        return res;
    }
}