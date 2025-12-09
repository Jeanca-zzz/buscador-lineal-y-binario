
package gamevaultsearch;

public class BuscadorLineal {
    
    // Contador de comparaciones realizadas en la última búsqueda
    private int comparaciones;
    
    /**
     * Busca un videojuego por su ID usando búsqueda lineal.
     *
     * @param arreglo Arreglo de videojuegos.
     * @param idBuscado ID del videojuego a buscar.
     * @return Índice del videojuego o -1 si no existe.
     */
    public int buscarPorId(Videojuego[] arreglo, int idBuscado){
        comparaciones = 0;
        
        for (int i = 0; i < arreglo.length; i++){
            comparaciones++;
            
            // Compara el ID actual con el ID que se está buscando
            if (arreglo[i].getId() == idBuscado){
                return i;   // Encontrado
            }
        }
        return -1;  // No encontrado
    }
    
    /**
     * Busca videojuegos cuyo nombre contenga el texto dado (búsqueda parcial).
     * Puede devolver múltiples coincidencias.
     *
     * @param arreglo Arreglo de videojuegos.
     * @param texto Texto a buscar dentro del nombre.
     * @return Arreglo con todos los videojuegos cuyo nombre contiene el texto.
     */
    public Videojuego[] buscarPorNombre(Videojuego[] arreglo, String texto){
        comparaciones = 0;
        
        // PRIMER RECORRIDO: contar cuántos nombres coinciden
        int contador = 0;
        for (Videojuego v : arreglo){
            comparaciones++;
            if (v.getNombre().toLowerCase().contains(texto.toLowerCase())){
                contador++;
            }
        }
        
        // Crear arreglo de resultados con el tamaño exacto
        Videojuego[] resultados = new Videojuego[contador];
        int indice = 0;
        
        // SEGUNDO RECORRIDO: llenar el arreglo de resultados
        for (Videojuego v : arreglo){
            if (v.getNombre().toLowerCase().contains(texto.toLowerCase())){
                resultados[indice++] = v;
            }
        }
        return resultados;
    }
    
    /**
     * Devuelve cuántas comparaciones se hicieron en la última búsqueda.
     */
    public int getComparaciones(){
        return comparaciones;
    }
    
    
    /**
     * Busca todos los videojuegos que pertenecen a un género específico.
     * Utiliza dos recorridos: uno para contar coincidencias y otro para copiarlas.
     *
     * @param arreglo Arreglo de videojuegos.
     * @param genero Género a buscar (por ejemplo: "Acción", "RPG").
     * @return Arreglo con todos los videojuegos de ese género.
     */
    public Videojuego[] buscarPorGenero(Videojuego[] arreglo, String genero) {
        // Reinicia el contador de comparaciones
        comparaciones = 0;

        // PRIMER RECORRIDO: contar cuántos videojuegos coinciden con el género
        int contador = 0;
        for (Videojuego v : arreglo) {
            comparaciones++; // Cada comparación de género se cuenta

            // Se compara ignorando mayúsculas/minúsculas
            if (v.getGenero().equalsIgnoreCase(genero)) {
                contador++;
            }
        }

        // Crear arreglo de resultados con el tamaño exacto
        Videojuego[] resultados = new Videojuego[contador];
        int indice = 0;

        // SEGUNDO RECORRIDO: copiar los videojuegos que coinciden al arreglo final
        for (Videojuego v : arreglo) {
            if (v.getGenero().equalsIgnoreCase(genero)) {
                resultados[indice++] = v;
            }
        }

        return resultados;
    }

    /**
     * Busca videojuegos cuyo precio esté dentro del rango [min, max].
     *
     * @param arreglo Arreglo de videojuegos.
     * @param min Precio mínimo (incluido).
     * @param max Precio máximo (incluido).
     * @return Arreglo con los videojuegos dentro del rango de precio.
     */
    public Videojuego[] buscarPorRangoPrecio(Videojuego[] arreglo, double min, double max) {
        comparaciones = 0;

        // PRIMER RECORRIDO: contar la cantidad de juegos dentro del rango de precio
        int contador = 0;
        for (Videojuego v : arreglo) {
            comparaciones++; // Se cuenta cada revisión de precio

            if (v.getPrecio() >= min && v.getPrecio() <= max) {
                contador++;
            }
        }

        // Crear arreglo con el tamaño exacto de coincidencias
        Videojuego[] resultados = new Videojuego[contador];
        int indice = 0;

        // SEGUNDO RECORRIDO: agregar los videojuegos que cumplen el rango
        for (Videojuego v : arreglo) {
            if (v.getPrecio() >= min && v.getPrecio() <= max) {
                resultados[indice++] = v;
            }
        }

        return resultados;
    }

    /**
     * Retorna todos los videojuegos que tienen stock mayor a 0.
     *
     * @param arreglo Arreglo de videojuegos.
     * @return Arreglo con los videojuegos que tienen unidades disponibles.
     */
    public Videojuego[] buscarConStock(Videojuego[] arreglo) {
        comparaciones = 0;

        // PRIMER RECORRIDO: contar cuántos juegos tienen stock disponible
        int contador = 0;
        for (Videojuego v : arreglo) {
            comparaciones++; // Se cuenta cada revisión de stock

            if (v.getStock() > 0) {
                contador++;
            }
        }

        // Crear arreglo con el tamaño exacto de resultados
        Videojuego[] resultados = new Videojuego[contador];
        int indice = 0;

        // SEGUNDO RECORRIDO: agregar juegos con stock al arreglo de resultados
        for (Videojuego v : arreglo) {
            if (v.getStock() > 0) {
                resultados[indice++] = v;
            }
        }

        return resultados;
    }
}
