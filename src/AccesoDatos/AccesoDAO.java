/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AccesoDatos;

/**
 *
 * @author laboratorio
 */
import Entidades.AccesoLaboratorio;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class AccesoDAO {
    
    private final String archivoAccesos = "accesos.txt";
    private final String separador = ";";

    public AccesoDAO() {
        crearArchivoSiNoExiste();
    }

    private void crearArchivoSiNoExiste() {
        File archivo = new File(archivoAccesos);
        try {
            if (!archivo.exists()) {
                archivo.createNewFile();
            }
        } catch (IOException e) {
            System.out.println("Error al crear el archivo de accesos: " + e.getMessage());
        }
    }

    public boolean guardarAcceso(AccesoLaboratorio acceso) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivoAccesos, true))) {
            bw.write(acceso.getIdUsuario() + separador
                    + acceso.getFechaHoraEntrada() + separador
                    + acceso.getFechaHoraSalida());
            bw.newLine();
            return true;
        } catch (IOException e) {
            System.out.println("Error al guardar acceso: " + e.getMessage());
            return false;
        }
    }

    public ArrayList<AccesoLaboratorio> listarAccesos() {
        ArrayList<AccesoLaboratorio> lista = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(archivoAccesos))) {
            String linea;

            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) {
                    continue;
                }

                String[] partes = linea.split(separador);

                if (partes.length == 3) {
                    int idUsuario = Integer.parseInt(partes[0]);
                    String fechaHoraEntrada = partes[1];
                    String fechaHoraSalida = partes[2];

                    AccesoLaboratorio acceso = new AccesoLaboratorio(idUsuario, fechaHoraEntrada, fechaHoraSalida);
                    lista.add(acceso);
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error al listar accesos: " + e.getMessage());
        }

        return lista;
    }

    public ArrayList<AccesoLaboratorio> obtenerAccesosPorUsuario(int idUsuarioBuscado) {
        ArrayList<AccesoLaboratorio> todos = listarAccesos();
        ArrayList<AccesoLaboratorio> filtrados = new ArrayList<>();

        for (AccesoLaboratorio acceso : todos) {
            if (acceso.getIdUsuario() == idUsuarioBuscado) {
                filtrados.add(acceso);
            }
        }

        return filtrados;
    }

    public AccesoLaboratorio obtenerAccesoPendiente(int idUsuarioBuscado) {
        ArrayList<AccesoLaboratorio> lista = listarAccesos();

        for (AccesoLaboratorio acceso : lista) {
            if (acceso.getIdUsuario() == idUsuarioBuscado
                    && acceso.getFechaHoraSalida().equalsIgnoreCase("PENDIENTE")) {
                return acceso;
            }
        }

        return null;
    }

    public boolean registrarSalida(int idUsuarioBuscado, String fechaHoraSalidaNueva) {
        ArrayList<AccesoLaboratorio> lista = listarAccesos();
        boolean actualizado = false;

        for (AccesoLaboratorio acceso : lista) {
            if (acceso.getIdUsuario() == idUsuarioBuscado
                    && acceso.getFechaHoraSalida().equalsIgnoreCase("PENDIENTE")) {
                acceso.setFechaHoraSalida(fechaHoraSalidaNueva);
                actualizado = true;
                break;
            }
        }

        if (actualizado) {
            return reescribirArchivo(lista);
        }

        return false;
    }

    private boolean reescribirArchivo(ArrayList<AccesoLaboratorio> lista) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivoAccesos, false))) {
            for (AccesoLaboratorio acceso : lista) {
                bw.write(acceso.getIdUsuario() + separador
                        + acceso.getFechaHoraEntrada() + separador
                        + acceso.getFechaHoraSalida());
                bw.newLine();
            }
            return true;
        } catch (IOException e) {
            System.out.println("Error al reescribir archivo de accesos: " + e.getMessage());
            return false;
        }
    }
}