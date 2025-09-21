package tp.examen;

import java.util.*;

public class Entrenador extends Empleado{
    private List<Empleado> jugadores;   //en la clase empleado se pone lo del entrenador
    
    public Entrenador(String nombre, int id){
        super(nombre, id);
        this.jugadores = new ArrayList<>();
    }
    
    public boolean isMember(Empleado empleado){
        for (Empleado jugador : jugadores){
            if (empleado.equals(jugador)){
                return true;
            }
        }
        return false;
    }
    
    public boolean add(Empleado empleado){
        if(empleado == null){
            return false;
        }
        if (empleado.getEntrenador() != null) {
            return false;
        }
        if (!(empleado instanceof Empleado)){
            return false;
        }
        if (isMember(empleado)){
            return false; // Ya está en la lista
        }
        jugadores.add(empleado);
        empleado.setEntrenador(this);   //importante
        return true;
    }
    
    public boolean remove(int id){  //aprenderselo tal cual
        Iterator<Empleado> iterador = jugadores.iterator();
        while(iterador.hasNext()){
            Empleado empleado = iterador.next();
            if (empleado.getId() == id){
                jugadores.remove(empleado);
                empleado.setEntrenador(null);   //importante
                return true;
            }
        }
        return false;
    }
    
    public List<Empleado> getPlayers(){
        List<Empleado> sortedPlayersList = new ArrayList<>(jugadores);
        sortedPlayersList.sort(new Comparator<Empleado>(){
            public int compare(Empleado j1, Empleado j2){
                int comp = j1.getName().compareTo(j2.getName());    //devuelve lista por nombre
                if (comp == 0){                                     //y en caso de tener mismo nombre
                    return Integer.compare(j1.getId(), j2.getId()); //devuelve por id
                }
                return comp;
            }
        });
        return sortedPlayersList;
    }
    
    public void EstadoActual(){
        System.out.println("Lista de jugadores: ");
        List<Empleado> jugadoresOrdenados = new ArrayList<>(jugadores);
        jugadoresOrdenados.sort((e1, e2) -> Integer.compare(e1.getId(), e2.getId())); //el ejer pone: imprime la lista...ordenada por id
        for (Empleado jugador : jugadoresOrdenados){
            System.out.println(jugador.toString());
        }
    }
}