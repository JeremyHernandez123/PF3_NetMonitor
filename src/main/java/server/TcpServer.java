/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

/**
 *
 * @author Alumne
 */
public class    TcpServer {
    public static void main(){
        int port = 5000; 

        // Limitamos a 10 clientes simultaneos para proteger memoria
        ExecutorService pool = Executors.newFixedThreadPool(10);

        // Aseguamos que el ServerSocket se cierre
        try(ServerSocket serverSocket = new ServerSocket(port)){
            System.out.println("Servidor scoltatnt al port TCP " + port);

            while(true){
                // El programa se bloquea hasta que se conecta un cliente
                Socket clientSocket = serverSocket.accept();
                System.out.println("Nou client conectat des de: " + clientSocket.getInetAddress());

                // Añadir logica para leer y enviar datos con el cliente
                pool.Ca

                // Cerramos la conexion
                clientSocket.close();
            }
        } catch(IOException e){
            System.err.println("Error al servidor: " + e.getMessage());
        }
    } 
}
