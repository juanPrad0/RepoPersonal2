public class Operaciones {
    int a;
    int b;
    int resultado;
    Operaciones(int a, int b){
        this.a=a;
        this.b=b;
    }

    public String suma(){
        resultado=a+b;
        return "La suma es: "+ resultado;
    }

    public static String resta(int a,int b){
        return "La resta es: "+ (a-b);
    }

    public void menu(){
        System.out.println("1)Nombre");
        System.out.println("2)Apellido");
        System.out.println("3)Edad");
        System.out.println("4)Salir");
        System.out.print(">");
    }
}