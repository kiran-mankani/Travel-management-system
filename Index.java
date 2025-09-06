import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class Index {
    JFrame jFrame;
    JLabel jLabel, jLabel2,welcome,welcoe,jLabel3,jLabel4,jLabel5;
    JMenuBar jMenuBar;
    JButton Room, CarBook, Flight, About;
    public Index() {
        jFrame = new JFrame();
        jFrame.setTitle("BOOKING As you ARE comfortable ");
        jFrame.setLayout(null);
        jFrame.setSize(1300, 650); 
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jFrame.setLocationRelativeTo(null);

        ImageIcon backgroundImage = new ImageIcon("C:\\Users\\ADMIN\\Desktop\\cs221082 semester 3\\DSA LAB\\project folder\\images\\indexpage.jpg");

        JLabel backgroundLabel = new JLabel(backgroundImage);
        backgroundLabel.setBounds(0, 0, 1300, 650);

        jFrame.setContentPane(new JPanel(null));
        jFrame.getContentPane().add(backgroundLabel);

        jLabel = new JLabel("Elysian Oasis ");
        jLabel.setBounds(90, 130, 700, 250);
        jLabel.setFont(new Font("Arial", Font.BOLD, 50));
        backgroundLabel.add(jLabel);

        jLabel2 = new JLabel("Where Serenity Meets Luxury Find and book unique accommodations");
        jLabel2.setBounds(90, 180, 700, 250);
        jLabel2.setFont(new Font("Arial", Font.BOLD, 20));
        backgroundLabel.add(jLabel2);

        // JMenuBar
        jMenuBar = new JMenuBar();
        jMenuBar.setSize(1300, 70);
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

       welcome=new JLabel("WELCOME TO");
       welcome.setBounds(430, 40, 700, 250);
       welcome.setFont(new Font("Arial", Font.BOLD, 55));
       backgroundLabel.add(welcome);



       welcoe=new JLabel("Indulge in refined luxury at [Your Hotel Name], where every detail is a brushstroke ");
       welcoe.setBounds(90, 220, 600, 250);
       welcoe.setFont(new Font("Arial", Font.BOLD, 15));
       backgroundLabel.add(welcoe);


      jLabel3 =new JLabel("brushstroke of opulence. Immerse yourself in a world where personalized service ");
       jLabel3.setBounds(90, 240, 600, 250);
       jLabel3.setFont(new Font("Arial", Font.BOLD, 15));
       backgroundLabel.add(jLabel3); 

    

       jLabel4 =new JLabel("is an art form and comfort meets sophistication. Your extraordinary journey awaits ");
       jLabel4.setBounds(90, 260, 600, 250);
       jLabel4.setFont(new Font("Arial", Font.BOLD, 15));
       backgroundLabel.add(jLabel4);

       jLabel5 =new JLabel("unlock beauty, serenity, and bespoke experiences");
       jLabel5.setBounds(90, 280, 600, 250);
       jLabel5.setFont(new Font("Arial", Font.BOLD, 15));
       backgroundLabel.add(jLabel5);
     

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
         
        Flight.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                jFrame.setVisible(false);
                new Flight().jFrame.setVisible(true);
            }
        });



        jFrame.setVisible(true);
    }

    public static void main(String[] args) {
        Index i = new Index();
    }
}
