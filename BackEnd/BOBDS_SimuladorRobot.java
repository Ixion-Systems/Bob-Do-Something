package bobds_pruebarobot;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Collections;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class BOBDS_PruebaRobot {

    // Lista de IDs que están trabajando actualmente
    private static Set<String> unidadesTrabajando = Collections.synchronizedSet(new HashSet<>());

    public static void main(String[] args) {
        try {
            DatagramSocket socket = new DatagramSocket(8888);
            System.out.println("Robot iniciado. Esperando múltiples órdenes...");

            while (true) {
                byte[] bufferRecibo = new byte[1024];
                DatagramPacket paquete = new DatagramPacket(bufferRecibo, bufferRecibo.length);

                socket.receive(paquete); // Escucha sin bloquear el trabajo de los otros
                String recibido = new String(paquete.getData(), 0, paquete.getLength()).trim();
                
                String[] partes = recibido.split("\\*");

                if (partes.length >= 3) {
                    String IDUnidad = partes[0];
                    String Orden = partes[1];
                    String NomUsuario = partes[2];

                    // Si la unidad ya está trabajando, ignorar la nueva orden
                    if (unidadesTrabajando.contains(IDUnidad)) {
                        System.out.println("AVISO: La unidad " + IDUnidad + " ya está ocupada. Orden ignorada.");
                    } else {
                        // esta orden no bloquea el socket
                        new Thread(() -> {
                            procesarOrdenCompleta(socket, IDUnidad, Orden, NomUsuario);
                        }).start();
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error de socket: " + e.getMessage());
        }
    }

    private static void procesarOrdenCompleta(DatagramSocket socket, String id, String orden, String usuario) {
        unidadesTrabajando.add(id); // Registrar que esta unidad está ocupada
        
        if (ejecutarOrden(id, orden)) {
            try {
                System.out.println("\n[!] Unidad " + id + " terminó. Avisando al servidor...");
                String respuesta = "CAMBIAR_ESTADO_UNIDAD:" + id + "*" + 2 + "*" + usuario;
                byte[] buffer = respuesta.getBytes();
                InetAddress ipServer = InetAddress.getByName("127.0.0.1");
                DatagramPacket paqueteRespuesta = new DatagramPacket(buffer, buffer.length, ipServer, 9999);
                
                // Nota: El socket es thread-safe para enviar
                socket.send(paqueteRespuesta);
            } catch (IOException e) {
                System.out.println("Error al responder al servidor: " + e.getMessage());
            }
        }
        
        unidadesTrabajando.remove(id); // Liberar la unidad para que pueda recibir otra orden
    }

    public static Boolean ejecutarOrden(String IDUnidad, String Orden) {
        Random rand = new Random();
        int duracion = 5 + rand.nextInt(16);
        long inicio = System.currentTimeMillis();
        long ultimoPunto = inicio;
        
        System.out.println("\n>>> INICIANDO: Unidad " + IDUnidad + " (" + Orden + ") - Duración: " + duracion + "s");

        while ((System.currentTimeMillis() - inicio) < duracion * 1000) {
            if (System.currentTimeMillis() - ultimoPunto >= 1000) {
                ultimoPunto = System.currentTimeMillis();
            }
        }
        return true;
    }
}