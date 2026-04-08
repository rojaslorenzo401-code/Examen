/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

/**
 *
 * @author laboratorio
 */
public class AccesoLaboratorio {
    
    private int idUsuario;
    private String fechaHoraEntrada;
    private String fechaHoraSalida;

    public AccesoLaboratorio() {
    }

    public AccesoLaboratorio(int idUsuario, String fechaHoraEntrada, String fechaHoraSalida) {
        this.idUsuario = idUsuario;
        this.fechaHoraEntrada = fechaHoraEntrada;
        this.fechaHoraSalida = fechaHoraSalida;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getFechaHoraEntrada() {
        return fechaHoraEntrada;
    }

    public void setFechaHoraEntrada(String fechaHoraEntrada) {
        this.fechaHoraEntrada = fechaHoraEntrada;
    }

    public String getFechaHoraSalida() {
        return fechaHoraSalida;
    }

    public void setFechaHoraSalida(String fechaHoraSalida) {
        this.fechaHoraSalida = fechaHoraSalida;
    }

    @Override
    public String toString() {
        return "AccesoLaboratorio{" +
                "idUsuario=" + idUsuario +
                ", fechaHoraEntrada='" + fechaHoraEntrada + '\'' +
                ", fechaHoraSalida='" + fechaHoraSalida + '\'' +
                '}';
    }
}
