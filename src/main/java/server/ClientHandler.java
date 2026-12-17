/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import java.net.Socket;

/**
 *
 * @author Alumne
 */
public class ClientHandler implements Runnable {

    Socket socket;
    ClientRegistry registry;
    UdpBroadcaster broadcaster;
    ClientInfo clientInfo = new ClientInfo();

    public ClientHandler(Socket clientSocket, ClientRegistry registry, UdpBroadcaster broadcaster) {
        this.socket = clientSocket;
        this.registry = registry;
        this.broadcaster = broadcaster;
    }

    @Override
    public void run() {

    }
}
