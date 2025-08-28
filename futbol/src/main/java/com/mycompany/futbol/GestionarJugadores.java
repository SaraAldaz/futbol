package com.mycompany.futbol;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class GestionarJugadores {
    ArrayList<Jugador> misJugadores = new ArrayList<>();

    /**
     * Metodo que permite cargar jugadores desde el TXT
     * @throws java.io.FileNotFoundException
     */
    public void cargarJugadores() throws FileNotFoundException, IOException {
        File archivo = new File("./data/jugadores.txt");
        FileReader fr = new FileReader(archivo);
        BufferedReader lector = new BufferedReader(fr);

        String linea = lector.readLine();

        while (linea != null) {
            String[] datos = linea.split(",");
            int id = Integer.parseInt(datos[0]);
            String nombre = datos[1];
            String apellido = datos[2];
            String pais = datos[3];
            String equipo = datos[4];
            String posicion = datos[5];
            
            Jugador miJugador = new Jugador(id, nombre, apellido, pais, equipo, posicion);
            misJugadores.add(miJugador);
           
            //pasar a la siguiente linea
            linea = lector.readLine();
            
        }
        
        
    }
    
    /**
     * Metodo para mostrar jugadores por consola
     */
    public void mostrarJugadores(){
    }
    
    /**
     * Agregar jugadores
     */
    public void agregarJugador(){
        
    }
}