import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class UDPServer {
    public static void main(String[] args) {
        int port = 1234; // the location kung asa mapadulong ang message na e send ni client
        try (DatagramSocket socket = new DatagramSocket(port)) { // the ear sa server, uses try(...) kay para it automatically cole the socket if the program is finished or crashed.
            System.out.println("UDP Server is listening on port " + port);
            
            while (true) { // porpuse ani is para perme ra sya mag wait sa next message, after recieving the message it will then wait for the next message/ The infinite loop
                byte[] buffer = new byte[1024]; // for the letter of message the client can send 1 byte = 1 letter 
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length); // mura ni syag tray kung asa ibutang ang message na gi send ni client
                
                System.out.println("\nWaiting for packet.......");
               
                socket.receive(packet); // this will pause the program and does not do anything until the client send message to  port 1234 
                
                
                String receivedData = new String(packet.getData(), 0, packet.getLength()); // this is where the raw byte packet is converted to readable letter
                System.out.println("Received: " + receivedData);
                
              
                InetAddress remoteHost = packet.getAddress(); // si server hanapon ang address the sa tray kung asa sya nga computer gi send
                int remotePort = packet.getPort(); // to find the specific computer of sender or client use to reply back aron dili masaag ang reply 
                System.out.println("From: " + remoteHost + ":" + remotePort);
                
            
                String replyMessage = "Hello from UDP Server! Received: " + receivedData; // this is the custom reply that the server will send to prove that the server really recieve the message
                byte[] replyBuffer = replyMessage.getBytes(); // turning the custom reply to byte para masend sa client cuz string cannot be send through air
                DatagramPacket replyPacket = new DatagramPacket(replyBuffer, replyBuffer.length, remoteHost, remotePort); // this create new enveloped and put the custom reply server have
                socket.send(replyPacket); // the server send the respond back to client
                System.out.println("Reply sent.");
            }
            
        } catch (Exception e) { // for seeing the error and prints a report to fixit
            e.printStackTrace();
        }
    }
}
