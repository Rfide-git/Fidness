/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fidness;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;


/**
 *
 * @author ramon
 */
public class Cliente {
    private String servidor = "localhost";
    private int puerto = 5000;
    private String sesion;

    public void registrarEjercicio(Ejercicio ejercicio) throws IOException {
        try (Socket socket = new Socket(servidor, puerto)) {
            DataOutputStream salida = new DataOutputStream(socket.getOutputStream());
            DataInputStream entrada = new DataInputStream(socket.getInputStream());

            salida.writeUTF("REGISTRAR_EJERCICIO");
            salida.writeUTF(ejercicio.getNombre());
            salida.writeUTF(ejercicio.getDescripcion());
            salida.writeUTF(ejercicio.getInstrucciones());
            salida.writeUTF(ejercicio.getCategoria().getNombre());
            salida.flush();

            String respuesta = entrada.readUTF();
            if (respuesta.equals("INVALIDO")) {
                throw new IOException("Revise los campos y la categoría.");
            }
            if (!respuesta.equals("CORRECTO")) {
                throw new IOException("El servidor no pudo guardar el ejercicio.");
            }
        }
    }

    public ArrayList<Ejercicio> consultarEjercicios() throws IOException {
        ArrayList<Ejercicio> ejercicios = new ArrayList<>();

        try (Socket socket = new Socket(servidor, puerto)) {

            DataOutputStream salida = new DataOutputStream(socket.getOutputStream());
            DataInputStream entrada = new DataInputStream(socket.getInputStream());

            salida.writeUTF("CONSULTAR_EJERCICIOS");
            salida.flush();

            if (!entrada.readUTF().equals("CORRECTO")) {
                throw new IOException("No se pudieron consultar los ejercicios.");
            }

            int cantidad = entrada.readInt();

            for (int i = 0; i < cantidad; i++) {

                int id = Integer.parseInt(entrada.readUTF());
                String nombre = entrada.readUTF();
                String descripcion = entrada.readUTF();
                String instrucciones = entrada.readUTF();

                Categoria categoria = new Categoria(entrada.readUTF(), entrada.readUTF());

                ejercicios.add(new Ejercicio(id, nombre, descripcion, instrucciones, categoria));
            }
        }

        return ejercicios;
    }

    public String probarConexion() throws IOException {

        try (Socket socket = new Socket(servidor, puerto)) {

            DataOutputStream salida = new DataOutputStream(socket.getOutputStream());
            DataInputStream entrada = new DataInputStream(socket.getInputStream());

            salida.writeUTF("PRUEBA");
            salida.flush();

            return entrada.readUTF();
        }
    }

    public Usuario iniciarSesion(String usuario, String contrasena) throws IOException {

        try (Socket socket = new Socket(servidor, puerto)) {

            DataOutputStream salida = new DataOutputStream(socket.getOutputStream());
            DataInputStream entrada = new DataInputStream(socket.getInputStream());

            salida.writeUTF("INICIAR_SESION");
            salida.writeUTF(usuario);
            salida.writeUTF(contrasena);
            salida.flush();

            String respuesta = entrada.readUTF();

            if (respuesta.equals("CORRECTO")) {

                String nombre = entrada.readUTF();
                sesion = entrada.readUTF();

                return new Usuario(nombre, usuario, "");
            }

            if (respuesta.equals("INCORRECTO")) {
                return null;
            }

            throw new IOException("No se pudo consultar la base de datos.");
        }
    }
    
    public void guardarRutina(Rutina rutina) throws IOException {

        if (sesion == null) {
            throw new IOException("Debe iniciar sesión.");
        }

        try (Socket socket = new Socket(servidor, puerto)) {

            DataOutputStream salida = new DataOutputStream(socket.getOutputStream());
            DataInputStream entrada = new DataInputStream(socket.getInputStream());

            salida.writeUTF("GUARDAR_RUTINA");
            salida.writeUTF(sesion);
            salida.writeUTF(rutina.getNombre());
            salida.writeInt(rutina.getEjercicios().size());

            for (Ejercicio ejercicio : rutina.getEjercicios()) {

                salida.writeInt(ejercicio.getId());
            }

            salida.flush();

            String respuesta = entrada.readUTF();

            if (respuesta.equals("SESION_INVALIDA")) {

                throw new IOException("Debe iniciar sesión nuevamente.");
            }

            if (!respuesta.equals("CORRECTO")) {

                throw new IOException("No se pudo guardar la rutina.");
            }
        }
    }
    
    public ArrayList<String[]> consultarRutinas() throws IOException {

        ArrayList<String[]> rutinas = new ArrayList<>();

        if (sesion == null) {
            throw new IOException("Debe iniciar sesión.");
        }

        try (Socket socket = new Socket(servidor, puerto)) {

            DataOutputStream salida = new DataOutputStream(socket.getOutputStream());
            DataInputStream entrada = new DataInputStream(socket.getInputStream());

            salida.writeUTF("CONSULTAR_RUTINAS");
            salida.writeUTF(sesion);
            salida.flush();

            String respuesta = entrada.readUTF();

            if (respuesta.equals("SESION_INVALIDA")) {

                throw new IOException("Debe iniciar sesión nuevamente.");
            }

            if (!respuesta.equals("CORRECTO")) {

                throw new IOException("No se pudieron consultar las rutinas.");
            }

            int cantidad = entrada.readInt();

            for (int i = 0; i < cantidad; i++) {

                String[] rutina = new String[2];

                rutina[0] = entrada.readUTF();
                rutina[1] = entrada.readUTF();

                rutinas.add(rutina);
            }
        }

        return rutinas;
    }
    
    public String consultarDetalleRutina(int idRutina) throws IOException {

        if (sesion == null) {
            throw new IOException("Debe iniciar sesión.");
        }

        try (Socket socket = new Socket(servidor, puerto)) {

            DataOutputStream salida = new DataOutputStream(socket.getOutputStream());
            DataInputStream entrada = new DataInputStream(socket.getInputStream());

            salida.writeUTF("CONSULTAR_DETALLE_RUTINA");
            salida.writeUTF(sesion);
            salida.writeInt(idRutina);
            salida.flush();

            String respuesta = entrada.readUTF();

            if (respuesta.equals("SESION_INVALIDA")) {

                throw new IOException("Debe iniciar sesión nuevamente.");
            }

            if (!respuesta.equals("CORRECTO")) {

                throw new IOException("No se pudo consultar el detalle de la rutina.");
            }

            return entrada.readUTF();
        }
    }
    
    public void cerrarSesion() throws IOException {

        if (sesion == null) {
            return;
        }

        try (Socket socket = new Socket(servidor, puerto)) {

            socket.setSoTimeout(3000);

            DataOutputStream salida = new DataOutputStream(socket.getOutputStream());
            DataInputStream entrada = new DataInputStream(socket.getInputStream());

            salida.writeUTF("CERRAR_SESION");
            salida.writeUTF(sesion);
            salida.flush();

            String respuesta = entrada.readUTF();

            if (!respuesta.equals("CORRECTO")) {

                throw new IOException("No se pudo confirmar el cierre de sesión.");
            }

        } finally {

            sesion = null;
        }
    }
    
}
