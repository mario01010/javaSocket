import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;

public class Client {
    String ip = "localhost";
    int port = 3000;
    Socket client;
    BufferedReader t;
    PrintWriter out;
    BufferedReader in;
    InetAddress inet;

    public Socket connection(){
        System.out.println("Connecting to " + ip + ":" + port);
        try{
            client = new Socket(ip, port);
            inet = client.getInetAddress();
            t = new BufferedReader(new InputStreamReader(System.in));

            out = new PrintWriter(client.getOutputStream(), true);
            in = new BufferedReader(new InputStreamReader(client.getInputStream()));
        } catch(Exception e){
            e.printStackTrace();
        }
        return client;
    }

    public void comunica(){
        try{
            System.out.println("inserisci il messaggio da inviare");
            String testo = t.readLine();

            out.println(testo);
            String respose = in.readLine();
            System.out.println("resposta da inviare: " + respose);
            client.close();
        } catch(Exception e){
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        Client client = new Client();
        client.connection();
        client.comunica();
    }
}
