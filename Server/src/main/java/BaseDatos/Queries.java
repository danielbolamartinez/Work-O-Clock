/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BaseDatos;

/**
 *
 * @author USER
 */
public class Queries {
    
    //Queries empleados
    public final String DATOS_EMPLEADO_CLAVE = "SELECT e FROM Empleado e WHERE e.clave = :clave";
    public final String DATOS_EMPLEADO_ID = "SELECT e FROM Empleado e WHERE e.idEmpleado = :id_empleado";
    public final String DATOS_EMPLEADO_NOMBREAPELLIDOS = "SELECT e FROM Empleado e WHERE e.nombreApellidos = :nombreApellidos";
    public final String TODOS_LOS_EMPLEADOS= "SELECT e FROM Empleado e";
    
    
    //Queries fichajes
    public final String FICHAJES_EMPLEADO_POR_IDEMPLEADO_Y_TIPO = "SELECT f FROM Fichaje f WHERE f.idEmpleado.idEmpleado = :idEmpleado AND f.anno = :anno AND f.mes = :mes AND f.dia = :dia AND f.tipo = :tipo ORDER BY f.horaFichaje DESC";
    //public final String FICHAJES_EMPLEADO_POR_IDEMPLEADO_SALID = "SELECT f FROM Fichaje f WHERE f.empleado.idEmpleado = :idEmpleado AND f.tipo = :tipo ORDER BY f.fechaFichaje DESC";
    public final String FICHAJES_EMPLEADO_POR_IDEMPLEADO_EXISTE_ENTRADA = "SELECT f FROM Fichaje f WHERE f.idEmpleado.idEmpleado = :idEmpleado AND f.anno = :anno AND f.mes = :mes AND f.dia = :dia AND f.tipo = 'entrada'";
    public final String FICHAJES_EMPLEADO_POR_IDEMPLEADO_EXISTE_SALIDA = "SELECT f FROM Fichaje f WHERE f.idEmpleado.idEmpleado = :idEmpleado AND f.anno = :anno AND f.mes = :mes AND f.dia = :dia AND f.tipo = 'salida'";

}
