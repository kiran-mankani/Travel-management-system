import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class About {
    JFrame jFrame;
    JMenuBar jMenuBar;
    JButton Room, CarBook, Flight, About;
    JLabel jLabel,jLabel2,jLabel3,jLabel4,jLabel5,jLabel6,jLabel7,jLabel9,jLabel10,jLabel11,jLabel12,jLabel13,jLabel14,jLabel15,jLabel16,jLabel17;
    ImageIcon backgroundImage, Image2, Image4;

    public About() {
        jFrame = new JFrame();
        jFrame.setTitle("BOOKING As you ARE comfortable ");
        jFrame.setLayout(null);
        jFrame.setSize(1300, 900);
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jFrame.setLocationRelativeTo(null);

        // Set the background color directly on the content pane
        jFrame.getContentPane().setBackground(new Color(245, 222, 179));

        // Rest of your code...

        jMenuBar = new JMenuBar();
        jMenuBar.setSize(1300, 60);
        jMenuBar.setBackground(new Color(173, 216, 200, 150));
        jFrame.add(jMenuBar);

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



        Image2 = new ImageIcon("C:\\Users\\ADMIN\\Desktop\\cs221082 semester 3\\DSA LAB\\project folder\\images\\welcomess.png");
        jLabel2 = new JLabel(Image2);
        jLabel2.setBounds(110, 80, 380, 200);
        jFrame.add(jLabel2);
    

        Image4 = new ImageIcon("C:\\Users\\ADMIN\\Desktop\\cs221082 semester 3\\DSA LAB\\project folder\\images\\passengers.jpg");
        jLabel4 = new JLabel(Image4);
        jLabel4.setBounds(570,370, 500, 200);
        jFrame.add(jLabel4);


        Image4 = new ImageIcon("C:\\Users\\ADMIN\\Desktop\\cs221082 semester 3\\DSA LAB\\project folder\\images\\serviess.jpg");
        jLabel4 = new JLabel(Image4);
        jLabel4.setBounds(970,370, 300, 200);
        jFrame.add(jLabel4);



     jLabel5 = new JLabel("About Us");
     jLabel5.setBounds(750, 70, 200, 70);
     jLabel5.setForeground(Color.WHITE);
     jLabel5.setFont(new Font("Times New Roman", Font.BOLD, 30));
     jFrame.add(jLabel5);

    
     jLabel4 = new JLabel("Welcome to Elysian Oasis an oasis of sophistication and hospitality.");
     jLabel4.setBounds(590, 70, 800, 200);
     jLabel4.setFont(new Font("Times New Roman", Font.BOLD, 15));
     jLabel4.setForeground(Color.WHITE);
     jFrame.add(jLabel4);


     jLabel4 = new JLabel("Nestled in the vibrant [City/Area], our hotel offers a harmonious blend of ");
     jLabel4.setBounds(590, 90, 800, 200);
     jLabel4.setFont(new Font("Times New Roman", Font.BOLD, 15));
     jLabel4.setForeground(Color.WHITE);
     jFrame.add(jLabel4);


     jLabel4 = new JLabel("contemporary elegance and personalized service. With thoughtfully curated spaces ");
     jLabel4.setBounds(590, 110, 800, 200);
     jLabel4.setFont(new Font("Times New Roman", Font.BOLD, 15));
     jLabel4.setForeground(Color.WHITE);
     jFrame.add(jLabel4);
     

     jLabel4 = new JLabel("and a commitment to excellence, we invite you to immerse yourself in a world where");
     jLabel4.setBounds(590, 130, 800, 200);
     jLabel4.setFont(new Font("Times New Roman", Font.BOLD, 15));
     jLabel4.setForeground(Color.WHITE);
     jFrame.add(jLabel4);


   jLabel4 = new JLabel("every detail is crafted for your comfort. Discover the essence of luxury at Elysian Oasis");
     jLabel4.setBounds(590, 150, 800, 200);
     jLabel4.setFont(new Font("Times New Roman", Font.BOLD, 15));
     jLabel4.setForeground(Color.WHITE);
     jFrame.add(jLabel4);
     
     jLabel4 = new JLabel("where each visit is an unforgettable experience.");
     jLabel4.setBounds(590, 170, 800, 200);
     jLabel4.setFont(new Font("Times New Roman", Font.BOLD, 15));
     jLabel4.setForeground(Color.WHITE);
     jFrame.add(jLabel4);

////////// for second text ///////////////////////// 
jLabel9 = new JLabel("Embark on a journey of luxury and speed with our premier aeroplane ");
     jLabel9.setBounds(95, 280, 800, 200);
     jLabel9.setForeground(Color.WHITE);
     jLabel9.setFont(new Font("Times New Roman", Font.BOLD, 16));
     jFrame.add(jLabel9);

    
      jLabel10 = new JLabel(" and car services. Soar through the skies in elegance let world where");
     jLabel10.setBounds(95, 300, 800, 200);
     jLabel10.setFont(new Font("Times New Roman", Font.BOLD, 15));
     jLabel10.setForeground(Color.WHITE);
     jFrame.add(jLabel10);


     jLabel11 = new JLabel("or cruise the roads in style - the choice is yours. Elevate your travel ");
     jLabel11.setBounds(95, 320, 800, 200);
     jLabel11.setFont(new Font("Times New Roman", Font.BOLD, 15));
     jLabel11.setForeground(Color.WHITE);
     jFrame.add(jLabel11);


     jLabel12 = new JLabel(" experience with comfort and sophistication. Fly high, drive smooth,and");
     jLabel12.setBounds(95, 340, 800, 200);
     jLabel12.setFont(new Font("Times New Roman", Font.BOLD, 15));
     jLabel12.setForeground(Color.WHITE);
     jFrame.add(jLabel12);
     

     jLabel13 = new JLabel("and a commitment to excellence, we invite you to immerse yourself in a ");
     jLabel13.setBounds(95, 360, 800, 200);
     jLabel13.setFont(new Font("Times New Roman", Font.BOLD, 15));
     jLabel13.setForeground(Color.WHITE);
     jFrame.add( jLabel13);


   jLabel14 = new JLabel("mile be a testament to your refined taste. Your adventure begins with us. Bon");
     jLabel14.setBounds(95, 380, 800, 200);
     jLabel14.setFont(new Font("Times New Roman", Font.BOLD, 15));
     jLabel14.setForeground(Color.WHITE);
     jFrame.add(jLabel14);
     
     jLabel15 = new JLabel("where each visit is an unforgettable experience.drive smooth, and let every.");
     jLabel15.setBounds(95, 400, 800, 200);
     jLabel15.setFont(new Font("Times New Roman", Font.BOLD, 15));
     jLabel15.setForeground(Color.WHITE);
     jFrame.add(jLabel15);

      jLabel16 = new JLabel("may each destination unveil a new chapter of joy and discovery. Happy driving,");
     jLabel16.setBounds(95, 420, 800, 200);
     jLabel16.setFont(new Font("Times New Roman", Font.BOLD, 15));
     jLabel16.setForeground(Color.WHITE);
     jFrame.add(jLabel16);

      jLabel17 = new JLabel("embrace the extraordinary roads that lie ahead!");
     jLabel17.setBounds(95, 440, 800, 200);
     jLabel17.setFont(new Font("Times New Roman", Font.BOLD, 15));
     jLabel17.setForeground(Color.WHITE);
     jFrame.add(jLabel17);

     // Action Listner start her//
        Flight.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            jFrame.setVisible(false);
            new Flight().jFrame.setVisible(true);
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
        new About();
    }
}
