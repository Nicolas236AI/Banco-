package co.edu.uniquindio.poo.model;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
/*
*programa para un Banco
autor:nicolas lopez
*fecha:12/04/26
* licencia:GNU GPL V3
 */

public class Empresa {
    //atributos
    private String nombre;
    private List<Empleado> listaEmpleados;
    private LocalTime horaEntradaEmpresa;
     //constructor vacio
    public Empresa() {
    }
//constructor con parametros
    public Empresa(String nombre, LocalTime horaEntradaEmpresa) {
        this.nombre = nombre;
        this.listaEmpleados = new ArrayList<>();
        this.horaEntradaEmpresa = horaEntradaEmpresa;
    }
//getters y setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Empleado> getListaEmpleados() {
        return listaEmpleados;
    }

    public void setListaEmpleados(List<Empleado> listaEmpleados) {
        this.listaEmpleados = listaEmpleados;
    }

    public LocalTime getHoraEntradaEmpresa() {
        return horaEntradaEmpresa;
    }

    public void setHoraEntradaEmpresa(LocalTime horaEntradaEmpresa) {
        this.horaEntradaEmpresa = horaEntradaEmpresa;
    }
//metodo toString
    @Override
    public String toString() {
        return "Empresa{" +
                "nombre='" + nombre + '\'' +
                ", listaEmpleados=" + listaEmpleados +
                ", horaEntradaEmpresa=" + horaEntradaEmpresa +
                '}';
    }
     //CRUD Empleado
    public String registrarEmpleado(String nombre, String cedula, LocalTime horaEntrada, LocalTime horaSalida, LocalTime horaEntradaEmpleado) {
        String resultado = "";
        Empleado empleadoEncontrado = buscarEmpleado(cedula);
        if (empleadoEncontrado != null) {
            resultado = "el empleado ya esta registrado";
        } else {

            Empleado empleado = new Empleado();
            listaEmpleados.add(empleado);
            resultado = "empleado registrado exitosamente";
        }
        return resultado;
    }

    public Empleado buscarEmpleado(String cedula) {
        Empleado empleadoAuxiliar = null;
        for (Empleado aux : listaEmpleados) {
            if (aux.getCedula().equals(cedula)) {
                return empleadoAuxiliar;
            }
        }
        return empleadoAuxiliar;
    }

    public String actualizarEmpleado(String nombre, String cedula, LocalTime horaEntrada, LocalTime horaSalida, LocalTime horaEntradaEmpleado) {
        String resultado = "";
        Empleado empleadoEncontrado = buscarEmpleado(cedula);
        if (empleadoEncontrado != null) {
            empleadoEncontrado.setNombre(nombre);
            empleadoEncontrado.setCedula(cedula);
            empleadoEncontrado.setHoraEntrada(horaEntrada);
            empleadoEncontrado.setHoraSalida(horaSalida);
            empleadoEncontrado.setHoraEntradaEmpleado(horaEntradaEmpleado);
            resultado = "empleado actualizado exitosamente";
        } else {
            resultado = "el empleado no existe";
        }
        return resultado;
    }

    public String borrarEmpleado(String nombre, String cedula, LocalTime horaEntrada, LocalTime horaSalida, LocalTime horaEntradaEmpleado) {
        String resultado = "";
        Empleado empleadoEncontrado = buscarEmpleado(cedula);
        if (empleadoEncontrado != null) {
            listaEmpleados.remove(empleadoEncontrado);
            resultado="empleado borrado exitosamente";
        }else{
            resultado="el empleado no existe";
        }
        return resultado;
}

    //Metodo para  verificar si un empleado llegó tarde
    public ArrayList<Empleado>consultarEmpleadosTarde(LocalTime horaEntradaEmpresa,LocalTime horaEntradaEmpleado){
        ArrayList <Empleado>resultado=new ArrayList<>();
        for(int i=0;i<listaEmpleados.size();i++) {
            Empleado empleadoAux=listaEmpleados.get(i);
            if(empleadoAux.llegoTarde(horaEntradaEmpresa)){
                resultado.add(empleadoAux);
            }
        }
        return resultado;
    }
}