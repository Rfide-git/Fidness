/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fidness;
import java.util.ArrayList;
/**
 *
 * @author ramon
 */
public class Rutina {
    
    private String nombre;
    private ArrayList<Ejercicio> ejercicios;

    public Rutina(String nombre) {
        this.nombre = nombre;
        ejercicios = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public ArrayList<Ejercicio> getEjercicios() {
        return ejercicios;
    }

    public void agregarEjercicio(Ejercicio ejercicio) {
        ejercicios.add(ejercicio);
    }

    public void limpiarEjercicios() {
        ejercicios.clear();
    }
    
}
