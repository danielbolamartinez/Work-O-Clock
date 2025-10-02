/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package work_oclock.server;

import OperacionesServidor.HiloServer;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;

/*
- Crear el serverSocket
-Crear hilos para recibir
-Crear hilos para emitir


 */
/**
 *
 * @author Daniel
 */
public class Server {

    public static void main(String[] args) {
        

        //new ServerGUI().setVisible(true);//Iniciamos la interfaz de usuario para el servidor

        ServerSocket ss = null;// Se crea un socket servidor
        try {
            ss = new ServerSocket(5000);
            System.err.println("ServerSocket creado");
            while (true) {
                Socket s = ss.accept();
                System.err.println("Socket creado");

                Thread receptorServer = new Thread(new HiloServer(s));
                receptorServer.start();
                
                

            }
        } catch (IOException ex) {
            System.err.println("El servidor se ha cerrado");
            Logger.getLogger(Server.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

}
