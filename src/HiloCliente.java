import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

public class HiloCliente extends Thread {

    private DatagramSocket socket;
    private DatagramPacket datagrama;

    // Constructor
    public HiloCliente (DatagramSocket socket, DatagramPacket datagrama){
        this.socket = socket;
        this.datagrama = datagrama;
    }

    @Override
    public void run(){
        Scanner entrada = new Scanner(System.in);
//Extraer informacion del datagrama recibido

        String mensaje = new String(datagrama.getData(),0,datagrama.getLength());
        System.out.println("Mensaje recibido: "+ mensaje);

// Obtener direccion ip del cliente
        InetAddress ipCliente = datagrama.getAddress();
        int puertoCliente = datagrama.getPort();

// Mensaje de respuesta
        System.out.print("Ingrese su respuesta al cliente: ");
        String respuesta = entrada.nextLine();
        byte[] bufferSalida = respuesta.getBytes();

//Crear datagrama para enviar la respuesta
        DatagramPacket datagramaResponse = new DatagramPacket(bufferSalida, bufferSalida.length, ipCliente, puertoCliente);

//Enviar datagrama
        try {
            socket.send(datagramaResponse);
        } catch (Exception e) {
// TODO: handle exception
            e.printStackTrace();
        }
    }

}