/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fidness;

/**
 *
 * @author ramon
 */

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.sql.SQLException;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;
import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class HiloCliente extends Thread {
    
    private Socket cliente;
    private JTextArea registro;
    private String contrasena;
    private static ConcurrentHashMap<String, String> sesiones = new ConcurrentHashMap<>();

    public HiloCliente(Socket cliente, JTextArea registro, String contrasena) {
        this.cliente = cliente;
        this.registro = registro;
        this.contrasena = contrasena;
    }

    @Override
    public void run() {

        try {

            DataInputStream entrada = new DataInputStream(cliente.getInputStream());
            DataOutputStream salida = new DataOutputStream(cliente.getOutputStream());

            String opcion = entrada.readUTF();

            mostrarMensaje("Solicitud recibida: " + opcion);

            try {

                switch (opcion) {

                    case "PRUEBA":

                        salida.writeUTF("Conexión con el servidor realizada correctamente.");
                        break;

                    case "INICIAR_SESION":

                        String usuario = entrada.readUTF();
                        String clave = entrada.readUTF();

                        UsuarioBD usuarioBD = new UsuarioBD();

                        String nombre = usuarioBD.iniciarSesion(usuario, clave, contrasena);

                        if (nombre != null) {

                            String sesion = UUID.randomUUID().toString();

                            sesiones.put(sesion, usuario);

                            salida.writeUTF("CORRECTO");
                            salida.writeUTF(nombre);
                            salida.writeUTF(sesion);

                            mostrarMensaje("Inicio de sesión correcto.");

                        } else {

                            salida.writeUTF("INCORRECTO");

                            mostrarMensaje("Credenciales incorrectas.");
                        }

                        break;

                    case "REGISTRAR_EJERCICIO":
                        String ejercicio = entrada.readUTF();
                        String descripcion = entrada.readUTF();
                        String instrucciones = entrada.readUTF();
                        String categoria = entrada.readUTF();
                        EjercicioBD registroBD = new EjercicioBD();
                        boolean guardado = registroBD.registrar(ejercicio, descripcion, instrucciones, categoria, contrasena);
                        if (guardado) {
                            salida.writeUTF("CORRECTO");
                        } else {
                            salida.writeUTF("INVALIDO");
                        }
                        break;

                    case "CONSULTAR_EJERCICIOS":
                        EjercicioBD consultaBD = new EjercicioBD();
                        ArrayList<String> datos = consultaBD.consultar(contrasena);
                        salida.writeUTF("CORRECTO");
                        salida.writeInt(datos.size() / 6);
                        for (String dato : datos) {
                            salida.writeUTF(dato);
                        }
                        break;
                        
                        case "GUARDAR_RUTINA":

                        String sesionRutina = entrada.readUTF();
                        String nombreRutina = entrada.readUTF();
                        int cantidad = entrada.readInt();

                        ArrayList<Integer> ejercicios = new ArrayList<>();

                        for (int i = 0; i < cantidad; i++) {

                            int idEjercicio = entrada.readInt();
                            ejercicios.add(idEjercicio);
                        }

                        String usuarioRutina = sesiones.get(sesionRutina);

                        if (usuarioRutina == null) {

                            salida.writeUTF("SESION_INVALIDA");
                            break;
                        }

                        RutinaBD rutinaBD = new RutinaBD();

                        boolean guardada = rutinaBD.guardarRutina(nombreRutina, usuarioRutina, ejercicios, contrasena);

                        if (guardada) {

                            salida.writeUTF("CORRECTO");

                            mostrarMensaje("Rutina guardada correctamente.");

                        } else {

                            salida.writeUTF("INCORRECTO");

                            mostrarMensaje("No se pudo guardar la rutina.");
                        }

                        break;
                        
                        case "CONSULTAR_RUTINAS":

                        String sesionConsulta = entrada.readUTF();

                        String usuarioConsulta = sesiones.get(sesionConsulta);

                        if (usuarioConsulta == null) {

                            salida.writeUTF("SESION_INVALIDA");
                            break;
                        }

                        RutinaBD consultaRutinaBD = new RutinaBD();

                        ArrayList<String[]> rutinas = consultaRutinaBD.consultarRutinas(usuarioConsulta, contrasena);

                        salida.writeUTF("CORRECTO");
                        salida.writeInt(rutinas.size());

                        for (String[] rutina : rutinas) {

                            salida.writeUTF(rutina[0]);
                            salida.writeUTF(rutina[1]);
                        }

                        mostrarMensaje("Rutinas consultadas correctamente.");

                        break;
                        
                        case "CONSULTAR_DETALLE_RUTINA":

                        String sesionDetalle = entrada.readUTF();

                        int idRutina = entrada.readInt();

                        String usuarioDetalle = sesiones.get(sesionDetalle);

                        if (usuarioDetalle == null) {

                            salida.writeUTF("SESION_INVALIDA");
                            break;
                        }

                        RutinaBD detalleRutinaBD = new RutinaBD();

                        String detalle = detalleRutinaBD.consultarDetalleRutina(idRutina, usuarioDetalle, contrasena);

                        if (detalle.isEmpty()) {

                            salida.writeUTF("INCORRECTO");

                        } else {

                            salida.writeUTF("CORRECTO");
                            salida.writeUTF(detalle);

                            mostrarMensaje("Detalle de rutina consultado correctamente.");
                        }

                        break;
                        
                        case "CERRAR_SESION":

                        String sesionCerrar = entrada.readUTF();

                        String usuarioCerrar = sesiones.remove(sesionCerrar);

                        if (usuarioCerrar != null) {

                            mostrarMensaje("Sesión cerrada: " + usuarioCerrar);

                        } else {

                            mostrarMensaje("La sesión ya no se encuentra activa.");
                        }

                        salida.writeUTF("CORRECTO");

                        break;

                    default:

                        salida.writeUTF("Opción desconocida.");
                        break;
                }

            } catch (SQLException e) {

                salida.writeUTF("ERROR");
                mostrarMensaje("Error de base de datos: " + e.getMessage());
            }

            salida.flush();

        } catch (IOException e) {

            mostrarMensaje("Error de comunicación: " + e.getMessage());

        } finally {

            try {

                cliente.close();

            } catch (IOException e) {

                mostrarMensaje("Error al cerrar la conexión.");
            }
        }
    }

    private void mostrarMensaje(String mensaje) {

        SwingUtilities.invokeLater(new Runnable() {

            @Override
            public void run() {
                registro.append(mensaje + "\n");
            }
        });
    }
    
}
