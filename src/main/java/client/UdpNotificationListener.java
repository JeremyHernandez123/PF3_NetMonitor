/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package client;

import java.net.DatagramSocket;
/**
 *
 * @author Alumne
 */
public class UdpNotificationListener implements Runnable {
    DatagramSocket socket;
    public UdpNotificationListener(DatagramSocket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {

    }
}
