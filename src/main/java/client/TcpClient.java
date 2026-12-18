/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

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

            Scanner teclat  = new Scanner(System.in);
            BufferedReader read = new BufferedReader(new InputStreamReader(socketTcp.getInputStream()));
            boolean continuar = true;

            while (continuar) {
                System.out.println("\n===== NETMONITOR =====");
                System.out.println("1. Consultar hora (TIME)");
                System.out.println("2. Enviar missatge (ECHO)");
                System.out.println("3. Consultar clients (COUNT)");
                System.out.println("4. Desconectar (BYE)");
                System.out.println("5. Aturar servidor (SHUTDOWN)");
                System.out.println("======================");
                System.out.print("Selecciona una opcio: ");

                int opcio;
                try {
                    opcio = Integer.parseInt(teclat.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Introdueix una opció");
                    continue;
                }
                switch (opcio) {
                    case 1:
                        envia.println("TIME");
                        break;
                    case 2:
                        System.out.print("Escriu el missatge: ");
                        String missatge = teclat.nextLine();
                        envia.println("ECHO " + missatge);
                        break;
                    case 3:
                        envia.println("COUNT");
                        break;
                    case 4:
                        envia.println("BYE");
                        continuar = false;
                        break;
                    case 5:
                        envia.println("SHUTDOWN");
                        continuar = false;
                        break;
                    default:
                        System.out.println("Opció incorrecta.");
                        continue;
                }

                if (opcio >= 1 && opcio <= 5) {
                    String resposta = read.readLine();
                    if (resposta != null) {
                        System.out.println("Servidor: " + resposta);
                    } else {
                        System.out.println("El servidor ha tancat la conexió");
                        continuar = false;
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error de conexió: " + e.getMessage());
        }
    }
}
