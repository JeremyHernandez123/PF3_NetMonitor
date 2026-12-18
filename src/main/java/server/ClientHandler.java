/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;
import java.util.concurrent.ExecutorService;

/**
 *
 * @author Alumne
 */
public class ClientHandler implements Runnable {

    private final ServerSocket serverSocket;
    private final ExecutorService pool;
    Socket socket;
    ClientRegistry registry;
    UdpBroadcaster broadcaster;

    public ClientHandler(Socket clientSocket, ClientRegistry registry,
                         UdpBroadcaster broadcaster, ServerSocket serverSocket,
                         ExecutorService pool) {
        this.socket = clientSocket;
        this.registry = registry;
        this.broadcaster = broadcaster;
        this.serverSocket = serverSocket;
        this.pool = pool;
    }

    @Override
    public void run() {
        try(
            BufferedReader llegir = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter escriu = new PrintWriter(socket.getOutputStream(), true)
        ){
            String linia;
            boolean registrat = false;

            if((linia = llegir.readLine()) != null){
                String[] data = linia.trim().split("\\s+");
                ClientInfo info = null;
                try {

                    if(data.length == 2 && data[0].equalsIgnoreCase("UDPPORT")){
                        int port = Integer.parseInt(data[1]);

                        if(port >= 1 && port <= 65535) {

                            info = new ClientInfo(socket.getInetAddress(), port);
                            registrat = true;

                            registry.registrarClient(info);
                            broadcaster.enviarNotificacio("NEW_CLIENT|<"+ socket.getInetAddress() + "> s'ha connectat\n");
                            broadcaster.enviarNotificacio("TOTAL|Actualment hi ha <" + registry.getTotalClients() + "> clients connectats\ns");
                            boolean continua = true;

                            while(continua && (linia = llegir.readLine()) != null) {
                                data = linia.trim().split("\\s+");
                                String comandes = data[0].toUpperCase();

                                switch (comandes) {
                                    case "TIME":
                                        LocalDateTime time = LocalDateTime.now();
                                        escriu.println("Hora actual: "+ time);
                                        break;
                                    case "ECHO":
                                        escriu.println("OK");
                                        broadcaster.enviarNotificacio("MSG|" + socket.getInetAddress() + ": <OK>");
                                        break;
                                    case "COUNT":
                                        escriu.println("CLIENTS|" + registry.getTotalClients());
                                        break;
                                    case "BYE":
                                        escriu.println("BYE");
                                        continua = false;
                                        break;
                                    case "SHUTDOWN":
                                        if(socket.getInetAddress().isLoopbackAddress()){
                                            broadcaster.enviarNotificacio("SERVER_DOWN|El servidor s'apaga");
                                            try {
                                                serverSocket.close();
                                            } catch (IOException e) {
                                                System.out.println(e.getMessage());
                                            }
                                            pool.shutdown();
                                            continua = false;
                                        } else {
                                            broadcaster.enviarNotificacio("ERROR|Permís denegat");
                                        }
                                        break;


                                }
                            }
                        }
                    }
                } catch (NumberFormatException e) {
                    escriu.println("ERROR|El port ha de ser un nomre enter");
                } finally {
                    if (registrat) {
                        registry.eliminarClient(info);

                        broadcaster.enviarNotificacio("CLIENT_LEFT| " + socket.getInetAddress() + " ha desconnectat\n");
                        broadcaster.enviarNotificacio("TOTAL|Actualment hi ha " + registry.getTotalClients() + " clients connectats");
                    }

                    // Tancam el socket si esta obert
                    try {
                        if (!socket.isClosed()) {
                            socket.close();
                        }
                    } catch (IOException e) {
                        System.out.println("Error al cerrar el socket: " + e.getMessage());
                    }
                }

            } else {
                escriu.println("ERROR|Format de handshake incorrecte");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
