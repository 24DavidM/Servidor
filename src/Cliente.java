import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;


public class Cliente {
    public static void main(String[] args) {
        int puertoServidor = 5000;

        // Crear el puerto socket
        try {
            // Ip del servidor
            InetAddress ipServidor = InetAddress.getByName("172.31.115.151");

            // Inicializamos un socket
            DatagramSocket socket = new DatagramSocket();

            // ----- ----- Enviar el mensaje ----- --------

            // Mensaje de respuesta
            Scanner entrada = new Scanner(System.in);
            String respuesta = "";

            while(true){
                System.out.print("Escribir mensaje al servidor (salir = cerrar conexión): ");
                respuesta = entrada.nextLine();

                //Salir del socket
                if(respuesta.equals("salir")){
                    socket.close();
                    break;
                }
                
                byte[] bufferSalida =  respuesta.getBytes();

                // Crear datagrama para enviar mensaje
                DatagramPacket datagramSalida = new DatagramPacket(bufferSalida, bufferSalida.length, ipServidor, puertoServidor);

                socket.send(datagramSalida);

                // ----- ----- Recibir el mensaje ----- --------

                //Arreglo de bytes para recibir datos
                byte[] bufferEntrada = new byte[1024];

                //Crear datagrama para recibir datos
                DatagramPacket datagramaEntrada = new DatagramPacket(bufferEntrada, bufferEntrada.length);

                // Esperando recibir  el mensaje del cliente
                socket.receive(datagramaEntrada);

                // Extrer información del datagrama recibido
                String mensaje = new String(datagramaEntrada.getData(),0, datagramaEntrada.getLength());
                System.out.println("Mensaje recibido: " + mensaje);

            }
            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
