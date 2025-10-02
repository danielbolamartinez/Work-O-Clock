/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BaseDatos;

import entities.Empleado;
import entities.Fichaje;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.NoResultException;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author USER
 */
public class OperacionesFichajes {

    Queries q = new Queries();
    EntityManager em = null;
    Fichaje fichaje = new Fichaje();

    public OperacionesFichajes() {//Constructor vacío
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("UnidadDePersistencia");
        em = emf.createEntityManager();
        em.getTransaction().begin();
    }

    public OperacionesFichajes(Fichaje fichaje) {//Constructor en caso de querer consultar o modificar un ultimoFichaje
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("UnidadDePersistencia");
        em = emf.createEntityManager();
        em.getTransaction().begin();
        this.fichaje = fichaje;
    }

    //Métodos de busqueda y modificación de fichajes
    //Metodo para buscar ultimo fichaje de un empleado según tipo
    public Fichaje obtenerUltimoFichajeEmpleadoPorTipo(String idEmpleado, String tipo) {//Método para buscar el último ultimoFichaje del empleado segun su id de empleado
        System.err.println("Buscamos el último fichaje de tipo " + tipo);
        LocalDateTime ahora = LocalDateTime.now();
        Query query = em.createQuery(this.q.FICHAJES_EMPLEADO_POR_IDEMPLEADO_Y_TIPO).setMaxResults(1);
        query.setParameter("idEmpleado", idEmpleado);
        query.setParameter("anno", ahora.getYear());
        query.setParameter("mes", ahora.getMonthValue());
        query.setParameter("dia", ahora.getDayOfMonth());
        query.setParameter("dia", ahora.getDayOfMonth());
        query.setParameter("tipo", tipo);
        fichaje = (Fichaje) query.getSingleResult();
        System.out.println(fichaje.toString());
        return fichaje;
    }

    public Boolean booleanUltimoFichajeEmpleadoDeEntrada(String idEmpleado, LocalDateTime fichaje) {
        Boolean hayEntrada = false;
        Fichaje ultimoFichaje = new Fichaje();
        Query query = em.createQuery(this.q.FICHAJES_EMPLEADO_POR_IDEMPLEADO_EXISTE_ENTRADA).setMaxResults(1);
        query.setParameter("idEmpleado", idEmpleado);
        query.setParameter("anno", fichaje.getYear());
        query.setParameter("mes", fichaje.getMonthValue());
        query.setParameter("dia", fichaje.getDayOfMonth());
        try {
            ultimoFichaje = (Fichaje) query.getSingleResult();
            hayEntrada = true;
        } catch (NoResultException ex) {
            hayEntrada = false;
        }
        return hayEntrada;
    }

    public Boolean booleanUltimoFichajeEmpleadoDeSalida(String idEmpleado, LocalDateTime fichaje) {
        Boolean haySalida = false;
        Fichaje ultimoFichaje = new Fichaje();
        Query query = em.createQuery(this.q.FICHAJES_EMPLEADO_POR_IDEMPLEADO_EXISTE_SALIDA).setMaxResults(1);
        query.setParameter("idEmpleado", idEmpleado);
        query.setParameter("anno", fichaje.getYear());
        query.setParameter("mes", fichaje.getMonthValue());
        query.setParameter("dia", fichaje.getDayOfMonth());
        try {
            ultimoFichaje = (Fichaje) query.getSingleResult();
            haySalida = true;
        } catch (NoResultException ex) {
            haySalida = false;
        }
        return haySalida;
    }

    //Método para crear un ultimoFichaje
    public int crearFichaje(Empleado emple, String horaFichaje) {

        //Extraemos todos lo datos necesarios para guardar el ultimoFichaje
        LocalDateTime fichaje = LocalDateTime.parse(horaFichaje);

        if (!emple.getTrabajando() && !booleanUltimoFichajeEmpleadoDeEntrada(emple.getIdEmpleado(), fichaje)) {
            fichajeEntrada(emple, horaFichaje);
            return 1;

        } else if (emple.getTrabajando() && !booleanUltimoFichajeEmpleadoDeSalida(emple.getIdEmpleado(), fichaje)) {
            fichajeSalida(emple, horaFichaje);
            return 2;

        } else {// Si va a fichar pero ya hay fichaje de entrada y salida
            
            return 3;
        }

    }

    //Método para guardar el fichaje de entrada
    public void fichajeEntrada(Empleado emple, String horaFichaje) {
        //Extraemos todos lo datos necesarios para guardar el ultimoFichaje
        LocalDateTime fichaje = LocalDateTime.parse(horaFichaje);
        int year = fichaje.getYear();
        int month = fichaje.getMonthValue();
        int day = fichaje.getDayOfMonth();
        String hour = String.format("%02d:%02d", fichaje.getHour(), fichaje.getMinute());

        String hashFichaje = null;
        try {
            hashFichaje = crearHash(horaFichaje);
        } catch (NoSuchAlgorithmException ex) {
            Logger.getLogger(OperacionesFichajes.class.getName()).log(Level.SEVERE, null, ex);
        }

        String idFichaje = "e" + hashFichaje;
        //El tipo de ultimoFichaje es de entrada
        String tipo = "entrada";
        emple.setTrabajando(true);
        int sumatorioHoras = sumatorioHorasEntrada(horaFichaje, emple.getHoraInicio());
        System.err.println("Tipo de fichaje: " + tipo);
        //Cambiamos las horas extra del empleado
        emple.setHorasExtra(emple.getHorasExtra() + sumatorioHoras);
        //Creamos el Fichaje nuevoFichaje
        Fichaje nuevoFichaje = new Fichaje(idFichaje, tipo, year, month, day, hour, sumatorioHoras, emple);
        //Lo persistimos
        try {
            em.persist(nuevoFichaje);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        }
    }
    
    //Método para guardar el fichaje de salida
    public void fichajeSalida(Empleado emple, String horaFichaje) {
        //Extraemos todos lo datos necesarios para guardar el ultimoFichaje
        LocalDateTime fichaje = LocalDateTime.parse(horaFichaje);
        int year = fichaje.getYear();
        int month = fichaje.getMonthValue();
        int day = fichaje.getDayOfMonth();
        String hour = String.format("%02d:%02d", fichaje.getHour(), fichaje.getMinute());

        String hashFichaje = null;
        try {
            hashFichaje = crearHash(horaFichaje);
        } catch (NoSuchAlgorithmException ex) {
            Logger.getLogger(OperacionesFichajes.class.getName()).log(Level.SEVERE, null, ex);
        }

        String idFichaje = "s" + hashFichaje;
        String tipo = "salida";
        emple.setTrabajando(false);
        int sumatorioHoras = sumatorioHorasSalida(horaFichaje, obtenerUltimoFichajeEmpleadoPorTipo(emple.getIdEmpleado(), "entrada").getHoraFichaje());
        System.err.println("Tipo de fichaje: " + tipo);
        //Cambiamos las horas extra del empleado
        emple.setHorasExtra(emple.getHorasExtra() + sumatorioHoras);
        //Creamos el Fichaje nuevoFichaje
        Fichaje nuevoFichaje = new Fichaje(idFichaje, tipo, year, month, day, hour, sumatorioHoras, emple);
        //Lo persistimos
        try {
            em.persist(nuevoFichaje);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        }
    }

    public int sumatorioHorasSalida(String horaFichaje, String horaLlegada) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
        LocalTime horaFichajeLocalTime = convertirALocalTime(horaFichaje);
        LocalTime horaSalidaLocalTime = (LocalTime.parse(horaLlegada, formatter)).plusHours(8);

        int diferenciaEnMinutos = (int) Duration.between(horaSalidaLocalTime, horaFichajeLocalTime).toMinutes();
        System.err.println("Computo horas: " + diferenciaEnMinutos);
        return diferenciaEnMinutos;
    }

    public int sumatorioHorasEntrada(String horaFichaje, String horaInicio) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
        LocalTime horaFichajeLocalTime = convertirALocalTime(horaFichaje);
        LocalTime horaSalidaLocalTime = (LocalTime.parse(horaInicio, formatter));

        int diferenciaEnMinutos = (int) Duration.between(horaSalidaLocalTime, horaFichajeLocalTime).toMinutes();
        System.err.println("Diferencia de minutos: " + diferenciaEnMinutos);
        if (diferenciaEnMinutos > 0) {
            diferenciaEnMinutos = 0;
        }
        System.err.println("Computo horas: " + diferenciaEnMinutos);
        return diferenciaEnMinutos;
    }

    public LocalTime convertirALocalTime(String horaFichaje) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSSSS");

        // Parseamos la fecha y hora completa a LocalDateTime
        LocalDateTime localDateTime = LocalDateTime.parse(horaFichaje, formatter);
        return localDateTime.toLocalTime();
    }

    public String crearHash(String horaFichaje) throws NoSuchAlgorithmException {
        MessageDigest md;
        String idHash = null;
            md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(horaFichaje.getBytes());
            StringBuilder id = new StringBuilder();
            for (int i = 0; i < 6; i++) { // Truncamos a 6 bytes
                id.append(Integer.toHexString(hash[i] & 0xFF));
            }
            idHash =  id.toString();

        return idHash;

    }


}
