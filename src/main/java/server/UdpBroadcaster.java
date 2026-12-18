/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;
import java.nio.charset.StandardCharsets;

/**
 *
 * @author Alumne
 */
public class UdpBroadcaster {
    private DatagramSocket socketUp;
    private ClientRegistry registry;

    public UdpBroadcaster(ClientRegistry registry) throws SocketException {
        this.registry = registry;
        this.socketUp = new DatagramSocket(6000);

    }

    public synchronized void enviarNotificacions(String mensaje){
        byte [] bytes = mensaje.getBytes(StandardCharsets.UTF_8);
        try {
            for (ClientInfo info : registry.obtenirCopiaClients()) {
                DatagramPacket paquet = new DatagramPacket(
                        bytes,
                        bytes.length,
                        info.getIp(),
                        info.getPort()
                );
                socketUp.send(paquet);
            }
        } catch (IOException e){
            System.out.println(e.getMessage());
        }

    }
}
