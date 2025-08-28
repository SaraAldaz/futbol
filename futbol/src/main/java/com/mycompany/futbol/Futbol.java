package com.mycompany.futbol;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
public class Futbol {
    public static void main(String[] args) throws FileNotFoundException, IOException {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        Scanner lector = new Scanner(System.in);
        int opc;
        boolean activo = true;
        GestionarJugadores gestionar = new GestionarJugadores();
        do {
            System.out.println("------- MENU DE OPCIONES -------");
            System.out.println("1.Cargar jugadores");
            System.out.println("2. Mostrar jugadores");
            System.out.println("3. Agregar un nuevo jugador");
            System.out.println("4. Salir");
            System.out.println("----------------------------------");
            System.out.print("Seleccione una opcion ");
            opc = lector.nextInt();
            lector.nextLine();
            switch (opc) {
                case 1 -> gestionar.cargarJugadores();
                case 2 -> gestionar.mostrarJugadores();
                case 3 -> gestionar.agregarJugador();
                case 4 -> { activo = false; System.out.println("Ha salido del sistema"); }
                default -> System.out.println("Ha ingresado una opción no valida, intentelo nuevamente");
            }
        } while (activo);
    }
}

