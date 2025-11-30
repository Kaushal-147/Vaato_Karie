import java.net.*;
import java.io.*;
import java.time.*;
import java.time.format.DateTimeFormatter;


public class Server implements Runnable{
    static int PORT;
    static  ServerSocket sc;
    static DateTimeFormatter DTF;
    static Socket client;
    static BufferedReader Client_massage_taking;
    static ZonedDateTime now;
    static PrintWriter Server_massage_sending;
    static BufferedReader keyboard;
    
    public void run()
    {
        try
        {
           
            Thread.sleep(10000);
             System.out.println("hello i am in new thread");
            while(true)
            {
                String line = Client_massage_taking.readLine();
                now = ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));
                String timestamp = now.format(DTF);
                System.out.println("Client: "+line + "                      [" + timestamp + "] \n");
            }
            
        }catch(Exception e){}
    }
    Server()
    {

    }
    public static void main(String[] args) throws Exception {
        Server s1 = new Server();
        Thread receiver = new Thread(s1);
        receiver.start();
        PORT = 8080;
        try{
            sc = new ServerSocket(PORT); 
            DTF = DateTimeFormatter.ofPattern("HH:mm:ss");
            System.out.println("server is listing on port :" + PORT);
            client = sc.accept();
            Client_massage_taking = new BufferedReader(new InputStreamReader(client.getInputStream()));
            Server_massage_sending = new PrintWriter(client.getOutputStream(),true);
            System.out.println("client is connected " + client.getRemoteSocketAddress());
            //  Server_massage_sending.println("welcome to server mr dg");
            keyboard = new BufferedReader(new InputStreamReader(System.in)) ;    
          
           }catch(Exception excv){};

        while(true)
        {
            try{
            String server_msg = keyboard.readLine();
            Server_massage_sending.println(server_msg);}
            catch(Exception Exc){};
           
        }
      
       
        
    }    
}
