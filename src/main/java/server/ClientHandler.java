/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Objects;

/**
 *
 * @author Alumne
 */
public class ClientHandler implements Runnable {

    Socket socket;
    ClientRegistry registry;
    UdpBroadcaster broadcaster;

    public ClientHandler(Socket clientSocket, ClientRegistry registry, UdpBroadcaster broadcaster) {
        this.socket = clientSocket;
        this.registry = registry;
        this.broadcaster = broadcaster;
    }

    @Override
    public void run() {
        try(
            BufferedReader llegir = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter escriu = new PrintWriter(socket.getOutputStream(), true)
        ){
            String linia;
            while((linia = llegir.readLine()) != null){
                String[] data = linia.split(" ");;
                String resposta = data[0].toUpperCase();

                if(resposta.equals("UDPPORT")){
                    int port = Integer.parseInt(data[1]);
                    if(port >= 1 && port <= 65535) {
                        ClientInfo info = new ClientInfo(socket.getInetAddress(), port);
                        registry.registrarClient(info);
                        // broadcaster.enviarNotificacio("NEW_CLIENT|<"+ socket.getInetAddress() + "> s'ha connectat\n");
                    }
                }
            }

            while((linia = llegir.readLine()) != null) {
                String[] data = linia.split(" ");;
                String comandes = data[0].toUpperCase();

//                switch (comandes) {
//                    case "TIME"
//                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
