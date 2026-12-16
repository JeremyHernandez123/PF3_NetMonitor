/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import java.sql.SQLClientInfoException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Alumne
 */
public class ClientRegistry {
    // Privada para que otro hilo no puedan acceder
    private List<ClientInfo> clients;

    public ClientRegistry(){
        clients = new ArrayList<>();
    }

    synchronized void registrarClient(ClientInfo info){
        clients.add(info);
    }

    synchronized void eliminarClient(ClientInfo info){
        clients.remove(info);
    }

    synchronized int getTotalClients(){
        return clients.size();
    }

    synchronized List<ClientInfo> obtenirCopiaClients(){
        ArrayList<ClientInfo> copia = new ArrayList<>(clients);
        return copia;
    }
}
