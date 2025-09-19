import java.util.HashMap;

public class Carrito {
    String articulo;
    int precio;
    HashMap<String , Integer> carroCompleto = new HashMap<String, Integer>();
    public Carrito(String articulo,int precio){
        this.articulo=articulo;
        this.precio=precio;
    }

    public void carro(){
        carroCompleto.put(articulo,precio);
    }

    public void verCarro(){
        System.out.println("\n");
        for(String articulos:carroCompleto.keySet()){
            System.out.print("Articulo: "+ articulos + "  ");
            System.out.println("Precio: "+ carroCompleto.get(articulos)+"$");
        }
        System.out.println("\n");
    }

    public void eliminarCarro(String artEliminar){
        if (carroCompleto.containsKey(artEliminar)) {
            carroCompleto.remove(artEliminar);
        }
        else{
            System.out.println("Ese articulo no esta en tu carro");
        }
    }
}
