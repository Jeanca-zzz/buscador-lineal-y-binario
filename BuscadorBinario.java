
package gamevaultsearch;

public class BuscadorBinario {
    
    private int comparaciones;
    
    /**
     * Realiza una búsqueda binaria para encontrar un videojuego por su ID.
     * El arreglo debe estar ordenado por ID de menor a mayor.
     * 
     * @return posición donde se encuentra el ID o -1 si no existe.
     */
    public int buscaPorId(Videojuego[] arreglo, int idBuscado){
        comparaciones = 0;
        
        int izquierda = 0;                 // Límite inferior de la búsqueda
        int derecha = arreglo.length - 1;  // Límite superior de la búsqueda
        
        while (izquierda <= derecha){
            comparaciones++;
            
            // Calculamos el índice central del rango actual
            int medio = izquierda + (derecha - izquierda) / 2;
            int idActual = arreglo[medio].getId();
            
            // Verificamos si encontramos el ID buscado
            if (idActual == idBuscado){
               return medio;
            } 
            // Si el ID en medio es menor, avanzamos hacia la parte derecha del arreglo
            else if (idActual < idBuscado){
                izquierda = medio + 1;
            } 
            // Si es mayor, reducimos la búsqueda hacia la parte izquierda
            else{
                derecha = medio - 1;
            }
        }
        
        // Si salimos del ciclo, el elemento no se encontró
        return -1;
    }
    
    // Devuelve cuántas comparaciones se realizaron en la última búsqueda
    public int getComparaciones(){
        return comparaciones;
    }
}
