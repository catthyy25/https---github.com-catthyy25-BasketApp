package tp.examen;

import java.util.*;

public class Jugador extends Empleado{
    private String posicion;
    
    public Jugador(String nombre, int id, String posicion){
        super(nombre, id);
        this.posicion = posicion;
    }
    
    public String getPosicion(){
        return posicion;
    } 
    
    
    public String toString(){
        return getName() + ": " + posicion;
    }
    
    public void EstadoActual(){
        if (getEntrenador() != null) {
            System.out.println("Entrenando con " + getEntrenador().getName());
        } else {
            System.out.println("Sin entrenador asignado");
        }
    }
    
    @Override
    public boolean equals(Object obj){  //por si acaso (id del jugador)
        if (this == obj){
            return true;
        }
        if (this == null || !(obj instanceof Jugador)){
            return false;
        }
        Jugador other = (Jugador) obj;
        return Objects.equals(this.getId(), other.getId()) && Objects.equals(this.getName(), other.getName());
    }
    
    @Override
    public int hashCode(){
        return Objects.hash(getName(), getId());
    }
}