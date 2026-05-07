
package bobds;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.List;

public class RegistroUnidad {
    
    public boolean guardarDatosUnidad(String idUnidad, String usuario, String nombre, String desc) {
        try (DatagramSocket socket = new DatagramSocket()) {
            InetAddress address = InetAddress.getByName("localhost");
            
            String mensaje = "UNIDAD:" + idUnidad + "*" + usuario + "*" + nombre + "*" + desc;
            byte[] buffer = mensaje.getBytes();

            DatagramPacket packet = new DatagramPacket(buffer, buffer.length, address, 9999);
            socket.send(packet);

            byte[] bufferRespuesta = new byte[256];
            DatagramPacket packetRespuesta = new DatagramPacket(bufferRespuesta, bufferRespuesta.length);
            socket.receive(packetRespuesta);

            String respuesta = new String(packetRespuesta.getData(), 0, packetRespuesta.getLength()).trim();
            return respuesta.startsWith("OK");
        } catch (Exception e) {
            System.out.println("Error al guardar unidad: " + e.getMessage());
            return false;
        }
    }
    
    public List<UnidadTupla> obtenerUnidades(String nombreUsuario) {
        List<UnidadTupla> lista = new ArrayList<>();
        try (DatagramSocket socket = new DatagramSocket()) {
            InetAddress address = InetAddress.getByName("localhost");

            // petición
            String mensaje = "LISTAR:" + nombreUsuario;
            byte[] buffer = mensaje.getBytes();
            socket.send(new DatagramPacket(buffer, buffer.length, address, 9999));

            // respuesta
            byte[] bufferRespuesta = new byte[1024];
            DatagramPacket packetRespuesta = new DatagramPacket(bufferRespuesta, bufferRespuesta.length);
            socket.receive(packetRespuesta);

            String respuesta = new String(packetRespuesta.getData(), 0, packetRespuesta.getLength()).trim();
            System.out.println("DEBUG CLIENTE: Respuesta recibida -> " + respuesta);

            // dividimos y sacamos el tipo de respuesta
            if (respuesta.startsWith("LISTA:")) {
                String[] items = respuesta.substring(6).split("\\|");
                for (String item : items) {
                    String[] datos = item.split("\\*");
                    if (datos.length >= 2) {
                        lista.add(new UnidadTupla(Integer.parseInt(datos[0]), datos[1]));
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Error en RegistroUnidad: " + e.getMessage());
        }
        return lista;
    }
    
    public List<String> infoUnidad(String id, String nombreUsuario) {
        List<String> lista = new ArrayList<>();
        try (DatagramSocket socket = new DatagramSocket()) {
            InetAddress address = InetAddress.getByName("localhost");

            // petición
            String mensaje = "DETALLES:" + id + "*" + nombreUsuario;
            byte[] buffer = mensaje.getBytes();
            socket.send(new DatagramPacket(buffer, buffer.length, address, 9999));

            // respuesta
            byte[] bufferRespuesta = new byte[1024];
            DatagramPacket packetRespuesta = new DatagramPacket(bufferRespuesta, bufferRespuesta.length);
            socket.receive(packetRespuesta);

            String respuesta = new String(packetRespuesta.getData(), 0, packetRespuesta.getLength()).trim();
            System.out.println("DEBUG CLIENTE: Respuesta recibida -> " + respuesta);

            // sacamos tipo de respuesta y split
            if (respuesta.startsWith("DETALLES:")) {
                String respuestaN = respuesta.substring(9);
                String[] datos = respuestaN.split("\\*");
                if (datos.length >= 2) {
                    lista.add(datos[0]);
                    lista.add(datos[1]);
                }
                
            }
        } catch (Exception e) {
            System.out.println("Error en InfoUnidad: " + e.getMessage());
        }
        return lista;
    }
    
    public boolean borrarUnidad(String nombreU, String nombreUs){
        try (DatagramSocket socket = new DatagramSocket()) {
            InetAddress address = InetAddress.getByName("localhost");

            // petición
            String mensaje = "BORRAR_UNIDAD:" + nombreU + "*" + nombreUs;
            byte[] buffer = mensaje.getBytes();
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length, address, 9999);
            socket.send(packet);
            
            // respuesta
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
    
    public String actualizarDatosUnidad(String NombreU, String Desc, String NombreUs, String Id) {
        try (DatagramSocket socket = new DatagramSocket()) {
            InetAddress address = InetAddress.getByName("localhost");
            String mensaje = "MODIFICAR:" + NombreU + "*" + Desc + "*" + NombreUs + "*" + Id;
            byte[] buffer = mensaje.getBytes();
            // peticion
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length, address, 9999);
            socket.send(packet);
            // respuesta
            byte[] bufferRespuesta = new byte[256];
            DatagramPacket packetRespuesta = new DatagramPacket(bufferRespuesta, bufferRespuesta.length);
            socket.receive(packetRespuesta);

            // mensaje
            return new String(packetRespuesta.getData(), 0, packetRespuesta.getLength()).trim();
        } catch (Exception e) {
            return "ERROR:No se pudo conectar con el servidor: " + e.getMessage();
        }
    }
}
