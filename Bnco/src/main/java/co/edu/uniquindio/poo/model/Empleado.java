package co.edu.uniquindio.poo.model;

import java.time.LocalTime;


public class Empleado {
//atributos
    private String nombre;
    private String cedula;
    private LocalTime horaEntrada;
    private LocalTime horaSalida;
    private Empresa ownedByEmpresa;
    private LocalTime horaEntradaEmpleado;
//constructor vacio
    public Empleado() {
    }
    //constructor

    public Empleado(String nombre, String cedula, LocalTime horaEntrada, LocalTime horaSalida, Empresa ownedByEmpresa, LocalTime horaEntradaEmpleado) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.horaEntrada = horaEntrada;
        this.horaSalida = horaSalida;
        this.ownedByEmpresa = ownedByEmpresa;
        this.horaEntradaEmpleado = horaEntradaEmpleado;
    }
    //getters y setters

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public LocalTime getHoraEntrada() {
        return horaEntrada;
    }

    public void setHoraEntrada(LocalTime horaEntrada) {
        this.horaEntrada = horaEntrada;
    }

    public LocalTime getHoraSalida() {
        return horaSalida;
    }

    public void setHoraSalida(LocalTime horaSalida) {
        this.horaSalida = horaSalida;
    }

    public Empresa getOwnedByEmpresa() {
        return ownedByEmpresa;
    }

    public void setOwnedByEmpresa(Empresa ownedByEmpresa) {
        this.ownedByEmpresa = ownedByEmpresa;
    }

    public LocalTime getHoraEntradaEmpleado() {
        return horaEntradaEmpleado;
    }

    public void setHoraEntradaEmpleado(LocalTime horaEntradaEmpleado) {
        this.horaEntradaEmpleado = horaEntradaEmpleado;
    }
//metodo toString
    @Override
    public String toString() {
        return "Empleado{" +
                "nombre='" + nombre + '\'' +
                ", cedula='" + cedula + '\'' +
                ", horaEntrada=" + horaEntrada +
                ", horaSalida=" + horaSalida +
                ", ownedByEmpresa=" + ownedByEmpresa +
                ", horaEntradaEmpleado=" + horaEntradaEmpleado +
                '}';
    }
    //metodo para saber si llego tarde
    public boolean llegoTarde(LocalTime horaEntradaEmpresa){
        boolean resultado=false;
        if(horaEntrada.isAfter(horaEntradaEmpresa)){
            resultado=true;
        }
        return resultado;
    }
}


