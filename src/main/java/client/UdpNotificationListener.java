/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package client;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.nio.charset.StandardCharsets;

/**
 *
 * @author Alumne
 */
public class UdpNotificationListener implements Runnable {
    DatagramSocket socketUdp;
    public UdpNotificationListener(DatagramSocket socketUdp) {
        this.socketUdp = socketUdp;
    }


    @Override
    public void run() {
        // Almacenam les dades
        byte[] buffer = new byte[1024];

        while (!socketUdp.isClosed()) {
            try {
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                socketUdp.receive(packet);

                // Converteix el packet a texte
                String mensaje = new String(packet.getData(), 0, packet.getLength(), StandardCharsets.UTF_8);
                System.out.println("\n[ALERTA UDP] " + mensaje);

            } catch (IOException e){
                if (socketUdp.isClosed()) {
                    break;
                }

                System.out.println("Error al recibir notificación UDP: " + e.getMessage());            }
        }
    }
}
