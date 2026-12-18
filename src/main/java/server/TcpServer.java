/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 *
 * @author Alumne
 */
public class TcpServer {
    public static void main(String[] args) throws SocketException {
        int port = 5000; 

        // Si hay hilo disponible lo usa sino crea otro
        ExecutorService pool = Executors.newCachedThreadPool();

        ClientRegistry registry = new ClientRegistry();
        UdpBroadcaster broadcaster = new UdpBroadcaster(registry);


        // Aseguamos que el ServerSocket se cierre
        try(ServerSocket serverSocket = new ServerSocket(port)){
            System.out.println("Servidor scoltatnt al port TCP " + port);

            while(true){
                // El programa se bloquea hasta que se conecta un cliente
                Socket clientSocket = serverSocket.accept();
                System.out.println("Nou client conectat des de: " + clientSocket.getInetAddress());

                // Añadir logica para leer y enviar datos con el cliente
                pool.execute(new ClientHandler(clientSocket, registry, broadcaster, serverSocket, pool));
            }
        } catch(IOException e){
            System.err.println("Error al servidor: " + e.getMessage());
        } finally {
            pool.shutdown();
        }
    } 
}
