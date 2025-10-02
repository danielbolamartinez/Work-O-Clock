/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BaseDatos;

import entities.Empleado;
import jakarta.persistence.*;
import java.util.List;
import javax.swing.table.DefaultTableModel;


/*
Añadir: 
 - Comprobar que no se repita el empleado
 - 
 */
/**
 *
 * @author Daniel
 */
public class OperacionesEmpleados {

    Queries q = new Queries();
    Empleado emple = null;
    
    EntityManagerFactory emf;
    EntityManager em;
    
    
        

    public OperacionesEmpleados() {   
        emf = Persistence.createEntityManagerFactory("UnidadDePersistencia");
        em = emf.createEntityManager();
        

    }

    public OperacionesEmpleados(Empleado emple) {
        emf = Persistence.createEntityManagerFactory("UnidadDePersistencia");
        em = emf.createEntityManager();
        this.emple = emple;

    }

    //Métodos para consultar y modificar la tabla de datos
    public void crearEmpleado(Empleado emple) {
        em.getTransaction().begin();
        em.persist(emple);
        em.getTransaction().commit();

    }

    public void actualizarEmpleado(Empleado emple) {
        em.getTransaction().begin();
        try {
            em.merge(emple);
            em.getTransaction().commit();
            System.err.println("Empleado actualizado");
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback(); // En caso de error, deshacer la transacción
            }
            e.printStackTrace();
        } finally {
            em.close(); // Cerrar el EntityManager
        }
    }

    public void busquedaTodosEmpleados(DefaultTableModel model) {
        Query query = em.createQuery(this.q.TODOS_LOS_EMPLEADOS).setMaxResults(10);
        List<Empleado> empleados = query.getResultList();

        model.setRowCount(0);
        for (Empleado emple : empleados) {
            Object[] fila = {
            emple.getIdEmpleado() != null ? emple.getIdEmpleado() : "N/A",
            emple.getClave() != null ? emple.getClave() : "N/A",
            emple.getNombreApellidos() != null ? emple.getNombreApellidos() : "N/A",
            emple.getHoraInicio() != null ? emple.getHoraInicio() : "N/A",
            emple.getHorasExtra() // Si es int, no se necesita comprobación
        };
            model.addRow(fila);
        }
    }
    public Empleado busquedasEmpleados(String parametroBusqueda, String texto) {
        Query query;
        try {
            System.err.println(parametroBusqueda + ": " + texto);

            //Hacemos la consulta según la palabra texto que usemos
            switch (parametroBusqueda) {
                case "ID":
                    //Consulta según ID del empleado
                    query = em.createQuery(this.q.DATOS_EMPLEADO_ID);
                    query.setParameter("id_empleado", texto);
                    emple = (Empleado) query.getSingleResult();
                    break;
                case "Clave":
                    //Consulta según Clave
                    query = em.createQuery(this.q.DATOS_EMPLEADO_CLAVE);
                    query.setParameter("clave", texto);
                    emple = (Empleado) query.getSingleResult();
                    break;

                case "Nombre Apellidos":
                    //Consulta según nombre y apellidos
                    query = em.createQuery(this.q.DATOS_EMPLEADO_NOMBREAPELLIDOS);
                    query.setParameter("nombreApellidos", texto);
                    emple = (Empleado) query.getSingleResult();
                    break;

            }
        } catch (NoResultException e) {
            //En caso de que no exista, instanciamos un empleado con id null.
            emple = new Empleado();
            emple.setIdEmpleado(null);
        }
        //Obtenemos el empleado único
        return emple;
    }
     

}
