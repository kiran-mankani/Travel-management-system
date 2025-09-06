import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Scanner;
public class Emailpage {
        JFrame jFrame,jFrame2;
        JLabel jLabel,jLabel2,jLabel3,jLabel4,jLabel5,jLabel6,jLabel7,jLabel8,jLabel9;
        JMenuBar jMenuBar;
        JButton Room, CarBook, Flight, About;
        JTextField EName,EEmail,EPhone,Elast,Checkin,Checkout;
        JComboBox Choice, people;
        JButton button,Cancel;
        Scanner sc=new Scanner(System.in);
    class node{
          String data;
          node next;
        node(String data){
            this.data=data;
            this.next=null;
        }
    }
  public Emailpage (){
    jFrame = new JFrame();
    jFrame.setTitle("BOOKING As you ARE comfortable ");
    jFrame.setLayout(null);
    jFrame.setSize(1300, 700);
    jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    jFrame.setLocationRelativeTo(null);

    ImageIcon backgroundImage = new ImageIcon("C:\\Users\\ADMIN\\Desktop\\cs221082 semester 3\\DSA LAB\\project folder\\images\\room.jpg");
     JLabel backgroundLabel = new JLabel(backgroundImage);       
    backgroundLabel.setBounds(0, 0, 1300, 800);

    jFrame.setContentPane(new JPanel(null));
    jFrame.getContentPane().add(backgroundLabel);

    jMenuBar =new JMenuBar();
    jMenuBar.setSize(1300, 60);
    jMenuBar.setBackground(new Color(173, 216, 200, 150)); 
    backgroundLabel.add(jMenuBar);

    Room = new JButton("Room");
        Room.setFont(new Font("Arial", Font.BOLD, 15));
        CarBook = new JButton("CarBook");
        CarBook.setFont(new Font("Arial", Font.BOLD, 15));
        Flight = new JButton("Flight");
        Flight.setFont(new Font("Arial", Font.BOLD, 15));
        About = new JButton("About");
        About.setFont(new Font("Arial", Font.BOLD, 15));
           



    jMenuBar.add(Room);
    jMenuBar.add(CarBook);
    jMenuBar.add(Flight);
    jMenuBar.add(About); 
    
    //book plane
    JPanel bookDetailsPanel = new JPanel(null);
    bookDetailsPanel.setBounds(420, 130, 400, 360);
    bookDetailsPanel.setBackground(new Color(255, 255, 255, 150));

    jLabel2 = new JLabel("Name:");
    jLabel2.setBounds(10, 20, 200, 20); 
    jLabel2.setFont(new Font("Arial", Font.BOLD, 20));
    jLabel3 = new JLabel("Last Name:");
    jLabel3.setBounds(240, 20, 200, 20);
    jLabel3.setFont(new Font("Arial", Font.BOLD, 20));
    jLabel4 = new JLabel("Email Address:");
    jLabel4.setBounds(10, 80, 200, 20);
    jLabel4.setFont(new Font("Arial", Font.BOLD, 20));
    jLabel5 = new JLabel("Phone No:");
    jLabel5.setBounds(240, 80, 200, 20);
    jLabel5.setFont(new Font("Arial", Font.BOLD, 20));
    jLabel6 = new JLabel("Check in:");
    jLabel6.setBounds(10, 140, 200, 20);
    jLabel6.setFont(new Font("Arial", Font.BOLD, 20));
    jLabel7 = new JLabel("Ckeck out:");
    jLabel7.setBounds(240, 140, 200, 20);
    jLabel7.setFont(new Font("Arial", Font.BOLD, 20));
    jLabel8 = new JLabel("Room:");
    jLabel8.setBounds(10, 200, 200, 20);
    jLabel8.setFont(new Font("Arial", Font.BOLD, 20));
    jLabel9 = new JLabel("Guest:");
    jLabel9.setBounds(240, 200, 200, 20);
    jLabel9.setFont(new Font("Arial", Font.BOLD, 20));




    bookDetailsPanel.add(jLabel2);
    bookDetailsPanel.add(jLabel3);
    bookDetailsPanel.add(jLabel4);
    bookDetailsPanel.add(jLabel5);
    bookDetailsPanel.add(jLabel6);
    bookDetailsPanel.add(jLabel7);
    bookDetailsPanel.add(jLabel8);
    bookDetailsPanel.add(jLabel9);

    backgroundLabel.add(bookDetailsPanel);
     // end book plane

   EName=new JTextField();
   EName.setBounds(10, 40, 150, 30); 
   EName.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2, true));
   EEmail=new JTextField();
   EEmail.setBounds(10, 100, 150, 30);
   EEmail.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2, true));
   Elast = new JTextField();
   Elast.setBounds(240, 40, 150, 30);
   Elast.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2, true));
   EPhone=new JTextField();
   EPhone.setBounds(240, 100, 150, 30);
   EPhone.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2, true));
   Checkin=new JTextField();
   Checkin.setBounds(10, 160, 150, 30);
   Checkin.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2, true));
   Checkout=new JTextField();
   Checkout.setBounds(240, 160, 150, 30);
   Checkout.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2, true));


    bookDetailsPanel.add(EName);
    bookDetailsPanel.add(EEmail);
    bookDetailsPanel.add(EPhone);
    bookDetailsPanel.add(Elast);
    bookDetailsPanel.add(Checkin);
    bookDetailsPanel.add(Checkout);   

   
    String data[] ={"1","2","3","4","5"};
    Choice =new JComboBox(data);
    Choice.setBounds( 10, 220, 150, 30);
    bookDetailsPanel.add(Choice);
  
    String per[] ={"Single","Children","Women","Family ","Friends"};
    people =new JComboBox(per);
    people.setBounds(240, 220, 150, 30);
    bookDetailsPanel.add(people);

   button = new JButton(" Booking here");
   button.setBounds(140, 270, 130, 30);
   bookDetailsPanel.add(button);

  Cancel = new JButton("Cancel");
  Cancel.setBounds(140, 310, 130, 30);
   bookDetailsPanel.add(Cancel);

   
   About.addActionListener((ActionListener) new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        jFrame.setVisible(false);
        new About().jFrame.setVisible(true);
    }
});

    CarBook.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            jFrame.setVisible(false);
            new Car().jFrame.setVisible(true);
        }
    });
       Flight.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            jFrame.setVisible(false);
            new Flight().jFrame.setVisible(true);
        }
    });

    


    jFrame.setVisible(true);

  }

   




    public static void main(String[] args) {
        Emailpage e=new Emailpage();
    }






    public static void addActionListener(ActionListener actionListener) {
    }
}
