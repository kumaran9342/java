//javac -cp ".;D:\jdk1.8.0_112\ojdbc8.jar";"D:\jdk1.8.0_112\jcalendar-1.4.jar" ft3.java
//java -cp ".;D:\jdk1.8.0_112\ojdbc8.jar";"D:\jdk1.8.0_112\jcalendar-1.4.jar" ft3


import java.io.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import com.toedter.calendar.JDateChooser;
import javax.swing.table.*;


public class ft3 implements ActionListener
{
JFrame f;
JPanel temppanel,p1,p2,p3,p4,p5,p6,p7,p8,p9,ap3,adminpanel,p10,p11,p12,p13;
JLabel image,admin,stu,l1,l2,al1,al2,id,p3l1,p6l1,p6l2,p6l3,p6l4,p6l5,p6l6,p6l7,p6l8,p6l9,p6l10,p6l11,imageLabel,p7l1,p7l2,p7l3,p7l4,p7l5,p7l6,p7l7,p7l8,p7l9,p7l10,p7l11,imageLabel2,p9l1,p9l2,p9l3,p9l4,p9l5,p9l6,p9l7,ap3l1,p12l,p12l1,p12l2,p12l3,p12l4,p12l5,p12l6,p12l7,p12l8,p12l9,p12l10,p12l11,imageLabel3,p13l,p13l1,p13l2,p13l3,p13l4,p13l5,p13l6,p13l7,p13l8,p13l9,p13l10,p13l11,imageLabel4;
JTextField tf1,tf3,tf4,tf6,tf7,tf8,tf9,tf10,tf11,tf12,aadhaarField,admissionNoField,p7tf6,p7tf7,p7tf8,p7tf9,p7tf10,p7tf11,p7tf12,aadhaarField2,admissionNoField2,p9tf1,p9tf2,p9tf3,p12tf,p12tf6,p12tf7,p12tf8,p12tf9,p12tf10,p12tf11,p12tf12,aadhaarField3,admissionNoField3,p13tf,p13tf6,p13tf7,p13tf8,p13tf9,p13tf10,p13tf11,p13tf12,aadhaarField4,admissionNoField4;
JDateChooser dobChooser,dobChooser1,p12dobChooser,p13dobChooser;
JComboBox cb1,cb2,cb3,blgf,yearBox,semBox,p7cb1,p7cb2,p7cb3,p7blgf,yearBox2,semBox2,p9cb1,p9cb2,p9cb3,p12cb1,p12cb2,p12cb3,blgf3,p13cb1,p13cb2,p13cb3,blgf4;
JTextArea ta1,p7ta1,p12ta1,p13ta1;
JCheckBox check1,check2,p7check1,p7check2;
JPasswordField tf2,tf5;
JButton b,b1,b2,p6b1,p7b1,imageButton,imageButton2,p9b1,p12b1,imageButton3,p13b1,imageButton4;
BufferedImage studentImage,studentImage3,studentImage4;
DefaultTableModel stud;
JTable t1;
JScrollPane sp1;
Connection con;
Statement stmt;
ft3()
{

try 
{
String uname = "kumaran";
String pwd = "12345";
Class.forName("oracle.jdbc.driver.OracleDriver");
con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", uname, pwd);
stmt = con.createStatement();
if(con!=null)
{
System.out.println("Connected Successfully!!!");
}
} catch (Exception e) 
{
e.printStackTrace();
}


f=new JFrame();
temppanel = new JPanel();
ImageIcon originalIcon = new ImageIcon("sch1.jpg");
Image scaledImage = originalIcon.getImage().getScaledInstance(950, 1080, Image.SCALE_SMOOTH);
ImageIcon i = new ImageIcon(scaledImage);
image = new JLabel(i);
image.setBounds(0, 0, 975, 1080);

temppanel.setBounds(0, 0, 975, 1080);
temppanel.setLayout(null);
temppanel.add(image);

p1=new JPanel();
stu=new JLabel("STUDENT LOGIN");
l1=new JLabel("Username");
l2=new JLabel("Password");
al1=new JLabel("Username");
al2=new JLabel("Password");
id=new JLabel("Staff_ID");

Font labelFont = new Font("Calibri", Font.BOLD, 22); 
Font labelFont1 = new Font("Calibri",Font.PLAIN, 22); 
Font labelFont2 = new Font("Serif",Font.BOLD, 30); 
stu.setFont(labelFont2);
l1.setFont(labelFont);
l2.setFont(labelFont);
al1.setFont(labelFont);
al2.setFont(labelFont);
id.setFont(labelFont);

tf1=new JTextField(10);
tf2=new JPasswordField();
tf3=new JTextField(10);
tf5=new JPasswordField();
tf4=new JTextField(10);

b=new JButton("Login");
b1=new JButton("Login");
b2=new JButton("Back");
b.setFont(labelFont);
b1.setFont(labelFont);
b2.setFont(labelFont);

stu.setBounds(335,200,300,30);
l1.setBounds(287, 330, 150, 30);   
tf1.setBounds(437, 330, 200, 30);   
l2.setBounds(287, 410, 150, 30);
tf2.setBounds(437, 410, 200, 30);


b.setBounds(400, 515, 100, 30);  
admin = new JLabel("Click here for admin login..");
admin.setFont(labelFont1);
admin.setForeground(Color.BLUE); 
admin.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)); 
admin.setBounds(287,595,300,30); 
b.addActionListener(this);
b1.addActionListener(this);
b2.addActionListener(this);
p1.add(stu);
p1.add(l1);
p1.add(tf1);
p1.add(l2);
p1.add(tf2);
p1.add(b);
p1.add(admin);
p1.setBorder(BorderFactory.createLineBorder(Color.pink));
p1.setBounds(975, 0, 975, 1080);
f.add(temppanel);
f.add(p1);
temppanel.setLayout(null);
temppanel.setVisible(true);
p1.setLayout(null);
p1.setVisible(true);

p2=new JPanel();
p2.setBorder(BorderFactory.createLineBorder(Color.pink));
p2.setLayout(null);
p2.setSize(1950,1080);
p2.setVisible(false);

p3=new JPanel();
ImageIcon logoIcon = new ImageIcon("logo.jpg");
Image logoImg = logoIcon.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
ImageIcon scaledLogo = new ImageIcon(logoImg);
JLabel logoLabel = new JLabel(scaledLogo);
logoLabel.setBounds(600, 10, 80, 80);  
p3.add(logoLabel);
p3l1=new JLabel("Sara College of Engineering and Technology");
p3l1.setFont(labelFont2);
JLabel ql1=new JLabel("Love your Family!");
JLabel ql2=new JLabel("Work super Hard!");
JLabel ql3=new JLabel("Live your Passion!!");
ql1.setBounds(0,70, 100, 40);
ql2.setBounds(900,70, 100, 40);
ql3.setBounds(1800,70, 120, 40);
p3.setBounds(0, 0, 1950, 100);
p3.setLayout(null);
p3l1.setBounds(700, 30, 800, 40); // heading centered
p3.add(p3l1);
p3.add(ql1);
p3.add(ql2);
p3.add(ql3);
p3.setVisible(true);
p2.add(p3);

// Create p4 (left panel with vertical buttons)
p4 = new JPanel();
p4.setLayout(null);
p4.setBounds(0, 100, 300, 980); // below heading
p4.setBorder(BorderFactory.createLineBorder(Color.PINK));
p4.setVisible(true);




String[] btnLabels = {"Add Student", "Update details", "View", "Fees Structure", "Delete", "Logout"};
JButton[] sideButtons = new JButton[btnLabels.length]; 
Font btnFont = new Font("Calibri", Font.PLAIN, 20);
for (int i1 = 0; i1 < btnLabels.length; i1++) 
{
JButton btn = new JButton(btnLabels[i1]);
btn.setFont(btnFont);
btn.setBounds(30, 30 + (i1 * 80), 240, 50);
btn.setActionCommand(btnLabels[i1]);  
btn.addActionListener(this);
btn.setFont(labelFont);         
p4.add(btn);
sideButtons[i1] = btn;                
}
p2.add(p4);



p5 = new JPanel();
p5.setLayout(null);
p5.setBounds(300, 100, 1650, 980); // right area
p5.setBorder(BorderFactory.createLineBorder(Color.PINK));
p5.setVisible(true);
p2.add(p5);
f.add(p2);


p6=new JPanel();
JLabel ns=new JLabel("New Student Form");
ns.setFont(labelFont2);
p6l1=new JLabel("Name");
p6l2=new JLabel("Father Name");
p6l3=new JLabel("Mother Name");
p6l4=new JLabel("Date of Birth");
dobChooser = new JDateChooser();
dobChooser.setDateFormatString("dd-MM-yyyy");
p6l5=new JLabel("Gender");
String gender[]={"Male", "Female"}; 
cb1=new JComboBox(gender); 
p6l6=new JLabel("Address");
p6l7=new JLabel("Phone no");
p6l8=new JLabel("Phone no");
p6l9=new JLabel("Mail id");
p6l10=new JLabel("Branch");
String branch[]={"B.E", "B.TECH"}; 
cb2=new JComboBox(branch); 
p6l11=new JLabel("Department");
String dept[]={"AI&DS", "Bio-Tech","BME","CIVIL","CSE","EEE","ECE","IT","MECH"}; 
cb3=new JComboBox(dept); 
check1=new JCheckBox("Hosteller");
check2=new JCheckBox("Dayscholar");
tf6=new JTextField(10);
tf7=new JTextField(10);
tf8=new JTextField(10);
ta1=new JTextArea(5,50); 
tf10=new JTextField(10);
tf11=new JTextField(10);
tf12=new JTextField(10);
JLabel blg = new JLabel("Blood Group");
String bl[]={"A+", "A-","B+","B-","AB+","AB-","O+","O-"}; 
blgf=new JComboBox(bl); 
JLabel aadhaarLabel = new JLabel("Aadhaar Number:");
aadhaarField = new JTextField();
JLabel admissionNoLabel = new JLabel("Admission No:");
admissionNoField = new JTextField();
JLabel yearLabel = new JLabel("Year of Admission:");
yearBox = new JComboBox(new String[] {"2022", "2023", "2024", "2025"});
JLabel semLabel = new JLabel("Semester:");
semBox = new JComboBox(new String[] {"1", "2", "3", "4", "5", "6", "7", "8"});




imageLabel = new JLabel();
imageLabel.setBounds(890, 100, 170, 200); 
imageLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
imageButton = new JButton("Choose Image");
imageButton.setBounds(915, 340, 120, 30);


// ActionListener for the image button
imageButton.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        JFileChooser fileChooser = new JFileChooser();
        int result = fileChooser.showOpenDialog(f);
        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            try {
                studentImage = ImageIO.read(selectedFile);
                Image scaledImage = studentImage.getScaledInstance(
                        imageLabel.getWidth(), imageLabel.getHeight(), Image.SCALE_SMOOTH);
                imageLabel.setIcon(new ImageIcon(scaledImage));
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(f, "Failed to load image");
                ex.printStackTrace();
            }
        }
    }
});
p6b1=new JButton("Submit");
p6b1.addActionListener(this);


ns.setBounds(550,15, 300, 80);
p6l1.setBounds(50, 100, 200, 30);       
tf6.setBounds(300, 100, 300, 30);       
p6l2.setBounds(50, 160, 200, 30);       
tf7.setBounds(300, 160, 300, 30);       
p6l3.setBounds(50, 220, 200, 30);       
tf8.setBounds(300, 220, 300, 30);       
p6l4.setBounds(50, 280, 200, 30);       
dobChooser.setBounds(300, 280, 300, 30); 
p6l5.setBounds(50, 340, 200, 30);      
cb1.setBounds(300, 340, 300, 30);       
p6l6.setBounds(50, 400, 200, 30);       
ta1.setBounds(300, 400, 300, 60);           
p6l7.setBounds(50, 480, 200, 30);       
tf10.setBounds(300, 480, 300, 30);      
p6l8.setBounds(50, 540, 200, 30);       
tf11.setBounds(300, 540, 300, 30);      
p6l9.setBounds(50, 600, 200, 30);       
tf12.setBounds(300, 600, 300, 30);      
p6l10.setBounds(50, 660, 200, 30);      
cb2.setBounds(300, 660, 300, 30);       
p6l11.setBounds(50, 720, 200, 30);      
cb3.setBounds(300, 720, 300, 30);    
check1.setBounds(300, 780, 120, 30);
check2.setBounds(450, 780, 150, 30);

blg.setBounds(700, 480, 200, 30);
blgf.setBounds(950, 480, 300, 30);
aadhaarLabel.setBounds(700, 540, 200, 30);
aadhaarField.setBounds(950, 540, 300, 30);
admissionNoLabel.setBounds(700, 600, 200, 30);
admissionNoField.setBounds(950, 600, 300, 30);
yearLabel.setBounds(700, 660, 200, 30);
yearBox.setBounds(950, 660, 300, 30);
semLabel.setBounds(700, 720, 100, 30);
semBox.setBounds(950, 720, 300, 30);
p6b1.setBounds(600, 840, 100, 30);  

ImageIcon bgIcon = new ImageIcon("p6bg.jpg"); 
Image img = bgIcon.getImage().getScaledInstance(420, 950, Image.SCALE_SMOOTH);
JLabel bgLabel = new JLabel(new ImageIcon(img));
bgLabel.setBounds(1270, 0, 420, 950);  
p6.add(bgLabel);



p6.add(ns);
p6.add(imageLabel);
p6.add(imageButton);
p6.add(p6l1);
p6.add(tf6);
p6.add(p6l2);
p6.add(tf7);
p6.add(p6l3);
p6.add(tf8);
p6.add(p6l4);
p6.add(dobChooser);
p6.add(p6l5);
p6.add(cb1);
p6.add(p6l6);
p6.add(ta1);
p6.add(p6l7);
p6.add(tf10);
p6.add(p6l8);
p6.add(tf11);
p6.add(p6l9);
p6.add(tf12);
p6.add(p6l10);
p6.add(cb2);
p6.add(p6l11);
p6.add(cb3);
p6.add(check1);
p6.add(check2);
p6.add(blg);
p6.add(blgf);
p6.add(aadhaarLabel);
p6.add(aadhaarField);
p6.add(admissionNoLabel);
p6.add(admissionNoField);
p6.add(yearLabel);
p6.add(yearBox);
p6.add(semLabel);
p6.add(semBox);
p6.add(p6b1);
ta1.setBorder(BorderFactory.createLineBorder(Color.BLACK));
p5.add(p6);
p6.setLayout(null);
p6.setBounds(0, 0, 1600, 980); // right area
p6.setBorder(BorderFactory.createLineBorder(Color.PINK));
p6.setVisible(false);










p7=new JPanel();
JLabel us=new JLabel("Update Student Detail");
us.setFont(labelFont2);
p7l1=new JLabel("Name");
p7l2=new JLabel("Father Name");
p7l3=new JLabel("Mother Name");
p7l4=new JLabel("Date of Birth");
dobChooser1 = new JDateChooser();
dobChooser1.setDateFormatString("dd-MM-yyyy");
p7l5=new JLabel("Gender");
String gender1[]={"Male", "Female"}; 
p7cb1=new JComboBox(gender1); 
p7l6=new JLabel("Address");
p7l7=new JLabel("Phone no");
p7l8=new JLabel("Phone no");
p7l9=new JLabel("Mail id");
p7l10=new JLabel("Branch");
String branch1[]={"B.E", "B.TECH"}; 
p7cb2=new JComboBox(branch1); 
p7l11=new JLabel("Department");
String dept1[]={"AI&DS", "Bio-Tech","BME","CIVIL","CSE","EEE","ECE","IT","MECH"}; 
p7cb3=new JComboBox(dept1); 
p7check1=new JCheckBox("Hosteller");
p7check2=new JCheckBox("Dayscholar");
p7tf6=new JTextField(10);
p7tf7=new JTextField(10);
p7tf8=new JTextField(10);
p7ta1=new JTextArea(5,50); 
p7tf10=new JTextField(10);
p7tf11=new JTextField(10);
p7tf12=new JTextField(10);
JLabel blg1 = new JLabel("Blood Group");
String bl1[]={"A+", "A-","B+","B-","AB+","AB-","O+","O-"}; 
p7blgf=new JComboBox(bl1); 
JLabel aadhaarLabel2 = new JLabel("Aadhaar Number:");
aadhaarField2 = new JTextField();
JLabel admissionNoLabel2 = new JLabel("Admission No:");
admissionNoField2 = new JTextField();
JLabel yearLabel2 = new JLabel("Year of Admission:");
yearBox2 = new JComboBox(new String[] {"2022", "2023", "2024", "2025"});
JLabel semLabel2 = new JLabel("Semester:");
semBox2 = new JComboBox(new String[] {"1", "2", "3", "4", "5", "6", "7", "8"});

imageLabel2 = new JLabel();
imageLabel2.setBounds(890, 100, 170, 200); 
imageLabel2.setBorder(BorderFactory.createLineBorder(Color.BLACK));
imageButton2 = new JButton("Choose Image");
imageButton2.setBounds(915, 340, 120, 30);


// ActionListener for the image button
imageButton2.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        JFileChooser fileChooser2 = new JFileChooser();
        int result2 = fileChooser2.showOpenDialog(f);
        if (result2 == JFileChooser.APPROVE_OPTION) {
            File selectedFile2 = fileChooser2.getSelectedFile();
            try {
                studentImage = ImageIO.read(selectedFile2);
                Image scaledImage2 = studentImage.getScaledInstance(
                        imageLabel2.getWidth(), imageLabel2.getHeight(), Image.SCALE_SMOOTH);
                imageLabel2.setIcon(new ImageIcon(scaledImage2));
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(f, "Failed to load image");
                ex.printStackTrace();
            }
        }
    }
});


p7.add(imageLabel2);
p7.add(imageButton2);

p7b1=new JButton("Update");
p7b1.addActionListener(this);


us.setBounds(550,15, 300, 80);
p7l1.setBounds(50, 100, 200, 30);       
p7tf6.setBounds(300, 100, 300, 30);       
p7l2.setBounds(50, 160, 200, 30);       
p7tf7.setBounds(300, 160, 300, 30);       
p7l3.setBounds(50, 220, 200, 30);       
p7tf8.setBounds(300, 220, 300, 30);       
p7l4.setBounds(50, 280, 200, 30);       
dobChooser1.setBounds(300, 280, 300, 30); 
p7l5.setBounds(50, 340, 200, 30);      
p7cb1.setBounds(300, 340, 300, 30);       
p7l6.setBounds(50, 400, 200, 30);       
p7ta1.setBounds(300, 400, 300, 60);           
p7l7.setBounds(50, 480, 200, 30);       
p7tf10.setBounds(300, 480, 300, 30);      
p7l8.setBounds(50, 540, 200, 30);       
p7tf11.setBounds(300, 540, 300, 30);      
p7l9.setBounds(50, 600, 200, 30);       
p7tf12.setBounds(300, 600, 300, 30);      
p7l10.setBounds(50, 660, 200, 30);      
p7cb2.setBounds(300, 660, 300, 30);       
p7l11.setBounds(50, 720, 200, 30);      
p7cb3.setBounds(300, 720, 300, 30);    
p7check1.setBounds(300, 780, 120, 30);
p7check2.setBounds(450, 780, 150, 30);

blg1.setBounds(700, 480, 200, 30);
p7blgf.setBounds(950, 480, 300, 30);
aadhaarLabel2.setBounds(700, 540, 200, 30);
aadhaarField2.setBounds(950, 540, 300, 30);
admissionNoLabel2.setBounds(700, 600, 200, 30);
admissionNoField2.setBounds(950, 600, 300, 30);
yearLabel2.setBounds(700, 660, 200, 30);
yearBox2.setBounds(950, 660, 300, 30);
semLabel2.setBounds(700, 720, 100, 30);
semBox2.setBounds(950, 720, 300, 30);
p7b1.setBounds(600, 840, 100, 30);  





p7.add(us);
p7.add(p7l1);
p7.add(p7tf6);
p7.add(p7l2);
p7.add(p7tf7);
p7.add(p7l3);
p7.add(p7tf8);
p7.add(p7l4);
p7.add(dobChooser1);
p7.add(p7l5);
p7.add(p7cb1);
p7.add(p7l6);
p7.add(p7ta1);
p7.add(p7l7);
p7.add(p7tf10);
p7.add(p7l8);
p7.add(p7tf11);
p7.add(p7l9);
p7.add(p7tf12);
p7.add(p7l10);
p7.add(p7cb2);
p7.add(p7l11);
p7.add(p7cb3);
p7.add(p7check1);
p7.add(p7check2);
p7.add(blg1);
p7.add(p7blgf);
p7.add(aadhaarLabel2);
p7.add(aadhaarField2);
p7.add(admissionNoLabel2);
p7.add(admissionNoField2);
p7.add(yearLabel2);
p7.add(yearBox2);
p7.add(semLabel2);
p7.add(semBox2);
p7.add(p7b1);
p7ta1.setBorder(BorderFactory.createLineBorder(Color.BLACK));
p5.add(p7);
p7.setLayout(null);
p7.setBounds(0, 0, 1600, 980); // right area
p7.setBorder(BorderFactory.createLineBorder(Color.PINK));
p7.setVisible(false);





p8=new JPanel();
String column[]={"Name","Father_name","Mother_name","DOB","Gender","Address","Phone no1","Phone no2","Mail id","Branch","Department","MOC","Bloodgroup","Aadhar no","Admission no","Year","Semester"};
stud = new DefaultTableModel(column, 0); 
stud.setRowCount(0);
try 
{
Statement stmt = con.createStatement();
ResultSet rs = stmt.executeQuery("SELECT * FROM stuform");
stud.setRowCount(0); // Clear existing data
while(rs.next()) {
Object[] row = {rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4),rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
            rs.getString(9),rs.getString(10),rs.getString(11),rs.getString(12),rs.getString(13),rs.getLong(14),rs.getLong(15),rs.getLong(16),rs.getLong(17)};
stud.addRow(row);
}
} catch(Exception ex) {
ex.printStackTrace();
 }
t1 = new JTable(stud);
sp1 = new JScrollPane(t1);
sp1.setPreferredSize(new Dimension(1600, 980));


p8.setBounds(0, 0, 1600, 980); // right area
p8.add(sp1);
p5.add(p8);
p8.setSize(1600,980);
p8.setLayout(new FlowLayout());
p8.setBorder(BorderFactory.createLineBorder(Color.PINK));
p8.setVisible(false);


p9=new JPanel();
p9l1=new JLabel("Fees Details");
p9l1.setFont(labelFont2);
p9l2=new JLabel("Name");
p9l3=new JLabel("Admission no");
p9l4=new JLabel("Branch");
p9l5=new JLabel("Cut-off");
p9l6=new JLabel("Mode of Admission");
p9l7=new JLabel("Mode of Transport");
p9tf1=new JTextField(10);
p9tf2=new JTextField(10);
p9tf3=new JTextField(10);
p9cb1=new JComboBox(new String[] {"AI&DS", "Bio-tech", "BME", "CSE","CIVIL", "EEE", "ECE", "MECH"});
p9cb2=new JComboBox(new String[] {"Government","Management"});
p9cb3=new JComboBox(new String[] {"Hostel","College bus","OutBus"});
p9b1 = new JButton("Submit"); 
p9b1.addActionListener(this);
p9l1.setBounds(550,15, 300, 80);
p9l2.setBounds(50, 150, 200, 30);       
p9tf1.setBounds(300, 150, 300, 30);       
p9l3.setBounds(700, 150, 100, 30);
p9tf2.setBounds(950, 150, 300, 30);
p9l4.setBounds(50, 210, 200, 30);       
p9cb1.setBounds(300, 210, 300, 30);       
p9l5.setBounds(700, 210, 100, 30);
p9tf3.setBounds(950, 210, 300, 30);
p9l6.setBounds(50, 270, 200, 30);       
p9cb2.setBounds(300, 270, 300, 30);       
p9l7.setBounds(700, 270, 120, 30);
p9cb3.setBounds(950, 270, 300, 30);
p9b1.setBounds(600, 840, 100, 30);  



p9.add(p9l1);
p9.add(p9l2);
p9.add(p9tf1);
p9.add(p9l3);
p9.add(p9tf2);
p9.add(p9l4);
p9.add(p9cb1);
p9.add(p9l5);
p9.add(p9tf3);
p9.add(p9l6);
p9.add(p9cb2);
p9.add(p9l7);
p9.add(p9cb3);
p9.add(p9b1);

p9.setSize(1600,980);
p9.setLayout(null);
p9.setBorder(BorderFactory.createLineBorder(Color.PINK));
p9.setVisible(false);
p5.add(p9);

ap3=new JPanel();
ImageIcon logoIcon1 = new ImageIcon("logo.jpg");
Image logoImg1 = logoIcon1.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
ImageIcon scaledLogo1 = new ImageIcon(logoImg1);
JLabel logoLabel1 = new JLabel(scaledLogo1);
logoLabel1.setBounds(600, 10, 80, 80);  
ap3.add(logoLabel1);
ap3l1=new JLabel("Sara College of Engineering and Technology");
ap3l1.setFont(labelFont2);
JLabel aql1=new JLabel("Love your Family!");
JLabel aql2=new JLabel("Work super Hard!");
JLabel aql3=new JLabel("Live your Passion!!");
aql1.setBounds(0,70, 100, 40);
aql2.setBounds(900,70, 100, 40);
aql3.setBounds(1800,70, 120, 40);
ap3.setBounds(0, 0, 1950, 100);
ap3.setLayout(null);
ap3l1.setBounds(700, 30, 800, 40); // heading centered
ap3.add(ap3l1);
ap3.add(aql1);
ap3.add(aql2);
ap3.add(aql3);
ap3.setVisible(true);


adminpanel=new JPanel();
adminpanel.setBorder(BorderFactory.createLineBorder(Color.pink));
adminpanel.add(ap3);
adminpanel.setLayout(null);
adminpanel.setSize(1950,1080);
adminpanel.setVisible(false);

p10= new JPanel();
p10.setLayout(null);
p10.setSize(300,980);
p10.setVisible(true);
p10.setBounds(0, 100, 300, 980); // below heading
p10.setBorder(BorderFactory.createLineBorder(Color.PINK));

p11 = new JPanel();
p11.setLayout(null);
p11.setBounds(300, 100, 1650, 980); // right area
p11.setBorder(BorderFactory.createLineBorder(Color.PINK));
p11.setVisible(true);
adminpanel.add(p11);

p12=new JPanel();
JLabel ss=new JLabel("New Staff Form");
ss.setFont(labelFont2);
p12l=new JLabel("Staff id");
p12l1=new JLabel("Name");
p12l2=new JLabel("Father Name");
p12l3=new JLabel("Mother Name");
p12l4=new JLabel("Date of Birth");
p12dobChooser = new JDateChooser();
p12dobChooser.setDateFormatString("dd-MM-yyyy");
p12l5=new JLabel("Gender");
String gender3[]={"Male", "Female"}; 
p12cb1=new JComboBox(gender3); 
p12l6=new JLabel("Address");
p12l7=new JLabel("Phone no");
p12l8=new JLabel("Phone no");
p12l9=new JLabel("Mail id");
p12l10=new JLabel("Designation");
String desig[]={"Assistant Professor", "Lab Assistant","Library Assistant","Transport manager","Computer Assistant"}; 
p12cb2=new JComboBox(desig); 
p12l11=new JLabel("Department");
String dept3[]={"AI&DS", "Bio-Tech","BME","CIVIL","CSE","EEE","ECE","IT","MECH"}; 
p12cb3=new JComboBox(dept3); 
p12tf=new JTextField(10);
p12tf6=new JTextField(10);
p12tf7=new JTextField(10);
p12tf8=new JTextField(10);
p12ta1=new JTextArea(5,50); 
p12tf9=new JTextField(10);
p12tf10=new JTextField(10);
p12tf11=new JTextField(10);
JLabel blg3 = new JLabel("Blood Group");
String bl3[]={"A+", "A-","B+","B-","AB+","AB-","O+","O-"}; 
blgf3=new JComboBox(bl3); 
JLabel aadhaarLabel3 = new JLabel("Aadhaar Number:");
aadhaarField3 = new JTextField();


imageLabel3 = new JLabel();
imageLabel3.setBounds(890, 100, 170, 200); 
imageLabel3.setBorder(BorderFactory.createLineBorder(Color.BLACK));
imageButton3 = new JButton("Choose Image");
imageButton3.setBounds(915, 340, 120, 30);


// ActionListener for the image button
imageButton3.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        JFileChooser fileChooser3 = new JFileChooser();
        int result = fileChooser3.showOpenDialog(f);
        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile3 = fileChooser3.getSelectedFile();
            try {
                studentImage3 = ImageIO.read(selectedFile3);
                Image scaledImage3 = studentImage3.getScaledInstance(
                        imageLabel3.getWidth(), imageLabel3.getHeight(), Image.SCALE_SMOOTH);
                imageLabel3.setIcon(new ImageIcon(scaledImage3));
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(f, "Failed to load image");
                ex.printStackTrace();
            }
        }
    }
});
p12b1=new JButton("Submit");
p12b1.addActionListener(this);


ss.setBounds(550,15, 300, 80);
p12l.setBounds(50, 100, 200, 30);       
p12tf.setBounds(300, 100, 300, 30);       
p12l1.setBounds(50, 160, 200, 30);       
p12tf6.setBounds(300, 160, 300, 30);       
p12l2.setBounds(50, 220, 200, 30);       
p12tf7.setBounds(300, 220, 300, 30);       
p12l3.setBounds(50, 280, 200, 30);       
p12tf8.setBounds(300, 280, 300, 30); 
p12l4.setBounds(50, 340, 200, 30);      
p12dobChooser.setBounds(300, 340, 300, 30);       
p12l6.setBounds(50, 400, 200, 30);       
p12ta1.setBounds(300, 400, 300, 60);           
p12l5.setBounds(50, 480, 200, 30);       
p12cb1.setBounds(300, 480, 300, 30);      
p12l7.setBounds(50, 540, 200, 30);       
p12tf9.setBounds(300, 540, 300, 30);      
p12l8.setBounds(50, 600, 200, 30);       
p12tf10.setBounds(300, 600, 300, 30);      
p12l9.setBounds(50, 660, 200, 30);      
p12tf11.setBounds(300, 660, 300, 30);       
p12l10.setBounds(50, 720, 200, 30);      
p12cb2.setBounds(300, 720, 300, 30);    

blg3.setBounds(700, 480, 200, 30);
blgf3.setBounds(950, 480, 300, 30);
aadhaarLabel3.setBounds(700, 540, 200, 30);
aadhaarField3.setBounds(950, 540, 300, 30);

p12b1.setBounds(600, 840, 100, 30);  





p12.add(ss);
p12.add(imageLabel3);
p12.add(imageButton3);
p12.add(p12l);
p12.add(p12tf);
p12.add(p12l1);
p12.add(p12tf6);
p12.add(p12l2);
p12.add(p12tf7);
p12.add(p12tf8);
p12.add(p12l3);
p12.add(p12dobChooser);
p12.add(p12l4);
p12.add(p12cb1);
p12.add(p12l5);
p12.add(p12ta1);
p12.add(p12l6);
p12.add(p12tf9);
p12.add(p12l7);
p12.add(p12tf10);
p12.add(p12l8);
p12.add(p12tf11);
p12.add(p12l9);
p12.add(p12cb2);
p12.add(p12l10);
p12.add(p12cb3);
p12.add(blg3);
p12.add(blgf3);
p12.add(aadhaarLabel3);
p12.add(aadhaarField3);
p12.add(p12b1);
p12ta1.setBorder(BorderFactory.createLineBorder(Color.BLACK));
p11.add(p12);
p12.setLayout(null);
p12.setBounds(0, 0, 1600, 980); // right area
p12.setBorder(BorderFactory.createLineBorder(Color.PINK));
p12.setVisible(false);



p13=new JPanel();
JLabel uss=new JLabel("Update Staff Details");
uss.setFont(labelFont2);
p13l=new JLabel("Staff id");
p13l1=new JLabel("Name");
p13l2=new JLabel("Father Name");
p13l3=new JLabel("Mother Name");
p13l4=new JLabel("Date of Birth");
p13dobChooser = new JDateChooser();
p13dobChooser.setDateFormatString("dd-MM-yyyy");
p13l5=new JLabel("Gender");
String gender4[]={"Male", "Female"}; 
p13cb1=new JComboBox(gender4); 
p13l6=new JLabel("Address");
p13l7=new JLabel("Phone no");
p13l8=new JLabel("Phone no");
p13l9=new JLabel("Mail id");
p13l10=new JLabel("Designation");
String desig2[]={"Assistant Professor", "Lab Assistant","Library Assistant","Transport manager","Computer Assistant"}; 
p13cb2=new JComboBox(desig2); 
p13l11=new JLabel("Department");
String dept4[]={"AI&DS", "Bio-Tech","BME","CIVIL","CSE","EEE","ECE","IT","MECH"}; 
p13cb3=new JComboBox(dept4); 
p13tf=new JTextField(10);
p13tf6=new JTextField(10);
p13tf7=new JTextField(10);
p13tf8=new JTextField(10);
p13ta1=new JTextArea(5,50); 
p13tf9=new JTextField(10);
p13tf10=new JTextField(10);
p13tf11=new JTextField(10);
JLabel blg4 = new JLabel("Blood Group");
String bl4[]={"A+", "A-","B+","B-","AB+","AB-","O+","O-"}; 
blgf4=new JComboBox(bl4); 
JLabel aadhaarLabel4 = new JLabel("Aadhaar Number:");
aadhaarField4 = new JTextField();


imageLabel4 = new JLabel();
imageLabel4.setBounds(890, 100, 170, 200); 
imageLabel4.setBorder(BorderFactory.createLineBorder(Color.BLACK));
imageButton4 = new JButton("Choose Image");
imageButton4.setBounds(915, 340, 120, 30);


// ActionListener for the image button
imageButton4.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        JFileChooser fileChooser4 = new JFileChooser();
        int result = fileChooser4.showOpenDialog(f);
        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile4 = fileChooser4.getSelectedFile();
            try {
                studentImage4= ImageIO.read(selectedFile4);
                Image scaledImage4 = studentImage4.getScaledInstance(
                        imageLabel4.getWidth(), imageLabel4.getHeight(), Image.SCALE_SMOOTH);
                imageLabel.setIcon(new ImageIcon(scaledImage4));
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(f, "Failed to load image");
                ex.printStackTrace();
            }
        }
    }
});
p13b1=new JButton("Update");
p13b1.addActionListener(this);


uss.setBounds(550,15, 300, 80);
p13l.setBounds(50, 100, 200, 30);       
p13tf.setBounds(300, 100, 300, 30);       
p13l1.setBounds(50, 160, 200, 30);       
p13tf6.setBounds(300, 160, 300, 30);       
p13l2.setBounds(50, 220, 200, 30);       
p13tf7.setBounds(300, 220, 300, 30);       
p13l3.setBounds(50, 280, 200, 30);       
p13tf8.setBounds(300, 280, 300, 30); 
p13l4.setBounds(50, 340, 200, 30);      
p13dobChooser.setBounds(300, 340, 300, 30);       
p13l6.setBounds(50, 400, 200, 30);       
p13ta1.setBounds(300, 400, 300, 60);           
p13l5.setBounds(50, 480, 200, 30);       
p13cb1.setBounds(300, 480, 300, 30);      
p13l7.setBounds(50, 540, 200, 30);       
p13tf9.setBounds(300, 540, 300, 30);      
p13l8.setBounds(50, 600, 200, 30);       
p13tf10.setBounds(300, 600, 300, 30);      
p13l9.setBounds(50, 660, 200, 30);      
p13tf11.setBounds(300, 660, 300, 30);       
p13l10.setBounds(50, 720, 200, 30);      
p13cb2.setBounds(300, 720, 300, 30);    
blg4.setBounds(700, 480, 200, 30);
blgf4.setBounds(950, 480, 300, 30);
aadhaarLabel4.setBounds(700, 540, 200, 30);
aadhaarField4.setBounds(950, 540, 300, 30);

p13b1.setBounds(600, 840, 100, 30);  





p13.add(uss);
p13.add(imageLabel4);
p13.add(imageButton4);
p13.add(p13l);
p13.add(p13tf);
p13.add(p13l1);
p13.add(p13tf6);
p13.add(p13l2);
p13.add(p13tf7);
p13.add(p13tf8);
p13.add(p13l3);
p13.add(p13dobChooser);
p13.add(p13l4);
p13.add(p13cb1);
p13.add(p13l5);
p13.add(p13ta1);
p13.add(p13l6);
p13.add(p13tf9);
p13.add(p13l7);
p13.add(p13tf10);
p13.add(p13l8);
p13.add(p13tf11);
p13.add(p13l9);
p13.add(p13cb2);
p13.add(p13l10);
p13.add(p13cb3);
p13.add(blg4);
p13.add(blgf4);
p13.add(aadhaarLabel4);
p13.add(aadhaarField4);
p13.add(p13b1);
p13ta1.setBorder(BorderFactory.createLineBorder(Color.BLACK));
p11.add(p13);
p13.setLayout(null);
p13.setBounds(0, 0, 1600, 980); // right area
p13.setBorder(BorderFactory.createLineBorder(Color.PINK));
p13.setVisible(false);



String[] btnLabels1 = {"Add Staff", "Update Staff", "View Staff", "Mark Entry", "Delete Staff", "Home"};
JButton[] sideButtons1 = new JButton[btnLabels1.length]; 
for (int i2= 0; i2 < btnLabels1.length; i2++) 
{
JButton btn1 = new JButton(btnLabels1[i2]);
btn1.setBounds(30, 30 + (i2 * 80), 240, 50);
btn1.setActionCommand(btnLabels1[i2]);  
btn1.addActionListener(this);
btn1.setFont(labelFont);         
p10.add(btn1);
sideButtons1[i2] = btn1;                
}
adminpanel.add(p10);
f.add(adminpanel);


f.setLayout(null);
f.setSize(1950,1080);
f.setVisible(true);
f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


admin.addMouseListener(new MouseAdapter() 
{
public void mouseClicked(MouseEvent e) {
JOptionPane.showMessageDialog(f, "Welcome to Admin login!");
stu.setText("  ADMIN LOGIN");
al1.setBounds(287, 330, 150, 30);   
tf4.setBounds(437, 330, 200, 30);   
al2.setBounds(287, 410, 150, 30);
tf5.setBounds(437, 410, 200, 30);
id.setBounds(287, 490, 150, 30);
tf3.setBounds(437, 490, 200, 30);
b1.setBounds(347, 595, 100, 30);  
b2.setBounds(487, 595, 100, 30); 
admin.setText("");
admin.setBounds(600, 795, 100, 30); 
p1.remove(l1);
p1.remove(tf1);
p1.remove(l2);
p1.remove(tf2);
p1.remove(b);
p1.repaint();
p1.add(al1);
p1.add(tf4);
p1.add(al2);
p1.add(tf5);
p1.add(id);
p1.add(tf3);
p1.add(b1);
p1.add(b2); 
}});
}




public void actionPerformed(ActionEvent e) {
    String cmd = e.getActionCommand();  // For side menu buttons only

    // ===== 1. Handle Side Menu Buttons (ActionCommand-based) =====
    switch (cmd) {
        case "Add Student":
            p6.setVisible(true);
            p7.setVisible(false);
            p8.setVisible(false);
            p9.setVisible(false);
            JOptionPane.showMessageDialog(f, "Add Student Clicked!");
            return;

        case "Update details":
            p6.setVisible(false);
            p7.setVisible(true);
            p8.setVisible(false);
            p9.setVisible(false);
            JOptionPane.showMessageDialog(f, "Update Clicked!");
            return;

        case "View":
            p6.setVisible(false);
            p7.setVisible(false);
            p8.setVisible(true);
            p9.setVisible(false);
            JOptionPane.showMessageDialog(f, "View Clicked!");
            return;

        case "Fees Structure":
            p6.setVisible(false);
            p7.setVisible(false);
            p8.setVisible(false);
            p9.setVisible(true);
            JOptionPane.showMessageDialog(f, "Fees Structure Clicked!");
            return;

case "Delete":
    String a = JOptionPane.showInputDialog(f, "Enter Admission No");
    if (a != null && !a.trim().isEmpty()) {
        try {
            long ano = Long.parseLong(a);  // Convert string to long
            String query = "DELETE FROM stuform WHERE ano = " + ano;
            int rows = stmt.executeUpdate(query);

            if (rows > 0) {
                JOptionPane.showMessageDialog(f, "Student record deleted successfully.");
            } else {
                JOptionPane.showMessageDialog(f, "No student found with Admission No: " + ano);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(f, "Invalid Admission No format.");
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(f, "Database error: " + ex.getMessage());
        }
    } else {
        JOptionPane.showMessageDialog(f, "Admission No cannot be empty.");
    }
    return;

 case "Logout":
            JOptionPane.showMessageDialog(f, "Logging Out...");
            p2.setVisible(false);
   	    adminpanel.setVisible(false);
            temppanel.setVisible(true);
            p1.setVisible(true);
            return;

case "Add Staff":
  p12.setVisible(true);
            p7.setVisible(false);
            p8.setVisible(false);
            p9.setVisible(false);
            JOptionPane.showMessageDialog(f, "Add Staff Clicked!");
            return;
   case "Update Staff":
            p13.setVisible(true);
            p12.setVisible(false);
            p9.setVisible(false);
            JOptionPane.showMessageDialog(f, "Update Clicked!");
            return;   

case "Home":
            JOptionPane.showMessageDialog(f, "Logging Out...");
            p2.setVisible(false);
   	    adminpanel.setVisible(false);
            temppanel.setVisible(true);
            p1.setVisible(true);
	  //  p2.repaint();
	    f.revalidate(); 
	    f.repaint();    

            return;





 }
















String user = tf1.getText().trim();
String pass = tf2.getText().trim();

if (e.getSource() == b) 
{
if (user.isEmpty() || pass.isEmpty() ) 
{
JOptionPane.showMessageDialog(f, "Please fill all fields!");
return;
}
try {
String query = "SELECT * FROM jdbc1 WHERE username='" + user + "' AND password='" + pass + "'";
ResultSet rs = stmt.executeQuery(query);
if (rs.next()) 
{
JOptionPane.showMessageDialog(f, "Login Successful!");
tf1.setText("");
tf2.setText("");
temppanel.setVisible(false);
p1.setVisible(false);
p2.setVisible(true);
f.revalidate(); 
f.repaint();    
} 
else 
{
JOptionPane.showMessageDialog(f, "Invalid Username or Password!");
}
} catch (SQLException ex) {
ex.printStackTrace();
JOptionPane.showMessageDialog(f, "Database error: " + ex.getMessage());
}
}


if (e.getSource() == b1) {
String user1 = tf4.getText().trim();
String pass1 = tf5.getText().trim();
String sid1 = tf3.getText().trim();

if (user1.isEmpty() || pass1.isEmpty() || sid1.isEmpty()) 
{
JOptionPane.showMessageDialog(f, "Please fill all fields!");
return;
}

try 
{

String query = "SELECT * FROM jdbc2 WHERE username=? AND password=? AND id=?";
PreparedStatement ps = con.prepareStatement(query);
ps.setString(1, user1.trim());
ps.setString(2, pass1.trim());
ps.setString(3, sid1.trim());
ResultSet rs = ps.executeQuery();
if (rs.next()) {
JOptionPane.showMessageDialog(f, "Login Successful!");
tf4.setText("");
tf5.setText("");
tf3.setText("");
temppanel.setVisible(false);
p1.setVisible(false);
p2.setVisible(false);
p3.setVisible(false);
p4.setVisible(false);
adminpanel.setVisible(true);
f.revalidate(); 
f.repaint(); 
} 
else {
JOptionPane.showMessageDialog(f, "Invalid Username or Password or ID!");
}
} catch (NumberFormatException ex) 
{
JOptionPane.showMessageDialog(f, "Staff ID must be a number!");
} catch (SQLException ex) {
ex.printStackTrace();
JOptionPane.showMessageDialog(f, "Database error: " + ex.getMessage());
}
}

if(e.getSource() == b2) 
{
JOptionPane.showMessageDialog(f, "Welcome to Student login!");
stu.setText("STUDENT LOGIN");
p1.remove(al1); 
p1.remove(tf4);
p1.remove(al2); 
p1.remove(tf5);
p1.remove(id);  
p1.remove(tf3);
p1.remove(b1);  
p1.remove(b2);

p1.add(l1); 
p1.add(tf1);
p1.add(l2); 
p1.add(tf2);
p1.add(b);  
p1.add(admin);

admin.setText("Click here for admin login..");
admin.setBounds(287,595,300,30);
p1.repaint();
p2.repaint();
p3.repaint();
f.revalidate(); 
f.repaint();   
}




if(e.getSource()==p6b1)
{
try {
String sql = "INSERT INTO stuform VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?,?,?,?,?,?,?,?)";
PreparedStatement ps = con.prepareStatement(sql);


// Example: Adjust based on your actual component variable names
ps.setString(1, tf6.getText());         // Name
ps.setString(2, tf7.getText());         // Father Name
ps.setString(3, tf8.getText());         // Mother Name
ps.setString(4, ((JTextField)dobChooser.getDateEditor().getUiComponent()).getText());  // DOB
ps.setString(5, cb1.getSelectedItem().toString()); // Gender
ps.setString(6, ta1.getText());         // Address
ps.setString(7, tf10.getText());        // Phone 1
ps.setString(8, tf11.getText());        // Phone 2
ps.setString(9, tf12.getText());        // Mail
ps.setString(10, cb2.getSelectedItem().toString()); // Branch
ps.setString(11, cb3.getSelectedItem().toString()); // Department
ps.setString(12, check1.isSelected() ? "Hosteller" : "Dayscholar"); // Hosteller
ps.setString(13, blgf.getSelectedItem().toString()); // Blood Group
ps.setString(14, aadhaarField.getText());           // Aadhaar
ps.setString(15, admissionNoField.getText());       // Admission No
ps.setString(16, yearBox.getSelectedItem().toString());  // Year
ps.setString(17, semBox.getSelectedItem().toString());  // Sem
ByteArrayOutputStream baos = new ByteArrayOutputStream();
if (studentImage == null) {
   // JOptionPane.showMessageDialog(f, "Please select an image first.");
    return;
}
ImageIO.write(studentImage, "jpg", baos);
byte[] imageBytes = baos.toByteArray();
ps.setBytes(18, imageBytes);  // Assuming image is the 18th field
ps.executeUpdate();
JOptionPane.showMessageDialog(null, "Student data inserted successfully.");
tf6.setText("");
tf7.setText("");
tf8.setText("");
dobChooser.setDate(null);
cb1.setSelectedItem(null);
ta1.setText("");
tf10.setText("");
tf11.setText("");
tf12.setText("");
cb2.setSelectedItem(null);
cb3.setSelectedItem(null);
check1.setSelected(false);
check2.setSelected(false);
blgf.setSelectedItem(null);
aadhaarField.setText("");
admissionNoField.setText("");
yearBox.setSelectedItem(null);
semBox.setSelectedItem(null);
imageLabel.setIcon(null); // to clear the image

} catch(Exception ex) {
ex.printStackTrace();
JOptionPane.showMessageDialog(f, "Error saving student data: " + ex.getMessage());
}
}

try {
    String sql = "UPDATE stuform SET NAME=?, FNAME=?, MNAME=?, DOB=?, GENDER=?, ADDRESS=?, PHNO1=?, PHNO2=?, MAIL=?, "
               + "BRANCH=?, DEPT=?, MOC=?, BG=?, ADNO=?, YEAR=?, SEM=?, PHOTO=? WHERE ANO=?";
    PreparedStatement ps = con.prepareStatement(sql);

    ps.setString(1, p7tf6.getText());
    ps.setString(2, p7tf7.getText());
    ps.setString(3, p7tf8.getText());
    ps.setString(4, dobChooser1.getDateFormatString()); // or convert date properly if needed
    ps.setString(5, p7cb1.getSelectedItem().toString());
    ps.setString(6, p7ta1.getText());
    ps.setString(7, p7tf10.getText());
    ps.setString(8, p7tf11.getText());
    ps.setString(9, p7tf12.getText());
    ps.setString(10, p7cb2.getSelectedItem().toString());
    ps.setString(11, p7cb3.getSelectedItem().toString());
    ps.setString(12, p7check1.isSelected() ? "Hosteller" : "Dayscholar");
    ps.setString(13, p7blgf.getSelectedItem().toString());
    ps.setString(14, aadhaarField2.getText());
    ps.setInt(15, Integer.parseInt(yearBox2.getSelectedItem().toString()));
    ps.setInt(16, Integer.parseInt(semBox2.getSelectedItem().toString()));

    ByteArrayOutputStream baos = new ByteArrayOutputStream();
if (studentImage == null) {
    //JOptionPane.showMessageDialog(f, "Please select an image first.");
    return;
}
ImageIO.write(studentImage, "jpg", baos);
    byte[] imageBytes = baos.toByteArray();
    ps.setBytes(17, imageBytes);



    ps.setLong(18, Long.parseLong(admissionNoField2.getText())); // ADNO in WHERE

    int result = ps.executeUpdate();
    if (result > 0) {
        JOptionPane.showMessageDialog(null, "Updated Successfully!");
    } else {
        JOptionPane.showMessageDialog(null, "Update failed. Check Admission No.");
    }

} catch (SQLException | IOException ex) {
    ex.printStackTrace();
    JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
}





if(e.getSource()==p9b1)
{

try {
    String sql = "insert into fees values(?,?,?,?,?,?,?)";
    PreparedStatement ps = con.prepareStatement(sql);

    ps.setString(1, p9tf1.getText());
    ps.setString(2, p9tf2.getText());
    ps.setString(3, p9cb1.getSelectedItem().toString());
    ps.setString(4, p9tf3.getText());
    ps.setString(5, p9cb2.getSelectedItem().toString());
    ps.setString(6, p9cb3.getSelectedItem().toString());
    ps.setString(7, "10000");
    int result = ps.executeUpdate();
    if (result > 0) {
        JOptionPane.showMessageDialog(null, "Calculated Fees:");
    } else {
        JOptionPane.showMessageDialog(null, "Something went wrong");
    }
System.out.println("Values:");
System.out.println(p9tf1.getText());
System.out.println(p9tf2.getText());
System.out.println(p9cb1.getSelectedItem());
System.out.println(p9tf3.getText());
System.out.println(p9cb2.getSelectedItem());
System.out.println(p9cb3.getSelectedItem());


} catch (SQLException ex) {
    ex.printStackTrace();
    JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
}
}




}
public static void main(String args[])
{
new ft3();
}}