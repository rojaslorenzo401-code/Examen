/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LogicaNegocio;

/**
 *
 * @author laboratorio
 */
import AccesoDatos.UsuarioDAO;
import Entidades.Usuario;
import java.util.ArrayList;

public class UsuarioBL {
    
    private final UsuarioDAO usuarioDAO;

    public UsuarioBL() {
        usuarioDAO = new UsuarioDAO();
    }

   public String registrarUsuario(String nombre, String rol) {

    if (nombre == null || nombre.trim().isEmpty()) {
        return "Error: el nombre no puede estar vacío.";
    }

    if (rol == null || rol.trim().isEmpty()) {
        return "Error: el rol no puede estar vacío.";
    }

    if (!rol.equalsIgnoreCase("Estudiante") && !rol.equalsIgnoreCase("Docente")) {
        return "Error: el rol debe ser Estudiante o Docente.";
    }

    int nuevoId = generarNuevoId();

    Usuario usuario = new Usuario(nuevoId, nombre.trim(), capitalizarRol(rol));

    boolean guardado = usuarioDAO.guardarUsuario(usuario);

    if (guardado) {
        return "Usuario registrado con ID: " + nuevoId;
    } else {
        return "Error: no se pudo registrar el usuario.";
    }
}

    private int generarNuevoId() {
    ArrayList<Usuario> usuarios = usuarioDAO.listarUsuarios();

    int maxId = 0;

    for (Usuario u : usuarios) {
        if (u.getId() > maxId) {
            maxId = u.getId();
        }
    }

    return maxId + 1;
}
    
    public ArrayList<Usuario> obtenerUsuarios() {
        return usuarioDAO.listarUsuarios();
    }

    public Usuario buscarUsuarioPorId(int id) {
        return usuarioDAO.buscarPorId(id);
    }

    public String eliminarUsuario(int id) {
        if (id <= 0) {
            return "Error: ID inválido.";
        }

        Usuario usuario = usuarioDAO.buscarPorId(id);
        if (usuario == null) {
            return "Error: el usuario no existe.";
        }

        boolean eliminado = usuarioDAO.eliminarUsuario(id);

        if (eliminado) {
            return "Usuario eliminado correctamente.";
        } else {
            return "Error: no se pudo eliminar el usuario.";
        }
    }

    private String capitalizarRol(String rol) {
        if (rol.equalsIgnoreCase("estudiante")) {
            return "Estudiante";
        }
        if (rol.equalsIgnoreCase("docente")) {
            return "Docente";
        }
        return rol;
    }
}