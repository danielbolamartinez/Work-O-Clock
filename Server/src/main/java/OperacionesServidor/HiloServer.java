/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package OperacionesServidor;

import BaseDatos.OperacionesEmpleados;
import BaseDatos.OperacionesFichajes;
import entities.Empleado;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;



/**
 *
 * @author Daniel
 */
public class HiloServer implements Runnable {

    
    private DataInputStream dis;
    private DataOutputStream dos;
    private Empleado emple;
    OperacionesEmpleados oe;
    OperacionesFichajes of;

    private final Socket s;

    public HiloServer(Socket s) {
        this.s = s;
        
    }
    
    //Métodos
    
    

    @Override
    public void run() {
        try {
                        
            oe = new OperacionesEmpleados();
            of = new OperacionesFichajes();
            //Abrimos el buffer para recibir mensajes.
            dis = new DataInputStream(s.getInputStream());
            //Abrimos stream para emitir mensajes.
            dos = new DataOutputStream(s.getOutputStream());

            String palabraClave = dis.readUTF();
            System.err.println("Recibida la palabra clave: " + palabraClave);

            if (palabraClave.equals("Fichaje")) {
                String clave = dis.readUTF();//Recibimos la clave de usuario
                String horaFichaje = dis.readUTF();//Recibimos la hora y fecha del horaFichaje.
                System.err.println("Clave recibida y el fichaje es: " + horaFichaje);

                //Obtenemos el empleado que tiene dicha clave//Cogemos al empleado que tiene dicha clave
                emple = oe.busquedasEmpleados("Clave", clave);

                if (emple.getIdEmpleado() != null) {
                    System.err.println("Existe empleado");                 
                    
                    //Enviamos los datos 
                    //Enviamos true para avisar de que si hay empleado 
                    dos.writeBoolean(true);            
                    //Enviamos el nombre y apellidos del empleado
                    dos.writeUTF(emple.getNombreApellidos());
                    
                    //Si hay un id de empleado se dan tres situaciones
                    int situacion = of.crearFichaje(emple, horaFichaje);
                    
                    //Madamos la situacion
                    dos.writeInt(situacion);                    
                    System.err.println("Situación: " + situacion);
                    switch (situacion){
                        case 1://Primera vez que llega 
                            //Actualizamos los datos del empleado 
                            System.err.println(situacion + ": Se actualiza el empleado");
                            oe.actualizarEmpleado(emple);                           
                            break;
                        case 2://Se va
                            System.err.println(situacion + ": Se actualiza el empleado y se manda el fichaje de llegada");
                            //Mandamos la hora de llegada del empleado
                            dos.writeUTF(of.obtenerUltimoFichajeEmpleadoPorTipo(emple.getIdEmpleado(), "entrada").getHoraFichaje());                            
                            //Actualizamos los datos del empleado
                            oe.actualizarEmpleado(emple);                            
                            break;
                        case 3://Ya se ha ido
                            System.err.println(situacion + ": Se manda entrada y salida");
                            //Mandamos la hora de llegada del empleado
                            dos.writeUTF(of.obtenerUltimoFichajeEmpleadoPorTipo(emple.getIdEmpleado(), "entrada").getHoraFichaje());
                            //Y la de salida
                            dos.writeUTF(of.obtenerUltimoFichajeEmpleadoPorTipo(emple.getIdEmpleado(),"salida").getHoraFichaje());
                            break;                            
                    }
                    //Mandamos las horas extra
                    dos.writeInt(emple.getHorasExtra());
                } else if(emple.getIdEmpleado() == null){
                    System.err.println("No existe empleado");
                    dos.writeBoolean(false);
                }

            } else if (palabraClave == "Datos") {

            }
            

            s.close();
            dis.close();
            dos.close();
            
        } catch (IOException ex) {
            System.err.println("Error de entrada-salida en el servidor");
            Logger.getLogger(HiloServer.class.getName()).log(Level.SEVERE, null, ex);
        }finally {
            if (s != null) {
                try {
                    s.close();
                } catch (IOException e) {
                    System.err.println("Cliente: Error de entrada-salida al cerrar la conexion con el socket.");
                    Logger.getLogger(HiloServer.class.getName()).log(Level.SEVERE, null, e);
                }
            }
            if (dis != null) {
                try {
                    dis.close();
                } catch (IOException e) {
                    System.err.println("Cliente: Error de entrada-salida al cerrar la conexion con el objeto DataInputStream.");
                    Logger.getLogger(HiloServer.class.getName()).log(Level.SEVERE, null, e);
                }
            }
            if (dos != null) {
                try {
                    dos.close();
                } catch (IOException e) {
                    System.err.println("Cliente: Error de salida al cerrar la conexion con el objeto DataInputStream.");
                    Logger.getLogger(HiloServer.class.getName()).log(Level.SEVERE, null, e);
                }
            }
        }
    }

}
