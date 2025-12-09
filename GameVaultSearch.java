
package gamevaultsearch;

import java.util.Arrays;

public class GameVaultSearch {

    /**
     * Compara el rendimiento entre búsqueda lineal y búsqueda binaria.
     * 
     * - Genera 1000 videojuegos con datos aleatorios.
     * - Realiza 10 búsquedas de IDs aleatorios.
     * - Muestra cuántas comparaciones hace cada algoritmo en cada búsqueda
     *   y el promedio final.
     */
    public static void analizarRendimiento() {

        // Se crean los buscadores: uno lineal y uno binario
        BuscadorLineal bLineal = new BuscadorLineal();
        BuscadorBinario bBinario = new BuscadorBinario();

        /**
         * GENERAR 1000 VIDEOJUEGOS ALEATORIOS
         */
        Videojuego[] inventario = new Videojuego[1000];
        for (int i = 0; i < inventario.length; i++) {
            int id = (int) (Math.random() * 5000) + 1;
            inventario[i] = new Videojuego(
                    id,
                    "Juego " + id,
                    "Genero",
                    10000 + i,
                    i % 50
            );
        }

        // Ordenar para búsqueda binaria
        Videojuego[] inventarioOrdenado = inventario.clone();
        Arrays.sort(inventarioOrdenado);

        System.out.println("===== Analisis de Rendimiento =====");
        System.out.println("ID Buscado | Comp. Lineal | Comp. Binaria");

        int sumaLineal = 0;
        int sumaBinaria = 0;

        // REALIZAR 10 BÚSQUEDAS ALEATORIAS
        for (int i = 0; i < 10; i++) {

            int idBuscar = (int) (Math.random() * 5000) + 1;

            // Búsqueda lineal
            bLineal.buscarPorId(inventario, idBuscar);
            int compLineal = bLineal.getComparaciones();

            // Búsqueda binaria
            bBinario.buscaPorId(inventarioOrdenado, idBuscar);
            int compBinaria = bBinario.getComparaciones();

            System.out.printf("%9d | %13d | %14d%n",
                    idBuscar, compLineal, compBinaria);

            sumaLineal += compLineal;
            sumaBinaria += compBinaria;
        }

        System.out.println("\nPromedio Comparaciones:");
        System.out.println("Lineal:  " + (sumaLineal / 10.0));
        System.out.println("Binaria: " + (sumaBinaria / 10.0));
    }

    public static void main(String[] args) {

        analizarRendimiento();

        // Inventario pequeño de prueba
        Videojuego[] inventario = crearInventario();

        BuscadorLineal bLineal = new BuscadorLineal();
        BuscadorBinario bBinario = new BuscadorBinario();

        // Ordenar para binaria
        Videojuego[] inventarioOrdenado = inventario.clone();
        Arrays.sort(inventarioOrdenado);

        int idBuscar = 2001;

        System.out.println("\n---Comparacion de algoritmos (inventario pequeño)---");
        System.out.println("Buscando ID: " + idBuscar);
        System.out.println("Total de elementos: " + inventario.length);

        int posLineal = bLineal.buscarPorId(inventario, idBuscar);
        System.out.println("\nBusqueda Lineal:");
        System.out.println(" Encontrado en posicion: " + posLineal);
        System.out.println(" Comparaciones: " + bLineal.getComparaciones());
    }

    /**
     * Inventario fijo actualizado con juegos nuevos
     */
    private static Videojuego[] crearInventario() {
        return new Videojuego[]{
            new Videojuego(2001, "GTA V", "Accion", 25000, 20),
            new Videojuego(2005, "Red Dead Redemption 2", "Aventura", 45000, 12),
            new Videojuego(2010, "The Witcher 3", "RPG", 30000, 18),
            new Videojuego(2022, "Halo Infinite", "Shooter", 42000, 10),
            new Videojuego(2030, "Mario Kart 8", "Carreras", 28000, 25),
            new Videojuego(2044, "Fortnite", "Battle Royale", 0, 999),
            new Videojuego(2051, "Cyberpunk 2077", "RPG", 35000, 15),
            new Videojuego(2063, "Resident Evil 4 Remake", "Horror", 40000, 8),
            new Videojuego(2075, "Forza Horizon 5", "Carreras", 36000, 14),
            new Videojuego(2080, "Assassin's Creed Mirage", "Accion", 39000, 9)
        };
    }

}
