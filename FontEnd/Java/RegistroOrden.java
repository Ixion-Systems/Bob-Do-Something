package bobds;

import java.net.*;
import java.util.*;

public class RegistroOrden {
    
    public static String registrar(String id, String orden, String anotaciones, String nombre) {
        String mensaje = "NUEVA_ORDEN:" + id + "*" 
                         + orden + "*" 
                         + anotaciones+ "*" 
                         + nombre;
        
        try (DatagramSocket socket = new DatagramSocket()) {
            InetAddress direccionServidor = InetAddress.getByName("localhost");
            byte[] buffer = mensaje.getBytes();
            DatagramPacket paquete = new DatagramPacket(buffer, buffer.length, direccionServidor, 9999);
            
            socket.send(paquete);
            
            // Esperar respuesta del servidor
            byte[] bufferRespuesta = new byte[1024];
            DatagramPacket paqueteRespuesta = new DatagramPacket(bufferRespuesta, bufferRespuesta.length);
            socket.receive(paqueteRespuesta);
            
            return new String(paqueteRespuesta.getData(), 0, paqueteRespuesta.getLength());
            
        } catch (Exception e) {
            return "ERROR:No se pudo conectar al servidor (" + e.getMessage() + ")";
        }
    }
    
    public static List<Orden> obtenerHistorial(String nombreUnidad, String nombreU) {
        List<Orden> lista = new ArrayList<>();
        String comando = "LISTAR_ORDENES:" + nombreUnidad + "*" + nombreU;

        System.out.println("DEBUG: Enviando al servidor: " + comando);

        try (DatagramSocket socket = new DatagramSocket()) {
            socket.setSoTimeout(5000);
            InetAddress direccion = InetAddress.getByName("localhost");

            // Envío
            byte[] buffer = comando.getBytes();
            DatagramPacket paquete = new DatagramPacket(buffer, buffer.length, direccion, 9999);
            socket.send(paquete);

            // recibimos
            byte[] bufferRecibo = new byte[4096];
            DatagramPacket paqueteRecibo = new DatagramPacket(bufferRecibo, bufferRecibo.length);
            socket.receive(paqueteRecibo);

            String respuesta = new String(paqueteRecibo.getData(), 0, paqueteRecibo.getLength());
            System.out.println("DEBUG: El servidor respondió: [" + respuesta + "]");

            // split
            if (respuesta.startsWith("LISTA_ORDENES:")) {
                String contenido = respuesta.replace("LISTA_ORDENES:", "");

                if (contenido.trim().isEmpty()) {
                    System.out.println("DEBUG: El servidor devolvió el prefijo correcto pero la lista está vacía.");
                    return lista;
                }

                String[] items = contenido.split("\\|");
                System.out.println("DEBUG: Se encontraron " + items.length + " items en la respuesta.");

                for (String item : items) {
                    String[] datos = item.split("\\*");
                    if (datos.length >= 2) {
                        try {
                            int id = Integer.parseInt(datos[0]);
                            String nombre = datos[1];
                            lista.add(new Orden(id, nombre));
                        } catch (NumberFormatException e) {
                            System.err.println("Error parseando ID en item: " + item);
                        }
                    }
                }
            }
        } catch (SocketTimeoutException e) {
            System.err.println("Error: Timeout al esperar respuesta del servidor.");
        } catch (Exception e) {
            System.err.println("Error general en obtenerHistorial: " + e.getMessage());
            e.printStackTrace();
        }
        return lista;
    }
    
    public static boolean borrarOrden(String nombreU, String orden, String nombreUs){
        try (DatagramSocket socket = new DatagramSocket()) {
            InetAddress address = InetAddress.getByName("localhost");
            // Enviar petición
            String mensaje = "BORRAR_ORDEN:" + nombreU + "*" + orden + "*" + nombreUs;
            byte[] buffer = mensaje.getBytes();
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length, address, 9999);
            socket.send(packet);

            byte[] bufferRespuesta = new byte[256];
            DatagramPacket packetRespuesta = new DatagramPacket(bufferRespuesta, bufferRespuesta.length);
            socket.receive(packetRespuesta);

            String respuesta = new String(packetRespuesta.getData(), 0, packetRespuesta.getLength()).trim();
            System.out.println("Respuesta del servidor: " + respuesta);

            return respuesta.startsWith("OK");

        } catch (Exception e) {
            System.out.println("Error en Borrado: " + e.getMessage());
            return false;
        }
    }
    
    public String infoOrden(String id, String nombreUsuario) {
        String anotacion = "Error";
        try (DatagramSocket socket = new DatagramSocket()) {
            InetAddress address = InetAddress.getByName("localhost");

            // petición
            String mensaje = "INFO_ORDEN:" + id + "*" + nombreUsuario;
            byte[] buffer = mensaje.getBytes();
            socket.send(new DatagramPacket(buffer, buffer.length, address, 9999));

            // respuesta
            byte[] bufferRespuesta = new byte[1024];
            DatagramPacket packetRespuesta = new DatagramPacket(bufferRespuesta, bufferRespuesta.length);
            socket.receive(packetRespuesta);

            String respuesta = new String(packetRespuesta.getData(), 0, packetRespuesta.getLength()).trim();
            System.out.println("DEBUG CLIENTE: Respuesta recibida -> " + respuesta);

            // sacamos el tipo de respuesta
            if (respuesta.startsWith("INFO_ORDEN:")) {
                anotacion = respuesta.substring(11);
            }
        } catch (Exception e) {
            System.out.println("Error en InfoOrden: " + e.getMessage());
        }
        return anotacion;
    }
}