package com.example.workoclock.Empleado;

public class Empleado {//Nos sirve como objeto para guardar la información del Empleado en cuestión

    private String idEmpleado, clave, nombreApellidos, horaLlegada, horaSalida;

    private int horasExtra;

    private Boolean validarClave = false;

    public Empleado() {
        this.validarClave = false;
    }

    public Empleado(String idEmpleado, String clave, String nombreApellidos, String horaLlegada, String horaSalida, int horasExtra, Boolean validarFichaje) {
        this.idEmpleado = idEmpleado;
        this.clave = clave;
        this.nombreApellidos = nombreApellidos;
        this.horaLlegada = horaLlegada;
        this.horaSalida = horaSalida;
        this.horasExtra = horasExtra;
        this.validarClave = validarFichaje;
    }

    public String getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(String idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    public String getNombreApellidos() {
        return nombreApellidos;
    }

    public void setNombreApellidos(String nombreApellidos) {
        this.nombreApellidos = nombreApellidos;
    }

    public String getHoraLlegada() {
        return horaLlegada;
    }

    public void setHoraLlegada(String horaLlegada) {
        this.horaLlegada = horaLlegada;
    }

    public String getHoraSalida() {
        return horaSalida;
    }

    public void setHoraSalida(String horaSalida) {
        this.horaSalida = horaSalida;
    }

    public int getHorasExtra() {
        return horasExtra;
    }

    public void setHorasExtra(int horasExtra) {
        this.horasExtra = horasExtra;
    }

    public Boolean getValidarClave() {
        return validarClave;
    }

    public void setValidarClave(Boolean validarFichaje) {
        this.validarClave = validarFichaje;
    }

}

