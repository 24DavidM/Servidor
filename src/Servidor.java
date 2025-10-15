import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;

public class Servidor {

    public static void main(String[] args){
        int puerto = 666;

        try{
            DatagramSocket socket = new DatagramSocket(puerto);
            System.out.println("Esperando Conexión ...");

            while (true) {
                // Arreglo de bytes para recibir datos
                byte[] bufferEntrada = new byte[1024];

                // Crear datagrama para recibir datos
                DatagramPacket datagramaEntrada = new DatagramPacket(bufferEntrada, bufferEntrada.length);

                // Esperando recibir el mensaje del cliente
                socket.receive(datagramaEntrada);

                // Creamos un hilo por cada cliente
                HiloCliente hilo = new HiloCliente(socket, datagramaEntrada);
                hilo.start();
                System.out.println("Servidor Iniciado");
            }
        }catch(Exception e){
            e.printStackTrace();
            System.out.println("Error al iniciar el servidor" + e);
        }
    }



}
