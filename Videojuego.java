
package gamevaultsearch;


public class Videojuego implements Comparable<Videojuego> {
    
    private int id;     //Identificador unico
    private String nombre;  //Nombre del juego
    private String genero;  //Genero (Accion, RPG, etc.)
    private double precio;  //Precio en colones
    private int stock;      //Unidades disponibles
    
    //Constructor
    public Videojuego(int id, String nombre, String genero, double precio, int stock) {
        this.id = id;
        this.nombre = nombre;
        this.genero = genero;
        this.precio = precio;
        this.stock = stock;
    }
    
    //Getters

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getGenero() {
        return genero;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }
    
    //Para ordenar por Id (necesario para busqueda binaria)
    @Override
    public int compareTo(Videojuego otro){
        return Integer.compare(this.id, otro.id);
    }

    @Override
    public String toString() {
        return String.format("[%d] %s - ₡%.0f (%d unid.)", id, nombre, genero, precio, stock);
    }
    
}
