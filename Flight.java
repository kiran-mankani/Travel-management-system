import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Flight {
    JFrame jFrame;
    JMenuBar jMenuBar;
    JButton Room, CarBook, Flight, About,button,Cancel;
    JComboBox Choice, people,Choice1,Choice2 ,Choice3;
    JTextArea fromText,toText;
    JLabel jLabel,jLabel2,jLabel3,jLabel4,jLabel5,jLabel6,jLabel7;
    public Flight() {
        jFrame = new JFrame();
        jFrame.setTitle("BOOKING As you ARE comfortable ");
        jFrame.setLayout(null);
        jFrame.setSize(1300, 900);
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jFrame.setLocationRelativeTo(null);


        ImageIcon backgroundImage = new ImageIcon("C:\\Users\\ADMIN\\Desktop\\cs221082 semester 3\\DSA LAB\\project folder\\images\\flights.png");
        JLabel backgroundLabel = new JLabel(backgroundImage);
        backgroundLabel.setBounds(0, 0, 1300, 900);

        jFrame.setContentPane(backgroundLabel); 

        jMenuBar = new JMenuBar();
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


        jLabel = new JLabel("Where do you want to go?");
        jLabel.setBounds(50, 250, 400, 70);
        jLabel.setForeground(Color.WHITE);
        jLabel.setFont(new Font("Arial", Font.BOLD, 30));
        backgroundLabel.add(jLabel);

        jLabel2 = new JLabel("Soar in style, where every journey is an adventure and the sky's the only limit!");
        jLabel2.setBounds(50, 270, 580, 70);
        jLabel2.setFont(new Font("Arial", Font.BOLD, 15));
        jLabel2.setForeground(Color.WHITE);
        backgroundLabel.add(jLabel2);

    

        jLabel3 = new JLabel("your Location");
        jLabel3.setBounds(35, 395, 200, 40);
        jLabel3.setFont(new Font("Arial", Font.BOLD, 15));
        backgroundLabel.add(jLabel3);

        jLabel4 = new JLabel("your Destination");
        jLabel4.setBounds(285, 395, 200, 40);
        jLabel4.setFont(new Font("Arial", Font.BOLD, 15));
        backgroundLabel.add(jLabel4);

        jLabel5 = new JLabel("Ticket");
        jLabel5.setBounds(535,  395, 200, 40);
        jLabel5.setFont(new Font("Arial", Font.BOLD, 15));
        backgroundLabel.add(jLabel5);

        jLabel6 = new JLabel("Age");
        jLabel6.setBounds(785, 395, 200, 40);
        jLabel6.setFont(new Font("Arial", Font.BOLD, 15));
        backgroundLabel.add(jLabel6);

        jLabel7 = new JLabel("Seat");
        jLabel7.setBounds(1027, 395, 200, 40);
        jLabel7.setFont(new Font("Arial", Font.BOLD, 15));
        backgroundLabel.add(jLabel7);

        
    
    String[] Options = { "One way", "Return", "Multi city" };
    Choice =new JComboBox(Options);
    Choice.setBounds( 535, 430, 230, 40);
    backgroundLabel.add(Choice);
     
    
    String[] adultOptions = { "1 Adults", "Adults 18" + "Students over 18", "Youths 12-17", "children 2-11" };
    Choice1 =new JComboBox(adultOptions);
    Choice1.setBounds( 785, 430, 230, 40);
    backgroundLabel.add(Choice1);

    String[] economyOptions = { "Economy", "Premium economy", "Business", "First", " Multiple" };
    Choice2 = new JComboBox(economyOptions);
    Choice2.setBounds(1027, 430, 230, 40);
    backgroundLabel.add(Choice2);

    fromText = new JTextArea("From?");
    fromText.setBounds(35, 430, 230, 40);
    fromText.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2, true));
    backgroundLabel.add(fromText);

    toText = new JTextArea("To?");
    toText.setBounds(285, 430, 230, 40);
    toText.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2, true));
    backgroundLabel.add(toText);

   button = new JButton(" Booking here");
   button.setBounds(433, 540, 180, 30);
   backgroundLabel.add(button);

  Cancel = new JButton("Cancel");
  Cancel.setBounds(685, 540, 180, 30);
  backgroundLabel.add(Cancel);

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
       Room.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            jFrame.setVisible(false);
            new Emailpage().jFrame.setVisible(true);
        }
    });

    jFrame.setVisible(true);

    }

    public static void main(String[] args) {
        new Flight();
    }
}
