/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fidness;

import java.util.ArrayList;
import java.io.IOException;
/**
 *
 * @author ramon
 */
public class Gimnasio {
    
    private ArrayList<Categoria> categorias;

    private Cliente cliente;

    public Gimnasio() {

        categorias = new ArrayList<>();

        cliente = new Cliente();

        categorias.add(new Categoria("Pierna", "Ejercicios de piernas"));
        categorias.add(new Categoria("Espalda", "Ejercicios de espalda"));
        categorias.add(new Categoria("Brazo", "Ejercicios de brazos"));
    }

    public Usuario iniciarSesion(String nombreUsuario, String contrasena) throws DatosInvalidosException {

        if (nombreUsuario.trim().isEmpty() || contrasena.isEmpty()) {

            throw new DatosInvalidosException("Debe ingresar usuario y contraseña.");
        }

        try {

            return cliente.iniciarSesion(nombreUsuario.trim(), contrasena);

        } catch (IOException e) {

            throw new DatosInvalidosException("Error de comunicación: " + e.getMessage());
        }
    }

    public ArrayList<Categoria> getCategorias() {
        return categorias;
    }

    public void registrarEjercicio(Ejercicio ejercicio) throws DatosInvalidosException {

        if (ejercicio.getNombre().trim().isEmpty()) {
            throw new DatosInvalidosException("Debe ingresar el nombre del ejercicio.");
        }

        if (ejercicio.getCategoria() == null) {
            throw new DatosInvalidosException("Debe seleccionar una categoría.");
        }

        if (ejercicio.getDescripcion().trim().isEmpty()) {
            throw new DatosInvalidosException("Debe ingresar la descripción.");
        }

        if (ejercicio.getInstrucciones().trim().isEmpty()) {
            throw new DatosInvalidosException("Debe ingresar las instrucciones.");
        }

        try {
            cliente.registrarEjercicio(ejercicio);
        } catch (IOException e) {
            throw new DatosInvalidosException("Error de registro: " + e.getMessage());
        }
    }

    public ArrayList<Ejercicio> consultarEjercicios() {
        try {
            return cliente.consultarEjercicios();
        } catch (IOException e) {
            javax.swing.JOptionPane.showMessageDialog(null, "Error de consulta: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public ArrayList<Ejercicio> consultarPorCategoria(Categoria categoria) {

        ArrayList<Ejercicio> resultado = new ArrayList<>();

        for (Ejercicio ejercicio : consultarEjercicios()) {

            if (ejercicio.getCategoria().getNombre().equalsIgnoreCase(categoria.getNombre())) {

                resultado.add(ejercicio);
            }
        }

        return resultado;
    }
    
    public void guardarRutina(Rutina rutina) throws DatosInvalidosException {

        if (rutina.getNombre().trim().isEmpty()) {

            throw new DatosInvalidosException("Debe ingresar el nombre de la rutina.");
        }

        if (rutina.getNombre().trim().length() > 100) {

            throw new DatosInvalidosException("El nombre no puede superar los 100 caracteres.");
        }

        if (rutina.getEjercicios().isEmpty()) {

            throw new DatosInvalidosException("Debe seleccionar al menos un ejercicio.");
        }

        try {

            cliente.guardarRutina(rutina);

        } catch (IOException e) {

            throw new DatosInvalidosException("Error al guardar la rutina: " + e.getMessage());
        }
    }
    
    public ArrayList<String[]> consultarRutinas() throws DatosInvalidosException {

        try {

            return cliente.consultarRutinas();

        } catch (IOException e) {

            throw new DatosInvalidosException("Error al consultar las rutinas: " + e.getMessage());
        }
    }
    public String consultarDetalleRutina(int idRutina) throws DatosInvalidosException {

        if (idRutina <= 0) {

            throw new DatosInvalidosException("Seleccione una rutina válida.");
        }

        try {

            return cliente.consultarDetalleRutina(idRutina);

        } catch (IOException e) {

            throw new DatosInvalidosException("Error al consultar la rutina: " + e.getMessage());
        }
    }
    public void cerrarSesion() throws DatosInvalidosException {

        try {

            cliente.cerrarSesion();

        } catch (IOException e) {

            throw new DatosInvalidosException("No se pudo confirmar el cierre de sesión en el servidor.");
        }
    }
}
    

