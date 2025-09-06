import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class Car {
    JFrame jFrame;
    JLabel backgroundLabel,jLabel12,jLabel13,jLabel14, jLabel2,jLabel3,jLabel4,jLabel6,jLabel7,jLabel8,jLabel10,jLabel11;
    JMenuBar jMenuBar;
    JButton Room, CarBook, Flight, About;
    ImageIcon backgroundImage, Image2, Image3, Image4;
    JTextField  pick, pickout,phone;
    JComboBox Choice, people;
    JButton button,Cancel;

    public Car() {
        jFrame = new JFrame();
        jFrame.setTitle("BOOKING As you ARE comfortable ");
        jFrame.setLayout(null);
        jFrame.setSize(1300, 700);
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jFrame.setLocationRelativeTo(null);


        // Set background image
        backgroundImage = new ImageIcon("C:\\Users\\ADMIN\\Desktop\\cs221082 semester 3\\DSA LAB\\project folder\\images\\carbo.jpg");
        backgroundLabel = new JLabel(backgroundImage);
        backgroundLabel.setBounds(0, 0, 1300, 500);

    
        JPanel contentPanel = new JPanel(null);
        contentPanel.add(backgroundLabel);
        jFrame.setContentPane(contentPanel);

        jLabel12 = new JLabel("Global Reach");
        jLabel12.setBounds(180, 5, 700, 250);
        jLabel12.setFont(new Font("Arial", Font.BOLD, 40));
        jLabel12.setForeground(Color.WHITE);          
        backgroundLabel.add(jLabel12);

        jLabel13 = new JLabel("Whether you're traveling locally or exploring a new city");
        jLabel13.setBounds(90, 50, 700, 250);
        jLabel13.setForeground(Color.WHITE); 
        jLabel13.setFont(new Font("Arial", Font.BOLD, 20));
        backgroundLabel.add(jLabel13);

        jLabel14 = new JLabel("Global Reach Service is there for you with our extensive network.");
        jLabel14.setBounds(90, 80, 700, 250);
        jLabel14.setFont(new Font("Arial", Font.BOLD, 20));
        jLabel14.setForeground(Color.WHITE); 
        backgroundLabel.add(jLabel14);





      
        Image2 = new ImageIcon("C:\\Users\\ADMIN\\Desktop\\cs221082 semester 3\\DSA LAB\\project folder\\images\\bike.jpg");
        jLabel2 = new JLabel(Image2);
        
        jLabel2.setBounds(0, 490, 290, 180);
        jFrame.add(jLabel2);

        Image3 = new ImageIcon("C:\\Users\\ADMIN\\Desktop\\cs221082 semester 3\\DSA LAB\\project folder\\images\\taxis.jpg");
        jLabel3 = new JLabel(Image3);
        jLabel3.setBounds(218, 490, 440, 180);
        jFrame.add(jLabel3);
        Image3 = new ImageIcon("C:\\Users\\ADMIN\\Desktop\\cs221082 semester 3\\DSA LAB\\project folder\\images\\reksahaw.jpg");
        jLabel3 = new JLabel(Image3);
        jLabel3.setBounds(592, 490, 390, 180);
        jFrame.add(jLabel3);

        Image4 = new ImageIcon("C:\\Users\\ADMIN\\Desktop\\cs221082 semester 3\\DSA LAB\\project folder\\images\\car2.jpg");
        jLabel4 = new JLabel(Image4);
        jLabel4.setBounds(903, 490, 460, 180);
        jFrame.add(jLabel4);


       

        jMenuBar = new JMenuBar();
        jMenuBar.setSize(1300, 60);
        jMenuBar.setBackground(new Color(173, 216, 200, 150));
        backgroundLabel.add(jMenuBar);

        Room = new JButton("Room");
        Room.setFont(new Font("Arial", Font.BOLD, 15));
        CarBook = new JButton("CarBook");
        CarBook.setFont(new Font("Arial", Font.BOLD, 15));
        CarBook.setBounds(10, 0, 100, 100);
        Flight = new JButton("Flight");
        Flight.setFont(new Font("Arial", Font.BOLD, 15));
        About = new JButton("About");
        About.setFont(new Font("Arial", Font.BOLD, 15));

        jMenuBar.add(Room);
        jMenuBar.add(CarBook);
        jMenuBar.add(Flight);
        jMenuBar.add(About);

        JPanel bookDetailsPanel = new JPanel(null);
        bookDetailsPanel.setBounds(850, 100, 400, 370);
        bookDetailsPanel.setBackground(new Color(255, 255, 255, 150));
    
        jLabel4 = new JLabel("Add Your information:");
        jLabel4.setBounds(100, 20, 240, 20); 
        jLabel4.setFont(new Font("Arial", Font.BOLD, 20));
        jLabel6 = new JLabel("Drop off:");
        jLabel6.setBounds(10, 60, 200, 20); 
        jLabel6.setFont(new Font("Arial", Font.BOLD, 20));
        jLabel8 = new JLabel("Pick Up :");
        jLabel8.setBounds(10, 120, 200, 20);
        jLabel8.setFont(new Font("Arial", Font.BOLD, 20));
        jLabel10 = new JLabel("Phone No:");
        jLabel10.setBounds(10, 180, 200, 20);
        jLabel10.setFont(new Font("Arial", Font.BOLD, 20));
        jLabel7 = new JLabel("Ride:");
        jLabel7.setBounds(10, 245, 200, 20);
        jLabel7.setFont(new Font("Arial", Font.BOLD, 20));
    
    // setBorder(BorderFactory.createLineBorder(Color.BLACK, 2, true));
    
    
    
        bookDetailsPanel.add(jLabel4);
        bookDetailsPanel.add(jLabel6);
        bookDetailsPanel.add(jLabel8);
        bookDetailsPanel.add(jLabel7);
        bookDetailsPanel.add(jLabel10);
    
        backgroundLabel.add(bookDetailsPanel);
         // end book plane
    
     
          pick=new JTextField();
          pick.setBounds(10, 80, 300, 30);
          pick.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2, true));
          pickout=new JTextField();
          pickout.setBounds(10, 140, 300, 30);
          pickout.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2, true));
          phone =new JTextField();
          phone.setBounds(10, 200, 300, 30);
          phone.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2, true));

        bookDetailsPanel.add( pick);;
        bookDetailsPanel.add(pickout);
        bookDetailsPanel.add(phone);   
       
    String per[] ={"Bike","Car","reksahaw","Economy car "};
    people =new JComboBox(per);
    people.setBounds(10, 265, 300, 30);
    bookDetailsPanel.add(people);
       
   button = new JButton(" Booking here");
   button.setBounds(30, 310, 130, 30);
   bookDetailsPanel.add(button);

  Cancel = new JButton("Cancel");
  Cancel.setBounds(240, 310, 130, 30);
   bookDetailsPanel.add(Cancel);


   About.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                jFrame.setVisible(false);
                new About().jFrame.setVisible(true);
            }
        });

        Flight.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                jFrame.setVisible(false);
                new Flight().jFrame.setVisible(true);
            }
        });
        
     
        Room.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                jFrame.setVisible(false);
               new Emailpage().jFrame.setVisible(true);
            }
        });

        jFrame.setVisible(true);
        
    }

    public static void main(String[] args) {
        new Car();
    }
}
