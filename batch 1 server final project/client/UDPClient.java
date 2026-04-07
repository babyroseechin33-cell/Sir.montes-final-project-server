import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import java.util.Scanner;

public class UDPClient {
    public static void main(String[] args) {
        String host = "localhost"; // since the server is on the same device it tells that the server is on the same machine
        int port = 1234; // the specific door that the server will listen on, they should have the same number 
        
        try (DatagramSocket socket = new DatagramSocket(); // this the code for sending the data out into the network
             Scanner scanner = new Scanner(System.in)) { // this is for typing, it able the user to type in console
         // the try(....) is for auto close. it ensure when you quit the program soclet and scanner are cleaned up and properly closed 
                
            socket.setSoTimeout(3000); // to fix the forever waiting if server doesnt send a reply because it is not running/ if 5mins passed and no response to server it will ask to enter message again


            while (true) { // to keep the program running so we can send many messages as much as we want
                System.out.print("\nEnter message (or type 'exit' to quit): ");
                String message = scanner.nextLine();
                
                if ("exit".equalsIgnoreCase(message)) { // thr emergency exit where if we type exit the program automatically exit
                    break;
                }
                
                byte[] buffer = message.getBytes(); // converting letters to bytes 
                InetAddress address = InetAddress.getByName(host); // converting the text name local host into digital address
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length, address, port); // the enveloped of data where the address on the front and define the size
                
         
                socket.send(packet); // sending the envelopes toward the server
                System.out.println("Message sent to " + host + ":" + port);
                System.out.println("waiting 3 second for server to reply");
                
        try{
                byte[] replyBuffer = new byte[1024]; // mao ning letter the client can send to server 1 byte = 1 letter so 1024 byte = 1024 letter
                DatagramPacket replyPacket = new DatagramPacket(replyBuffer, replyBuffer.length);

                socket.receive(replyPacket); //the client pause here forever and wait for the server to reply before proceeding
                
                String replyMessage = new String(replyPacket.getData(), 0, replyPacket.getLength()); // this is for converting the bytes nga naa sa packet into letter so we can read it
                System.out.println("Reply from server: " + replyMessage);

                } catch (SocketTimeoutException e) {
                    // This is "debugging" the network connection
                   System.out.println("DEBUG ERROR: Server timed out. No response received.");
                   break;
                }
            }
            
        } catch (Exception e) { //If your internet dies, the port is blocked, or the server crashes, this "catches" the error and prints a report (the stack trace) so you can see what went wrong instead of the program just disappearing.
            e.printStackTrace();
        }
    }
}
