/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LogicaNegocio;

/**
 *
 * @author laboratorio
 */
import AccesoDatos.AccesoDAO;
import AccesoDatos.UsuarioDAO;
import Entidades.AccesoLaboratorio;
import Entidades.Usuario;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class AccesoBL {

    private final AccesoDAO accesoDAO;
    private final UsuarioDAO usuarioDAO;
    private final DateTimeFormatter formatter;

    public AccesoBL() {
        accesoDAO = new AccesoDAO();
        usuarioDAO = new UsuarioDAO();
        formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    }

    public String registrarEntrada(int idUsuario) {
        if (idUsuario <= 0) {
            return "Error: ID de usuario inválido.";
        }

        Usuario usuario = usuarioDAO.buscarPorId(idUsuario);
        if (usuario == null) {
            return "Error: el usuario no existe.";
        }

        AccesoLaboratorio accesoPendiente = accesoDAO.obtenerAccesoPendiente(idUsuario);
        if (accesoPendiente != null) {
            return "Error: no se puede registrar otra entrada sin registrar la salida.";
        }

        String fechaHoraActual = LocalDateTime.now().format(formatter);
        AccesoLaboratorio nuevoAcceso = new AccesoLaboratorio(idUsuario, fechaHoraActual, "PENDIENTE");

        boolean guardado = accesoDAO.guardarAcceso(nuevoAcceso);

        if (guardado) {
            return "Entrada registrada correctamente a las " + fechaHoraActual;
        } else {
            return "Error: no se pudo registrar la entrada.";
        }
    }

    public String registrarSalida(int idUsuario) {
        if (idUsuario <= 0) {
            return "Error: ID de usuario inválido.";
        }

        Usuario usuario = usuarioDAO.buscarPorId(idUsuario);
        if (usuario == null) {
            return "Error: el usuario no existe.";
        }

        AccesoLaboratorio accesoPendiente = accesoDAO.obtenerAccesoPendiente(idUsuario);
        if (accesoPendiente == null) {
            return "Error: no existe una entrada pendiente para registrar salida.";
        }

        String fechaHoraActual = LocalDateTime.now().format(formatter);
        boolean actualizado = accesoDAO.registrarSalida(idUsuario, fechaHoraActual);

        if (actualizado) {
            return "Salida registrada correctamente a las " + fechaHoraActual;
        } else {
            return "Error: no se pudo registrar la salida.";
        }
    }

    public ArrayList<AccesoLaboratorio> historialPorUsuario(int idUsuario) {
        return accesoDAO.obtenerAccesosPorUsuario(idUsuario);
    }

    public String mostrarHistorialFormateado(int idUsuario) {
        Usuario usuario = usuarioDAO.buscarPorId(idUsuario);
        if (usuario == null) {
            return "Error: el usuario no existe.";
        }

        ArrayList<AccesoLaboratorio> historial = accesoDAO.obtenerAccesosPorUsuario(idUsuario);

        if (historial.isEmpty()) {
            return "El usuario no tiene accesos registrados.";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Historial de accesos de ").append(usuario.getNombre()).append("\n");

        for (AccesoLaboratorio acceso : historial) {
            sb.append("Entrada: ").append(acceso.getFechaHoraEntrada())
              .append(" | Salida: ").append(acceso.getFechaHoraSalida())
              .append("\n");
        }

        return sb.toString();
    }

    public String calcularTiempoTotal(int idUsuario) {
        Usuario usuario = usuarioDAO.buscarPorId(idUsuario);
        if (usuario == null) {
            return "Error: el usuario no existe.";
        }

        ArrayList<AccesoLaboratorio> historial = accesoDAO.obtenerAccesosPorUsuario(idUsuario);

        if (historial.isEmpty()) {
            return "El usuario no tiene accesos registrados.";
        }

        long segundosTotales = 0;

        for (AccesoLaboratorio acceso : historial) {
            if (!acceso.getFechaHoraSalida().equalsIgnoreCase("PENDIENTE")) {
                try {
                    LocalDateTime entrada = LocalDateTime.parse(acceso.getFechaHoraEntrada(), formatter);
                    LocalDateTime salida = LocalDateTime.parse(acceso.getFechaHoraSalida(), formatter);

                    Duration duracion = Duration.between(entrada, salida);
                    segundosTotales += duracion.getSeconds();
                } catch (Exception e) {
                    return "Error al calcular el tiempo total por formato de fecha.";
                }
            }
        }

        long horas = segundosTotales / 3600;
        long minutos = (segundosTotales % 3600) / 60;
        long segundos = segundosTotales % 60;

        return "Tiempo total dentro del laboratorio de " + usuario.getNombre() + ": "
                + horas + " horas, "
                + minutos + " minutos, "
                + segundos + " segundos.";
    }
}