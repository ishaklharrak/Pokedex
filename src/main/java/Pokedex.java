import java.util.ArrayList;
import java.util.Scanner;

public class Pokedex {

    static ArrayList<Pokemon> pokedex = new ArrayList<>();
    static Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;

        do {
            mostrarMenu();

            System.out.print("Elige una opción: ");
            opcion = teclado.nextInt();
            teclado.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    rellenarPokedexAuto();
                    break;
                case 2:
                    añadirPokemon();
                    break;
                case 3:
                    añadirPokemonEnPosicion();
                    break;
                case 4:
                    eliminarPokemon();
                    break;
                case 5:
                    eliminarPokemonEnPosicion();
                    break;
                case 6:
                    buscarPokemon();
                    break;
                case 7:
                    mostrarTodos();
                    break;
                case 8:
                    mostrarPokemonEnPosicion();
                    break;
                case 9:
                    contarPokemons();
                    break;
                case 10:
                    hackearPokedex();
                    break;
                case 11:
                    borrarPokedex();
                    break;
                case 12:
                    System.out.println("Saliendo de la Pokedex...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 12);
    }

    static void mostrarMenu() {
        System.out.println("\n===== MENÚ POKEDEX =====");
        System.out.println("1. Rellenar Pokedex automáticamente");
        System.out.println("2. Añadir Pokemon");
        System.out.println("3. Añadir Pokemon en posición");
        System.out.println("4. Eliminar Pokemon");
        System.out.println("5. Eliminar Pokemon por posición");
        System.out.println("6. Buscar Pokemon");
        System.out.println("7. Mostrar todos los Pokemon");
        System.out.println("8. Mostrar Pokemon en una posición");
        System.out.println("9. Contar Pokemon");
        System.out.println("10. Hackear Pokedex (todos Ditto)");
        System.out.println("11. Borrar toda la Pokedex");
        System.out.println("12. Salir");
        System.out.println("=========================");
    }

    static void rellenarPokedexAuto() {
        String[] nombres = {"Pikachu", "Charmander", "Squirtle", "Bulbasaur", "Eevee"};
        int añadidos = 0;

        for (String nombre : nombres) {
            Pokemon p = new Pokemon(nombre, "Ataque", "Normal", "Agua", 10);
            if (!pokedex.contains(p)) {
                pokedex.add(p);
                añadidos++;
            }
        }

        System.out.println("Pokedex rellenada. Se añadieron: " + añadidos + " Pokémon.");
    }

    static void añadirPokemon() {
        System.out.print("Introduce el nombre: ");
        String nombre = teclado.nextLine();
        Pokemon p = new Pokemon(nombre, "Ataque", "Normal", "Agua", 10);

        if (pokedex.contains(p)) {
            System.out.println("Ese Pokémon ya existe.");
        } else {
            pokedex.add(p);
            System.out.println("Pokémon añadido.");
        }
    }

    static void añadirPokemonEnPosicion() {
        System.out.print("Introduce la posición: ");
        int pos = teclado.nextInt();
        teclado.nextLine();

        if (!posValidoParaInsertar(pos)) {
            System.out.println("Posición inválida.");
            return;
        }

        System.out.print("Introduce el nombre: ");
        String nombre = teclado.nextLine();
        Pokemon p = new Pokemon(nombre, "Ataque", "Normal", "Agua", 10);

        if (pokedex.contains(p)) {
            System.out.println("Ese Pokémon ya existe.");
            return;
        }

        pokedex.add(pos, p);
        System.out.println("Pokémon añadido en la posición " + pos);
    }

    static void eliminarPokemon() {
        System.out.print("Nombre del Pokemon a eliminar: ");
        String nombre = teclado.nextLine();
        Pokemon p = new Pokemon(nombre, "", "", "", 0);

        if (pokedex.remove(p)) {
            System.out.println("Pokemon eliminado.");
        } else {
            System.out.println("Ese Pokemon no está en la Pokedex.");
        }
    }

    static void eliminarPokemonEnPosicion() {
        System.out.print("Introduce la posición: ");
        int pos = teclado.nextInt();

        if (!posValido(pos)) {
            System.out.println("Posición inválida.");
            return;
        }

        System.out.println("Pokemon eliminado: " + pokedex.get(pos).getName());
        pokedex.remove(pos);
    }

    static void buscarPokemon() {
        System.out.print("Introduce el nombre del Pokemon: ");
        String nombre = teclado.nextLine();
        Pokemon p = new Pokemon(nombre, "", "", "", 0);

        int pos = pokedex.indexOf(p);

        if (pos != -1) {
            System.out.println("Encontrado en la posición " + pos + ": " + pokedex.get(pos));
        } else {
            System.out.println("No se encontró ese Pokemon.");
        }
    }

    static void mostrarTodos() {
        if (pokedex.isEmpty()) {
            System.out.println("La Pokedex está vacía.");
            return;
        }

        for (Pokemon p : pokedex) {
            System.out.println("- " + p);
        }
    }

    static void mostrarPokemonEnPosicion() {
        System.out.print("Introduce la posición: ");
        int pos = teclado.nextInt();

        if (!posValido(pos)) {
            System.out.println("Posición inválida.");
        } else {
            System.out.println("Posición " + pos + ": " + pokedex.get(pos));
        }
    }

    static void contarPokemons() {
        System.out.println("Hay " + pokedex.size() + " Pokemon en la Pokedex.");
    }

    static void hackearPokedex() {
        pokedex.clear();
        for (int i = 0; i < 100; i++) {
            pokedex.add(new Pokemon("Ditto", "Transform", "Normal", "Todos", 10));
        }
        System.out.println("La Pokedex ha sido hackeada: ¡100 Ditto añadidos!");
    }

    static void borrarPokedex() {
        pokedex.clear();
        System.out.println("La Pokedex ha sido borrada.");
    }

    static boolean posValido(int pos) {
        return pos >= 0 && pos < pokedex.size();
    }

    static boolean posValidoParaInsertar(int pos) {
        return pos >= 0 && pos <= pokedex.size();
    }
}
