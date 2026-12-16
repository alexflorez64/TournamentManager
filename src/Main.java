// Proyecto hecho por Alex Florez (Hecho SIN IA)
//
// Hecho con conocimientos de primer trimestre de 1·DAW

import java.util.Scanner;

public class Main 
{
    public static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) 
    {
        int opcion;
        int id = 0;
        String[] jugador = new String[2];

        do 
        { 
            menuMostrar();
            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {
                case 1:
                    jugador = registrarJugador(id);
                    break;
                case 2:
                    mostrarJugadores(id, jugador);
                    System.out.println("¿Quieres salir? (TOCA CUALQUIER TECLA)");
                    String valor = sc.nextLine();
                    break;
                default:
                    System.out.println("Comando no valido, introduce de vuelta un valor.");
            }


        } while (opcion != 6);
    }

    public static void menuMostrar()
    {
        System.out.println("========================");
        System.out.println("   TOURNAMENT MANAGER");
        System.out.println("========================");
        System.out.println("");
        System.out.println("1. Registrar jugador");
        System.out.println("2. Mostrar jugadores");
        System.out.println("3. Eliminar jugador");
        System.out.println("4. Iniciar torneo");
        System.out.println("5. Consultar resultados");
        System.out.println("6. Salir");
        System.out.println("");

        System.out.print("Selecciona una opción: ");
    }

    public static String[] registrarJugador(int id)
    {
        String[] jugador = new String[2];

        System.out.println("Introduce el nombre de tu jugador");
        String nombre = sc.nextLine();
        jugador[1] = nombre;

        jugador[0] = Integer.toString(id);
        id++;

        return jugador;
    }

    public static void mostrarJugadores(int id, String[] jugador)
    {
        for (int i = 0; i <= id; i++)
        {
            System.out.println("-Jugador " + (i+1) + "-");
            for (int j = 0; j < 2; j++)
            {
                if (j == 0)
                    System.out.println("ID: " + jugador[j]);
                else
                    System.out.println("NOMBRE: " + jugador[j]);
            }
            System.out.println("");
        }
    }
}

