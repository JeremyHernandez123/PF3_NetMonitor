/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package client;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

/**
 *
 * @author Alumne
 */
public class TcpClient {
    public static void main(String[] args) {
        try {
            // Crear conexión TCP
            Socket socketTcp = new Socket("127.0.0.1", 5000);

            // Crear conexión UDP a un port
            DatagramSocket socketUdp = new DatagramSocket();

            // Obtenir el port UDP
            int portUdp = socketUdp.getLocalPort();

            // Preparar i enviar el handshake por TCP
            String comanda = "UDPPORT " + portUdp;

            PrintWriter envia = new PrintWriter(socketTcp.getOutputStream(), true);
            envia.println(comanda);

            // Arrancar el listener UDP en un fill independient
            UdpNotificationListener listener = new UdpNotificationListener(socketUdp);

            Thread fillUDP = new Thread(listener);
            fillUDP.start();

            // Menú interactu.
            


        } catch (IOException e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }
    }
}
