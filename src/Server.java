import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server{
    int port = 3000;
    ServerSocket server;
    Socket client;
    BufferedReader in;
    PrintWriter out;
    String str;

    public Socket listen(){
        try{
            server = new ServerSocket(port);
            System.out.println("server listening");
            client = server.accept();
            System.out.println("connessione completata");

            in = new BufferedReader(new InputStreamReader(client.getInputStream()));
            out = new PrintWriter(client.getOutputStream(), true);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return client;
    }

    public void comunica(String str){
        try{
            str = in.readLine();
            System.out.println("Stringa ricevuta: " + str);
            String response = "Ciao " + str;
            out.println(response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        Server server = new Server();
        server.listen();
        server.comunica("niciola");
    }
}
