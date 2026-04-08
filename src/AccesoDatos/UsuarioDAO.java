/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AccesoDatos;

/**
 *
 * @author laboratorio
 */
import Entidades.Usuario;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class UsuarioDAO {
    
    private final String archivoUsuarios = "usuarios.txt";
    private final String separador = ";";

    public UsuarioDAO() {
        crearArchivoSiNoExiste();
    }

    private void crearArchivoSiNoExiste() {
        File archivo = new File(archivoUsuarios);
        try {
            if (!archivo.exists()) {
                archivo.createNewFile();
            }
        } catch (IOException e) {
            System.out.println("Error al crear el archivo de usuarios: " + e.getMessage());
        }
    }

    public boolean guardarUsuario(Usuario usuario) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivoUsuarios, true))) {
            bw.write(usuario.getId() + separador
                    + usuario.getNombre() + separador
                    + usuario.getRol());
            bw.newLine();
            return true;
        } catch (IOException e) {
            System.out.println("Error al guardar usuario: " + e.getMessage());
            return false;
        }
    }

    public ArrayList<Usuario> listarUsuarios() {
        ArrayList<Usuario> lista = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(archivoUsuarios))) {
            String linea;

            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) {
                    continue;
                }

                String[] partes = linea.split(separador);

                if (partes.length == 3) {
                    int id = Integer.parseInt(partes[0]);
                    String nombre = partes[1];
                    String rol = partes[2];

                    Usuario usuario = new Usuario(id, nombre, rol);
                    lista.add(usuario);
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error al listar usuarios: " + e.getMessage());
        }

        return lista;
    }

    public Usuario buscarPorId(int idBuscado) {
        ArrayList<Usuario> lista = listarUsuarios();

        for (Usuario usuario : lista) {
            if (usuario.getId() == idBuscado) {
                return usuario;
            }
        }

        return null;
    }

    public boolean eliminarUsuario(int idEliminar) {
        ArrayList<Usuario> lista = listarUsuarios();
        boolean eliminado = false;

        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getId() == idEliminar) {
                lista.remove(i);
                eliminado = true;
                break;
            }
        }

        if (eliminado) {
            return reescribirArchivo(lista);
        }

        return false;
    }

    private boolean reescribirArchivo(ArrayList<Usuario> lista) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivoUsuarios, false))) {
            for (Usuario usuario : lista) {
                bw.write(usuario.getId() + separador
                        + usuario.getNombre() + separador
                        + usuario.getRol());
                bw.newLine();
            }
            return true;
        } catch (IOException e) {
            System.out.println("Error al reescribir archivo de usuarios: " + e.getMessage());
            return false;
        }
    }
}