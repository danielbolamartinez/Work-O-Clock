/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Collection;
import java.util.Random;

//POJO de empleado
/**
 *
 * @author Daniel
 */
@Entity
@Table(name = "empleados")
//@NamedQuery(name = "Empleado.validaciondeCLave", query = "SELECT e.idEmpleado FROM Empleado e WHERE e.clave = :clave")//Consulta de usuario por clave
public class Empleado implements Serializable {

    @Id
    @Basic(optional = false)
    @Column(name = "id_empleado", unique = true, nullable = false)
    private String idEmpleado;

    @Column(name = "nombre_apellidos", nullable = false)
    private String nombreApellidos;

    @Column(name = "clave", unique = true, nullable = false)
    private String clave;

    @Column(name = "hora_inicio")
    private String horaInicio;

    @Column(name = "trabajando")
    private Boolean trabajando;

    @Column(name = "horas_extra")
    private int horasExtra;

    @OneToMany(mappedBy = "idEmpleado", cascade = CascadeType.ALL)
    private Collection<Fichaje> fichajeCollection;

    public Empleado() {

    }

    public Empleado(String id_emple, String nomap, String clave, String horaInicio, String horaFinal, Boolean trabajando, int horas_extra) {
        this.idEmpleado = id_emple;
        this.nombreApellidos = nomap;
        this.clave = clave;
        this.horaInicio = horaInicio;
        this.trabajando = trabajando;
        this.horasExtra = horas_extra;
    }

    public Empleado(String nomap, String horaInicio, String horaFinal, int horas_extra) {
        idEmpleado = idGenerator();
        this.nombreApellidos = nomap;
        this.horaInicio = horaInicio;
        this.horasExtra = horas_extra;
        clave = randomKeyGenerator();
    }

    public String getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(String idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public String getNombreApellidos() {
        return nombreApellidos;
    }

    public void setNombreApellidos(String nombreApellidos) {
        this.nombreApellidos = nombreApellidos;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    public String getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(String horaInicio) {
        this.horaInicio = horaInicio;
    }

    public Boolean getTrabajando() {
        return trabajando;
    }

    public void setTrabajando(Boolean trabajando) {
        this.trabajando = trabajando;
    }

    public Integer getHorasExtra() {
        return horasExtra;
    }

    public void setHorasExtra(int horasExtra) {
        this.horasExtra = horasExtra;
    }

    //Otros códigos
    private String randomKeyGenerator() {//Código para generar claves aleatorias
        int length = 4;
        String characters = "0123456789";
        StringBuilder key = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < length; i++) {
            key.append(characters.charAt(random.nextInt(characters.length())));
        }
        return key.toString();
    }

    private String idGenerator() {
        String letters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String numbers = "0123456789";
        StringBuilder id = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < 2; i++) {
            id.append(letters.charAt(random.nextInt(letters.length())));
        }
        for (int i = 0; i < 4; i++) {
            id.append(numbers.charAt(random.nextInt(numbers.length())));
        }
        return id.toString();
    }

    

}
