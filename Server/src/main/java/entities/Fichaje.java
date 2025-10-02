/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

import jakarta.persistence.*;
import java.io.Serializable;


//POJO de fichajes
/**
 *
 * @author Daniel
 */
@Entity
@Table(name="fichajes")
public class Fichaje implements Serializable {
    
    @Id
    @Basic(optional = false)
    @Column(name = "id_fichaje", unique = true, nullable = false)
    private String idFichaje;
    
    @Column(name = "tipo_fichaje")
    private String tipo;
    
    @Column(name = "año")
    private int anno;
    
    @Column(name = "mes")
    private int mes;
    
    @Column(name = "dia")
    private int dia;
    
    @Column(name = "hora_fichaje")
    private String horaFichaje;
    
    @Column(name = "sumatorio_horas")
    private int sumatorioHoras;
    
    @ManyToOne
    @JoinColumn(name = "id_empleado")
    private Empleado idEmpleado;

    public Fichaje(String id_fichaje, String tipo, int anno, int mes, int dia, String hora,int sumatorioHoras, Empleado idEmpleado) {//Cosntructor completo
        this.idFichaje = id_fichaje;
        this.tipo = tipo;
        this.anno = anno;
        this.mes = mes;
        this.dia = dia;
        this.horaFichaje = hora;
        this.idEmpleado = idEmpleado;
        this.sumatorioHoras = sumatorioHoras;
    }

    public Fichaje(){//Constructor vacio
        
    }

    public String getIdFichaje() {
        return idFichaje;
    }

    public void setIdFichaje(String idFichaje) {
        this.idFichaje = idFichaje;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getAnno() {
        return anno;
    }

    public void setAnno(int anno) {
        this.anno = anno;
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    public int getDia() {
        return dia;
    }

    public void setDia(int dia) {
        this.dia = dia;
    }

    public String getHoraFichaje() {
        return horaFichaje;
    }

    public void setHoraFichaje(String horaFichaje) {
        this.horaFichaje = horaFichaje;
    }

    public int getSumatorioHoras() {
        return sumatorioHoras;
    }

    public void setSumatorioHoras(int sumatorioHoras) {
        this.sumatorioHoras = sumatorioHoras;
    }

    public Empleado getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(Empleado idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    
    
}
