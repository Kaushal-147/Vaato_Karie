import java.net.*;
import java.io.*;
import java.util.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Date;
import java.text.SimpleDateFormat;


public class client_messenger extends Frame implements ActionListener , Runnable , KeyListener{
    Label label1 ;
    boolean input_take = true;
    TextField tf ;
    TextArea ta ;
    Button b1;
    Socket s1;
    Button b2;
    BufferedReader Input_taking_Stream;
    PrintWriter Output_giving_stream;
    BufferedReader keyboard;
    SimpleDateFormat sdf ;
    public void run() 
    {
        while(input_take)
        {
            try
            {
            String reply = Input_taking_Stream.readLine();
            Date now = new Date();
            String timestamp = sdf.format(now);
            ta.append( "Server : " + reply+ "                      ["+timestamp+"] \n");}
            catch(Exception exc){}
        }

    }
    client_messenger() throws Exception
    {
        //frame attributes 
        super("Vaato Karie");
        setSize(520,1920);
        setVisible(true);

        //adding time
        sdf = new SimpleDateFormat("hh:mm:ss a"); 

        //server connection
        s1 = new Socket("localhost",8080);
        Input_taking_Stream = new BufferedReader(new InputStreamReader(s1.getInputStream()));
        Output_giving_stream = new PrintWriter(s1.getOutputStream(),true);
        keyboard = new BufferedReader(new InputStreamReader(System.in));
        //System.out.println("conncected to server");
        
        //adding all componenet to frame
        Font customFont = new Font("Arial", Font.PLAIN, 20); 
        label1 = new Label("Connected to server " );
        ta = new TextArea();
        ta.setEditable(false);
        tf = new TextField(1);
        b1 = new Button("SEND");
        b2 = new Button("Disconnect");
        tf.setFont(customFont);
        ta.setFont(customFont);
        label1.setFont(customFont);
        
        // setting layout related 
        setLayout(new GridBagLayout());
        GridBagConstraints constrain = new GridBagConstraints();

        // label showing server name
        constrain.gridx = 0;
        constrain.gridx = 0; 
        add(label1);

        //text area ,where messeges are shown
        constrain.gridx = 0;
        constrain.gridy = 1;
        constrain.ipadx = 0;
        constrain.ipady = 100;
        constrain.gridwidth = 3;
        constrain.fill  = GridBagConstraints.HORIZONTAL;
        add(ta, constrain);


        //text field , where messeges are written
        constrain.insets = new Insets(0, 0, 10, 0);
        constrain.fill  = GridBagConstraints.HORIZONTAL;
        constrain.gridwidth = 1;
        constrain.gridx = 0;
        constrain.gridy = 2;
        constrain.weightx = 6.0;
        constrain.ipadx = 0;
        constrain.ipady = 20;
        add(tf,constrain);
        
        
        //Send button 
        //constrain.gridwidth = 1;
        constrain.gridy = 2;
        constrain.gridx = 1;
        constrain.ipadx = 0;
        constrain.ipady = 20;
        constrain.weightx = 1.0;
        add(b1,constrain);
        b1.addActionListener(this);

        // disconnect button
        constrain.gridy = 2;
        constrain.gridx = 2;
        constrain.ipadx = 0;
        constrain.ipady = 20;
        constrain.weightx = 1.0;
        add(b2,constrain);
        b2.addActionListener(this);


        //repaint
        repaint();
        

        // to send messege with enter key
     
      
        tf.addActionListener(this);

        //window closing 
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we)
            {
                System.out.println("window is closing...");
                dispose();
                try{
                s1.close();
                }catch(IOException io){}
                System.exit(0);

            }
        });


    }
    public void actionPerformed(ActionEvent e) 
    {
        if(e.getSource() == b1 || e.getSource() == tf)
        {
                try{
                String msg = tf.getText();
                Output_giving_stream.println(msg);
                tf.setText(null);
                ta.append( "YOU : " + msg + "\n");
            

                
                }
                catch(Exception exc){}
                finally
                {

                }
        }
        else if(e.getSource() == b2)
        {
            try{
                input_take = false;
            s1.close();}catch(Exception evvvv){
                System.out.println(evvvv.getMessage()); 
            }
        }
    }
    public void keyPressed(KeyEvent e)
    {
           
    }
    public void keyReleased(KeyEvent e)
    {

    }
    public void keyTyped(KeyEvent e)
    {
         if(e.getKeyCode() == KeyEvent.VK_ENTER)
            {
                 try{
                    String msg = tf.getText();
                    Output_giving_stream.println(msg);
                    tf.setText(null);
                    ta.append( "YOU : " + msg + "\n");}
                catch(Exception exc){}
                finally
                {

                }
            }
    }
    
   
    

    public static void main(String[] args) throws Exception {
        
        client_messenger cm = new client_messenger();
        Thread t1 = new Thread(cm);
        t1.start();
        
        
    }
}
