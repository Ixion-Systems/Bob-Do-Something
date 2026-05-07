package pruebasocketserver;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.sql.*;
import java.net.InetAddress;

public class PruebaSocketServer {

    static final String DB_URL = "jdbc:mariadb://localhost:3306/BOBDS";
    static final String USER = "root";
    static final String PASS = "1234";

    public static void main(String[] args) {
        try {
            DatagramSocket socket = new DatagramSocket(9999);
            System.out.println("Servidor iniciado. Esperando peticiones...");

            while (true) {
                byte[] bufferRecibo = new byte[1024]; 
                DatagramPacket paquete = new DatagramPacket(bufferRecibo, bufferRecibo.length);
                
                socket.receive(paquete);
                String recibido = new String(paquete.getData(), 0, paquete.getLength()).trim();
                System.out.println("Mensaje recibido: " + recibido);

                String[] partes = recibido.split(":");
                System.out.println("Accion: " + partes[0] + " | datos: " + partes[1]);
                String respuestaParaCliente = "ERROR:Formato invalido";

                if (partes.length == 2) {
                    System.out.println("Dentro de la funcion requerida");
                    String accion = partes[0].toUpperCase();
                    String cuerpo = partes[1];
                    String[] datos = cuerpo.split("\\*");
                    if(datos.length >= 2) {
                        for (int i = 0; i < datos.length; i++) {
                            // Usamos (i + 1) para que la enumeración empiece en 1, 2, 3... en lugar de 0
                            System.out.println("Dato " + (i + 1) + ": " + datos[i]);
                        }
                    }             
                    switch (accion) {
                        case "REGISTRAR":
                            if (datos.length == 2) respuestaParaCliente = registrarUsuario(datos[0], datos[1]);
                            break;
                        case "LOGIN":
                            if (datos.length == 2) respuestaParaCliente = iniciarSesion(datos[0], datos[1]);
                            break;
                        case "UNIDAD":
                            if (datos.length == 4) respuestaParaCliente = agregarUnidad(datos[0], datos[1], datos[2], datos[3]);
                            break;
                        case "LISTAR":
                            if (datos.length == 1) respuestaParaCliente = listarUnidades(datos[0]);
                            break;
                        case "MODIFICAR":
                            if (datos.length == 4) respuestaParaCliente = modificarUnidad(datos[0], datos[1], datos[2], datos[3]);
                            break;
                        case "DETALLES":
                            if (datos.length == 2) respuestaParaCliente = traerInfoUnidad(datos[0], datos[1]);
                            break;
                        case "LISTAR_ORDENES":
                            if (datos.length == 2) respuestaParaCliente = listadoOrdenes(datos[0], datos[1]);
                            break;
                        case "NUEVA_ORDEN":
                            if (datos.length == 4) respuestaParaCliente = agregarOrden(datos[0], datos[1], datos[2], datos[3]);
                            break;
                        case "BORRAR_ORDEN":
                            if (datos.length == 3) respuestaParaCliente = eliminarOrden(datos[0], datos[1], datos[2]);
                            break;
                        case "BORRAR_UNIDAD":
                            if (datos.length == 2) respuestaParaCliente = eliminarUnidad(datos[0], datos[1]);
                            break;
                        case "INFO_ORDEN":
                            if (datos.length == 2) respuestaParaCliente = traerInfoOrden(datos[0], datos[1]);
                            break;
                        case "CAMBIAR_ESTADO_UNIDAD":
                            if (datos.length == 3) respuestaParaCliente = CambiarEstadoUnidad(datos[0], datos[1], datos[2]);
                            break;
                        default:
                            respuestaParaCliente = "ERROR:Accion desconocida";
                    }
                }

                byte[] bufferEnvio = respuestaParaCliente.getBytes();
                DatagramPacket paqueteRespuesta = new DatagramPacket(bufferEnvio, bufferEnvio.length, paquete.getAddress(), paquete.getPort());
                socket.send(paqueteRespuesta);
            } 
        } catch (IOException e) {
            System.out.println("Error de Socket: " + e.getMessage());
        }
    }


    public static String registrarUsuario(String usuario, String password) {
        return ejecutarProcedure("{CALL RegistrarUsuario(?, ?)}", usuario, password);
    }

    public static String iniciarSesion(String usuario, String password) {
        return ejecutarProcedure("{CALL InicioSesion(?, ?)}", usuario, password);
    }

    public static String agregarUnidad(String idUnidad, String usuario, String nombreUni, String descUni) {
        return ejecutarProcedure("{CALL AgregarUnidad(?, ?, ?, ?)}", idUnidad, usuario, nombreUni, descUni);
    }

    public static String modificarUnidad(String nombreNuevo, String descNuevo, String usuario, String id) {
        return ejecutarProcedure("{CALL ModificarUnidad(?, ?, ?, ?)}", nombreNuevo, descNuevo, usuario, id);
    }

    public static String agregarOrden(String idUni, String titulo, String anotaciones, String usuario) {
        try {
            DatagramSocket socketR = new DatagramSocket();
            String mensajeRobot = idUni.trim() + "*" + titulo.trim() + "*" + usuario.trim();
            byte[] bufferEnvioR = mensajeRobot.getBytes();

            InetAddress ipLocal = InetAddress.getByName("127.0.0.1");
            DatagramPacket paqueteRespuestaR = new DatagramPacket(bufferEnvioR, bufferEnvioR.length, ipLocal, 8888);

            socketR.send(paqueteRespuestaR);
            System.out.println("Orden enviada al Robot en puerto 8888.");

            socketR.close();
        } catch (IOException e) {
            System.out.println("Error de Socket al contactar al Robot: " + e.getMessage());
        }
        return ejecutarProcedure("{CALL AgregarOrden(?, ?, ?, ?)}", idUni, titulo, anotaciones, usuario);
    }

    public static String eliminarOrden(String nombreUni, String nombreOrd, String nombreUsuario) {
        return ejecutarProcedure("{CALL EliminarOrden(?, ?, ?)}", nombreUni, nombreOrd, nombreUsuario);
    }
    
    public static String eliminarUnidad(String nombreUni, String nombreUsuario) {
        return ejecutarProcedure("{CALL EliminarUnidad(?, ?)}", nombreUni, nombreUsuario);
    }
    
    public static String CambiarEstadoUnidad(String idModelo, String idEstado, String nombreUsuario) {
        return ejecutarProcedure("{CALL CambiarEstadoUnidad(?, ?, ?)}",idModelo , idEstado, nombreUsuario);
    }
    
    public static String traerInfoOrden(String nombreUnidad, String usuario) {
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS)) {
            CallableStatement stmt = conn.prepareCall("{CALL TraerInfoOrden(?, ?)}");
            stmt.setString(1, nombreUnidad);
            stmt.setString(2, usuario);

            boolean results = stmt.execute();

            while (results) {
                try (ResultSet rs = stmt.getResultSet()) {
                    if (rs.next()) {
                        String anotaciones = rs.getString("Anotaciones");
                        return "INFO_ORDEN:" + anotaciones;
                    }
                }
                // solo si no hay nada
                results = stmt.getMoreResults();
            }

            return "ERROR:No se encontró información para esta orden";

        } catch (SQLException e) {
            return "ERROR:" + e.getMessage();
        }
    }


    public static String listarUnidades(String usuario) {
        StringBuilder sb = new StringBuilder("LISTA:");
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS)) {
            CallableStatement stmt = conn.prepareCall("{CALL ListarUnidades(?)}");
            stmt.setString(1, usuario);
            
            boolean results = stmt.execute();
            boolean tieneDatos = false;

            while (results) {
                ResultSet rs = stmt.getResultSet();
                if (rs != null && rs.getMetaData().getColumnCount() >= 2) {
                    while (rs.next()) {
                        tieneDatos = true;
                        sb.append(rs.getString(1)).append("*").append(rs.getString(2)).append("|"); 
                    }
                }
                results = stmt.getMoreResults();
            }
            return tieneDatos ? sb.toString() : "ERROR:No se encontraron unidades";
        } catch (SQLException e) { return "ERROR:" + e.getMessage(); }
    }

    public static String traerInfoUnidad(String id, String usuario) {
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS)) {
            CallableStatement stmt = conn.prepareCall("{CALL TraerInfoUnidad(?, ?)}");
            stmt.setInt(1, Integer.parseInt(id));
            stmt.setString(2, usuario);
            
            boolean results = stmt.execute();
            while (results) {
                ResultSet rs = stmt.getResultSet();
                if (rs != null && rs.getMetaData().getColumnCount() > 1) {
                    if (rs.next()) {
                        return "DETALLES:" + rs.getString("Descripcion") + "*" + rs.getString("EstadoUnidad");
                    }
                }
                results = stmt.getMoreResults();
            }
            return "ERROR:Sin detalles";
        } catch (SQLException e) { return "ERROR:" + e.getMessage(); }
    }

    public static String listadoOrdenes(String nombreUnidad, String usuario) {
        StringBuilder sb = new StringBuilder("LISTA_ORDENES:");
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS)) {
            CallableStatement stmt = conn.prepareCall("{CALL ListadoOrdenes(?, ?)}");
            stmt.setString(1, nombreUnidad);
            stmt.setString(2, usuario);
            
            boolean results = stmt.execute();
            boolean tieneDatos = false;
            while (results) {
                ResultSet rs = stmt.getResultSet();
                if (rs != null && rs.getMetaData().getColumnCount() > 1) {
                    while (rs.next()) {
                        tieneDatos = true;
                        sb.append(rs.getInt("IDOrden")).append("*").append(rs.getString("Orden")).append("|");
                    }
                }
                results = stmt.getMoreResults();
            }
            return tieneDatos ? sb.toString() : "ERROR:No hay ordenes";
        } catch (SQLException e) { return "ERROR:" + e.getMessage(); }
    }

    private static String ejecutarProcedure(String sql, String... params) {
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS)) {
            CallableStatement stmt = conn.prepareCall(sql);
            for (int i = 0; i < params.length; i++) {
                stmt.setString(i + 1, params[i]);
            }
            
            boolean results = stmt.execute();
            while (results) {
                ResultSet rs = stmt.getResultSet();
                if (rs != null && rs.next()) {
                    //Obtenemos por índice
                    String estado = rs.getString(1); // Columna 1
                    String mensaje = rs.getString(2); // Columna 2

                    String mensajeFinal = (mensaje == null) ? "Sin mensaje" : mensaje;

                    System.out.println("DEBUG - Estado recuperado: " + estado + ", Mensaje recuperado: " + mensajeFinal);

                    return estado + "*" + mensajeFinal;
                }
                results = stmt.getMoreResults();
            }
        } catch (SQLException e) {
            return "ERROR:" + e.getMessage();
        }
        return "ERROR:Sin respuesta";
    }
}