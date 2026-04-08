/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Presentacion;

/**
 *
 * @author laboratorio
 */
import Entidades.Usuario;
import LogicaNegocio.AccesoBL;
import LogicaNegocio.UsuarioBL;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UsuarioBL usuarioBL = new UsuarioBL();
        AccesoBL accesoBL = new AccesoBL();

        int opcion;

        do {
            System.out.println("\n===== SISTEMA DE CONTROL DE ACCESO A LABORATORIO =====");
            System.out.println("1. Registrar usuario");
            System.out.println("2. Consultar usuarios");
            System.out.println("3. Eliminar usuario");
            System.out.println("4. Registrar entrada al laboratorio");
            System.out.println("5. Registrar salida del laboratorio");
            System.out.println("6. Mostrar historial de accesos por usuario");
            System.out.println("7. Mostrar tiempo total dentro del laboratorio");
            System.out.println("8. Salir");
            System.out.print("Seleccione una opcion: ");

            try {
                opcion = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                opcion = 0;
            }

            switch (opcion) {
                case 1:
                    registrarUsuario(sc, usuarioBL);
                    break;

                case 2:
                    consultarUsuarios(usuarioBL);
                    break;

                case 3:
                    eliminarUsuario(sc, usuarioBL);
                    break;

                case 4:
                    registrarEntrada(sc, accesoBL);
                    break;

                case 5:
                    registrarSalida(sc, accesoBL);
                    break;

                case 6:
                    mostrarHistorial(sc, accesoBL);
                    break;

                case 7:
                    mostrarTiempoTotal(sc, accesoBL);
                    break;

                case 8:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opcion invalida. Intente de nuevo.");
                    break;
            }

        } while (opcion != 8);

        sc.close();
    }

    private static void registrarUsuario(Scanner sc, UsuarioBL usuarioBL) {
    try {
        System.out.println("\n--- REGISTRAR USUARIO ---");

        System.out.print("Ingrese el nombre: ");
        String nombre = sc.nextLine();

        System.out.println("Seleccione el rol:");
        System.out.println("1. Estudiante");
        System.out.println("2. Docente");
        System.out.print("Opcion: ");

        int opcionRol = Integer.parseInt(sc.nextLine());

        String rol;

        switch (opcionRol) {
            case 1:
                rol = "Estudiante";
                break;
            case 2:
                rol = "Docente";
                break;
            default:
                System.out.println("Opcion invalida.");
                return;
        }

        String resultado = usuarioBL.registrarUsuario(nombre, rol);
        System.out.println(resultado);

    } catch (Exception e) {
        System.out.println("Error: datos invalidos.");
    }
}

    private static void consultarUsuarios(UsuarioBL usuarioBL) {
        System.out.println("\n--- LISTA DE USUARIOS ---");

        ArrayList<Usuario> usuarios = usuarioBL.obtenerUsuarios();

        if (usuarios.isEmpty()) {
            System.out.println("No hay usuarios registrados.");
            return;
        }

        for (Usuario usuario : usuarios) {
            System.out.println("ID: " + usuario.getId()
                    + " | Nombre: " + usuario.getNombre()
                    + " | Rol: " + usuario.getRol());
        }
    }

    private static void eliminarUsuario(Scanner sc, UsuarioBL usuarioBL) {
        try {
            System.out.println("\n--- ELIMINAR USUARIO ---");
            System.out.print("Ingrese el ID del usuario a eliminar: ");
            int id = Integer.parseInt(sc.nextLine());

            String resultado = usuarioBL.eliminarUsuario(id);
            System.out.println(resultado);

        } catch (Exception e) {
            System.out.println("Error: ID invalido.");
        }
    }

    private static void registrarEntrada(Scanner sc, AccesoBL accesoBL) {
        try {
            System.out.println("\n--- REGISTRAR ENTRADA ---");
            System.out.print("Ingrese el ID del usuario: ");
            int idUsuario = Integer.parseInt(sc.nextLine());

            String resultado = accesoBL.registrarEntrada(idUsuario);
            System.out.println(resultado);

        } catch (Exception e) {
            System.out.println("Error: ID invalido.");
        }
    }

    private static void registrarSalida(Scanner sc, AccesoBL accesoBL) {
        try {
            System.out.println("\n--- REGISTRAR SALIDA ---");
            System.out.print("Ingrese el ID del usuario: ");
            int idUsuario = Integer.parseInt(sc.nextLine());

            String resultado = accesoBL.registrarSalida(idUsuario);
            System.out.println(resultado);

        } catch (Exception e) {
            System.out.println("Error: ID invalido.");
        }
    }

    private static void mostrarHistorial(Scanner sc, AccesoBL accesoBL) {
        try {
            System.out.println("\n--- HISTORIAL DE ACCESOS ---");
            System.out.print("Ingrese el ID del usuario: ");
            int idUsuario = Integer.parseInt(sc.nextLine());

            String historial = accesoBL.mostrarHistorialFormateado(idUsuario);
            System.out.println(historial);

        } catch (Exception e) {
            System.out.println("Error: ID invalido.");
        }
    }

    private static void mostrarTiempoTotal(Scanner sc, AccesoBL accesoBL) {
        try {
            System.out.println("\n--- TIEMPO TOTAL EN LABORATORIO ---");
            System.out.print("Ingrese el ID del usuario: ");
            int idUsuario = Integer.parseInt(sc.nextLine());

            String resultado = accesoBL.calcularTiempoTotal(idUsuario);
            System.out.println(resultado);

        } catch (Exception e) {
            System.out.println("Error: ID invalido.");
        }
    }
}