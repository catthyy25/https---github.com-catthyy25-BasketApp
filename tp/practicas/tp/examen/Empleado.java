package tp.examen;

import java.util.*;

/**
 * Esta clase representa un empleado en el sistema.
 * @author: Cathaysa Moreno Cabrera.
 * @version: 15/09/2025
 */
public abstract class Empleado implements Comparable<Empleado>{
    private String nombre;
    private int id;
    private Entrenador entrenador;
    
    /**
     * Constructor de la clase empleado.
     * @param Nombre del empleado.
     * @param ID del empleado.
     */
    public Empleado(String nombre, int id){
        this.nombre = nombre;
        this.id = id;
        this.entrenador = null;
    }
    
    /**
     * Metodo getter para obtener el ID del empleado.
     * @return ID del empleado.
     */
    public int getId(){
        return id;
    }
    
    /**
     * Metodo getter para obtener el nombre del empleado.
     * @return Nombre del empleado.
     */
    public String getName(){
        return nombre;
    }
    
    public Entrenador getEntrenador(){
        return entrenador;
    }
    
    public void setEntrenador(Entrenador entrenador){
        this.entrenador = entrenador;
    }
    
    /**
     * Metodo getter para obtener el estado actual del empleado.
     * @return nada.
     */
    public abstract void EstadoActual();
    
    @Override
    public boolean equals(Object obj){  //se pasa por parametro Empleado empleado
        if (this == obj){
            return true;
        }
        if (this == null || !(obj instanceof Empleado)){
            return false;
        }
        Empleado other = (Empleado) obj;
        return this.id == other.id && Objects.equals(this.nombre, other.nombre);
    }
    
    @Override
    public int hashCode(){
        return Objects.hash(nombre, id);
    }
    
    public int compareTo(Empleado other){   //lista de empleados
        return Integer.compare(this.getId(), other.getId());
    }
}