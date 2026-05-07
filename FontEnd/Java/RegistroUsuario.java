package bobds;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class RegistroUsuario {

    private static final String SERVER_IP = "localhost";
    private static final int SERVER_PORT = 9999;

    public void enviarRegistro(String nombre, String password) {
        try (DatagramSocket socket = new DatagramSocket()) {
            InetAddress address = InetAddress.getByName(SERVER_IP);

            String mensaje = "REGISTRAR:" + nombre + "*" + password;
            byte[] buffer = mensaje.getBytes();
            // peticion
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length, address, SERVER_PORT);
            socket.send(packet);
            
            System.out.println("Paquete UDP enviado: " + mensaje);
            
        } catch (Exception e) {
            System.out.println("Error al enviar UDP: " + e.getMessage());
        }
    }
    
    
    public boolean Login(String nombre, String password) {
        try (DatagramSocket socket = new DatagramSocket()) {
            InetAddress address = InetAddress.getByName("localhost");

            // petición
            String mensaje = "LOGIN:" + nombre + "*" + password;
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
            System.out.println("Error en Login: " + e.getMessage());
            return false;
        }
    }
}