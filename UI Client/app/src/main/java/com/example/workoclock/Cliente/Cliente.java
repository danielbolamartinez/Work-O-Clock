package com.example.workoclock.Cliente;

import com.example.workoclock.Empleado.Empleado;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ConnectException;
import java.net.Socket;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Cliente implements Runnable {


    private Empleado emple = null;
    private String clave, horaFichaje;
    private final String DIRECCION_SERVIDOR = "10.96.176.189";
    private int puerto = 5000;

    public Cliente(Empleado emple, String clave, String horaFichaje) {
        this.emple = emple;
        this.clave = clave;
        this.horaFichaje = horaFichaje;
    }

    @Override
    public void run() {
        Socket s = null;
        DataInputStream dis = null;
        DataOutputStream dos = null;


        try {
            //Iniciamos el Socket
            s = new Socket(DIRECCION_SERVIDOR, puerto);//Iniciamos el socket

            //Iniciamos el stream de entrada de datos.
            dis = new DataInputStream(s.getInputStream());
            //Iniciamos el stream de salida de datos.
            dos = new DataOutputStream(s.getOutputStream());

            //1. Mandamos la clave al servidor para que la valide.
            dos.writeUTF("Fichaje");//mandamos la palabra clave, para que sepa que tiene que hacer el servidor
            dos.writeUTF(clave);// Y mandamos también la clave para que la valide.
            dos.writeUTF(horaFichaje);//Y mandamos también la hora del fichaje.

            //Recibimos si existe o no el empleado
            emple.setValidarClave(dis.readBoolean());

            if (emple.getValidarClave()) {//Si el empleado existe
                //Recibimos el nombre del empleado
                String nombreApellidos = dis.readUTF();

                //Recibimos en cual de las tres situaciones está
                int situaciones = dis.readInt();

                switch (situaciones){
                    case 1://Primera vez que llega
                        //La hora de llegada es la del fichaje
                        emple.setHoraLlegada(convertirHora(horaFichaje));
                        //Le decimos hola y el nombre
                        emple.setNombreApellidos("Hola, " + nombreApellidos);
                        break;
                    case 2://Se va
                        //Le decimos adios y el nombre
                        emple.setNombreApellidos("Adiós, " + nombreApellidos + "\n");
                        // Recibimos la hora de llegada
                        emple.setHoraLlegada(dis.readUTF());
                        //La hora de salida es la del fichaje
                        emple.setHoraSalida(convertirHora(horaFichaje));
                        break;
                    case 3://Ya se ha ido
                        //Le avisamos que ya había estado
                        emple.setNombreApellidos(nombreApellidos + "\nTus fichajes de hoy han sido:\n");
                        //Recibimos la hora de llegada
                        emple.setHoraLlegada(dis.readUTF());
                        //Recibimos la hora de salida
                        emple.setHoraSalida(dis.readUTF());
                        break;
                }
                //Recibimos las horas extra del empleado
                emple.setHorasExtra(dis.readInt());
            }


            //Aquí empieza la gestión de errores
        } catch (ConnectException ex) {
            System.err.println("Cliente: No se conecta ningun servidor iniciado en la direccion: "
                    + DIRECCION_SERVIDOR + " en el puerto: " + puerto + ".");
        } catch (IOException e) {
            System.err.println("Cliente: Error de entrada salida inesperado");
            Logger.getLogger(Cliente.class.getName()).log(Level.SEVERE, null, e);
        } finally {
            if (s != null) {
                try {
                    s.close();
                } catch (IOException e) {
                    System.err.println("Cliente: Error de entrada-salida al cerrar la conexion con el socket.");
                    Logger.getLogger(Cliente.class.getName()).log(Level.SEVERE, null, e);
                }
            }
            if (dis != null) {
                try {
                    dis.close();
                } catch (IOException e) {
                    System.err.println("Cliente: Error de entrada-salida al cerrar la conexion con el objeto DataInputStream.");
                    Logger.getLogger(Cliente.class.getName()).log(Level.SEVERE, null, e);
                }
            }
            if (dos != null) {
                try {
                    dos.close();
                } catch (IOException e) {
                    System.err.println("Cliente: Error de salida al cerrar la conexion con el objeto DataInputStream.");
                    Logger.getLogger(Cliente.class.getName()).log(Level.SEVERE, null, e);
                }
            }
        }
    }

    private String convertirHora(String hora) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSSSS");
        LocalDateTime localDateTime = LocalDateTime.parse(hora, formatter);
        return String.format("%02d:%02d", localDateTime.getHour(), localDateTime.getMinute());
    }

}
