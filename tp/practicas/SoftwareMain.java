import tp.examen.*;

import java.util.*;

public class SoftwareMain{
    public static void main(String[] args){
        // Creación de objetos Jugador
        Jugador curry = new Jugador("Stephen Curry", 101, "base");
        Jugador thompson = new Jugador("Klay Thompson", 102, "escolta");
        Jugador green = new Jugador("Draymond Green", 103, "ala-pívot");
        Jugador wiggins = new Jugador("Andrew Wiggins", 104, "alero");
        Jugador looney = new Jugador("Kevon Looney", 105, "pívot");
        
        // Creación de objetos Entrenador
        Entrenador kerr = new Entrenador("Steve Kerr", 201);
        Entrenador brown = new Entrenador("Mike Brown", 202);
        
        // Asignación de jugadores a entrenadores
        kerr.add(curry);
        kerr.add(thompson);
        brown.add(green); 
        brown.add(wiggins);
        brown.add(wiggins); // Intento de añadir un jugador ya asignado
        
        // Consultar estado actual
        kerr.EstadoActual();
        thompson.EstadoActual();
        brown.remove(wiggins.getId());
    }
}