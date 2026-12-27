//javac -cp ".;D:\jdk1.8.0_112\ojdbc8.jar" ft2.java
//java -cp ".;D:\jdk1.8.0_112\ojdbc8.jar" ft2

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.table.*;
import java.io.*;
public class ft2 implements ActionListener
{
static Connection con;
JFrame f;
JPanel p1,p2,p3,p4,p5,p6,txt;
JLabel l,l1,l2,p3l1,p3l3,p3l4,p3l5,p3l6,p3l7,p3l8,p3l9,p3l10,p4l1,p4l2,p4l3,p4l4,p4l5,p4l6,photoLabel;
JTextField tf1,p3t1,p3t4,p3t5,p3t6,p3t7,p3t8,p3t10,p4t1,p4t2,p4t3,p4t6,searchtf1,searchtf2;
JButton b1,b2,b3,b4,b5,b6,b7,b8,b9,browseBtn,search1,delete1,search2,delete2,img,back1,back2,sh,hi;
File photoFile = null; 
JMenuBar mb; 
JMenu view;
JMenuItem stu,sta; 
JScrollPane sp1,sp2;
DefaultTableModel stud,staff;
JTable t1,t2;
JComboBox cb,cb0,cb1,cb2;
JPasswordField tf2;
public ft2()
{
f=new JFrame();
p1=new JPanel();

Font fo=new Font("Cambria",Font.BOLD,25);
l=new JLabel("User Login");
l.setFont(fo);
l.setBounds(200,120,170,25);

Font fo1=new Font("Cambria",Font.BOLD,17);


l1=new JLabel("Username");
l1.setBounds(140,200,120,25);
l2=new JLabel("Password");
l2.setBounds(140,250,120,25);

l1.setFont(fo1);
l2.setFont(fo1);

tf1=new JTextField();
tf1.setBounds(270,200,125,25);

tf2=new JPasswordField();
tf2.setBounds(270,250,125,25);

b1=new JButton("Login");
b1.setBounds(210,350,100,25);
b1.addActionListener(this);

b1.setFont(fo1);

p1.add(l);
p1.add(l1);
p1.add(tf1);
p1.add(l2);
p1.add(tf2);
p1.add(b1);
p1.setBounds(140,150,600,600);
f.add(p1);
p1.setLayout(null);
p1.setSize(500,500);
p1.setVisible(true);

p2=new JPanel();
b2=new JButton("Student");
b3=new JButton("Staff");
b4=new JButton("View");
b5=new JButton("Back");
b6=new JButton("Save");
b7=new JButton("Back");
b8=new JButton("Save");
b9=new JButton("Back");
hi=new JButton("Hide");

b2.addActionListener(this);
b3.addActionListener(this);
b4.addActionListener(this);
b5.addActionListener(this);
b6.addActionListener(this);
b7.addActionListener(this);
b8.addActionListener(this);
b9.addActionListener(this);
hi.addActionListener(this);

b2.setBounds(100,100,100,25);
b3.setBounds(100,200,100,25);
b4.setBounds(100,300,100,25);
b5.setBounds(100,400,100,25);


p2.add(b2);
p2.add(b3);
p2.add(b4);
p2.add(b5);
p2.setBounds(150,150,500,500);
f.add(p2);
p2.setLayout(null);
p2.setSize(500,500);
p2.setVisible(false);

p3=new JPanel();
p3l1=new JLabel("Name");
p3l3=new JLabel("Department");
p3l4=new JLabel("Age");
p3l5=new JLabel("FatherName");
p3l6=new JLabel("MotherName");
p3l7=new JLabel("Address");
p3l8=new JLabel("Phone no");
p3l9=new JLabel("Gender");
p3l10=new JLabel("Batch");


p3t1=new JTextField(10);
String dep0[]={"B.E","B.Tech"};
cb=new JComboBox(dep0); 
p3t4=new JTextField(10);
p3t5=new JTextField(10);
p3t6=new JTextField(10);
p3t7=new JTextField(10);
p3t8=new JTextField(10);
String gen0[]={"Male","Female","Other"};
cb0=new JComboBox(gen0); 
p3t10=new JTextField(10);

browseBtn = new JButton("Browse Photo");
photoLabel = new JLabel("No file selected");
browseBtn.addActionListener(this);




p3.add(p3l1);
p3.add(p3t1);
p3.add(p3l3);
p3.add(cb);
p3.add(p3l4);
p3.add(p3t4);
p3.add(p3l5);
p3.add(p3t5);
p3.add(p3l6);
p3.add(p3t6);
p3.add(p3l7);
p3.add(p3t7);
p3.add(p3l8);
p3.add(p3t8);
p3.add(p3l9);
p3.add(cb0);
p3.add(p3l10);
p3.add(p3t10);
p3.add(browseBtn);
p3.add(photoLabel);
p3.add(b6);
p3.add(b7);

p3.setBounds(150,150,500,500);
f.add(p3);
p3.setLayout(new FlowLayout());
p3.setSize(500,500);
p3.setVisible(false);

p4=new JPanel();
p4l1=new JLabel("Name");
p4l2=new JLabel("Age");
p4l3=new JLabel("Gender");
p4l4=new JLabel("Adress");
p4l5=new JLabel("Dept");
p4l6=new JLabel("Qualification");

p4t1=new JTextField(10);
p4t2=new JTextField(10);
p4t3=new JTextField(10);
String gen[]={"Male","Female","Other"};
cb1=new JComboBox(gen);
String dep[]={"B.E","B.Tech","M.E","M.Tech","Others"} ;
cb2=new JComboBox(dep); 
p4t6=new JTextField(10);

p4.add(p4l1);
p4.add(p4t1);
p4.add(p4l2);
p4.add(p4t2);
p4.add(p4l3);
p4.add(cb1);
p4.add(p4l4);
p4.add(p4t3);
p4.add(p4l5);
p4.add(cb2);
p4.add(p4l6);
p4.add(p4t6);
p4.add(b8);
p4.add(b9);

p4.setBounds(150,150,500,500);
f.add(p4);
p4.setLayout(new FlowLayout());
p4.setSize(500,500);
p4.setVisible(false);



String column[]={"Name","Dept","Age","Father's Name","Mother's Name","Address","Phone no","Batch","Gender"};
stud = new DefaultTableModel(column, 0); 
stud.setRowCount(0);

searchtf1=new JTextField(10);
search1=new JButton("Search");
delete1=new JButton("Delete");
back1=new JButton("Back");
img=new JButton("Image");
t1 = new JTable(stud);
sp1 = new JScrollPane(t1);
sp1.setPreferredSize(new Dimension(800, 500));




String[] staffColumns = {"Name", "Age", "Gender", "Address", "Department", "Qualification"};
staff = new DefaultTableModel(staffColumns, 30);
staff.setRowCount(0);

searchtf2=new JTextField(10);
search2=new JButton("Search");
delete2=new JButton("Delete");
back2=new JButton("Back");
search1.addActionListener(this);
delete1.addActionListener(this);
search2.addActionListener(this);
delete2.addActionListener(this);
img.addActionListener(this);
back1.addActionListener(this);
back2.addActionListener(this);

t2 = new JTable(staff);
sp2 = new JScrollPane(t2);
sp2.setPreferredSize(new Dimension(800, 500));

mb=new JMenuBar(); 
view=new JMenu("View"); 
stu=new JMenuItem("Student");
sta=new JMenuItem("Staff");
stu.addActionListener(this);
sta.addActionListener(this);

mb.add(view);
view.add(stu);
view.add(sta);
p5=new JPanel();



p5.setSize(800,700);
p5.setVisible(false);
f.add(p5);

p6=new JPanel();
p6.setSize(800,700);
p6.setVisible(false);
f.add(p6);

p1.setBackground(Color.cyan);
p2.setBackground(new Color(235,225,255));
p3.setBackground(new Color(255,235,238));
p4.setBackground(new Color(64,224,208));
p5.setBackground(Color.pink);
p6.setBackground(Color.pink);
f.getContentPane().setBackground(Color.gray);


txt=new JPanel();
txt.setSize(800,700);
txt.setVisible(false);
f.add(txt);



f.setLayout(null);
f.setSize(800,800);
f.setVisible(true);
f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
}
public void actionPerformed(ActionEvent e)
{
String user = tf1.getText().trim();
String pass = tf2.getText().trim();

if(e.getSource()==b1)
{
try {
String query = "SELECT * FROM jdbc1 WHERE username='" + user + "' AND password='" + pass + "'";
Statement stmt = con.createStatement();
ResultSet rs = stmt.executeQuery(query);
if (rs.next()) {
JOptionPane.showMessageDialog(f, "Login Successful!");
p1.setVisible(false);
p2.setVisible(true);

tf1.setText(" ");
tf2.setText("");
} 
else {
JOptionPane.showMessageDialog(f, "Invalid Username or Password!");
}
}catch (SQLException ex) {
ex.printStackTrace();
}
}
if(e.getSource()==b2)
{
p2.setVisible(false);
p3.setVisible(true);

}
if (e.getSource() == browseBtn) {
JFileChooser fileChooser = new JFileChooser();
int option = fileChooser.showOpenDialog(f);
if (option == JFileChooser.APPROVE_OPTION) {
photoFile = fileChooser.getSelectedFile();
photoLabel.setText(photoFile.getName());
    }
}


if(e.getSource()==b3)
{
p2.setVisible(false);
p4.setVisible(true);
}

if(e.getSource()==b4)
{
f.setJMenuBar(mb); 

p2.setVisible(false);


}
if(e.getSource() == stu) {
try 
{
Statement stmt = con.createStatement();
ResultSet rs = stmt.executeQuery("SELECT * FROM stud");
stud.setRowCount(0); // Clear existing data
while(rs.next()) {
Object[] row = {
                rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4),
                rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
                rs.getString(9) };
stud.addRow(row);
}
} catch(Exception ex) {
ex.printStackTrace();
 }
p6.setVisible(false);
p5.add(searchtf1);
p5.add(search1);
p5.add(delete1);
p5.add(img);
p5.add(back1);
p5.add(sp1);
p5.setVisible(true);
}



if(e.getSource()==search1)
{
String str1=searchtf1.getText();
try {
PreparedStatement ps = con.prepareStatement("SELECT * FROM stud WHERE name= ?");
ps.setString(1, str1);
ResultSet rs = ps.executeQuery();
stud.setRowCount(0); 
while(rs.next()) {
Object[] row = {
                rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4),
                rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8),
                rs.getString(9)};
stud.addRow(row);
}
 } catch(Exception ex) {
ex.printStackTrace();
}
}


if(e.getSource()==delete1)
{
String str1 = searchtf1.getText();
try {
PreparedStatement ps = con.prepareStatement("DELETE FROM stud WHERE name = ?");
ps.setString(1, str1);
ps.executeUpdate();

JOptionPane.showMessageDialog(f, str1+" record deleted successfully!");
stud.setRowCount(0);  
} catch(Exception ex) {
ex.printStackTrace();
JOptionPane.showMessageDialog(f, "Error deleting staff data: " + ex.getMessage());
}
}


if (e.getSource() == img) {
int selectedRow = t1.getSelectedRow();
if (selectedRow == -1) {
JOptionPane.showMessageDialog(f, "Please select a row first.");
return;
}

String name = (String) t1.getValueAt(selectedRow, 0); 
try {
PreparedStatement ps = con.prepareStatement("SELECT photo FROM stud WHERE name = ?");
ps.setString(1, name);
ResultSet rs = ps.executeQuery();
if (rs.next()) {
Blob blob = rs.getBlob("photo");
if (blob != null) {
InputStream in = blob.getBinaryStream();
ByteArrayOutputStream out = new ByteArrayOutputStream();
byte[] buffer = new byte[4096];
int n = -1;
while ((n = in.read(buffer)) != -1) {
out.write(buffer, 0, n);
}
in.close();
out.close();

byte[] imageBytes = out.toByteArray();
ImageIcon imageIcon = new ImageIcon(imageBytes);
Image scaledImage = imageIcon.getImage().getScaledInstance(300, 300, Image.SCALE_SMOOTH);
JLabel imgLabel = new JLabel(new ImageIcon(scaledImage));
JOptionPane.showMessageDialog(f, imgLabel, "Student Photo", JOptionPane.PLAIN_MESSAGE);
} else {
JOptionPane.showMessageDialog(f, "No photo found for the selected student.");
}
}
} catch (Exception ex) {
ex.printStackTrace();
JOptionPane.showMessageDialog(f, "Error displaying image: " + ex.getMessage());
}
}
if(e.getSource()==back1)
{
p5.setVisible(false);
p2.setVisible(true);
}


if (e.getSource() == sta) {
try {
Statement stmt = con.createStatement();
ResultSet rs = stmt.executeQuery("SELECT * FROM staff");
staff.setRowCount(0); 
while(rs.next()) {
Object[] row = {rs.getString(1), rs.getString(2), rs.getString(3),rs.getString(4), rs.getString(5), rs.getString(6)};
staff.addRow(row);
}
} catch(Exception ex) {
ex.printStackTrace();
}
p5.setVisible(false);
p6.add(searchtf2);
p6.add(search2);
p6.add(delete2);
p6.add(back2);
p6.add(sp2);        
p6.setVisible(true);
}

if(e.getSource()==search2)
{
String str2 = searchtf2.getText();
try {
PreparedStatement ps = con.prepareStatement("SELECT * FROM staff WHERE name = ?");
ps.setString(1, str2);
ResultSet rs = ps.executeQuery();
staff.setRowCount(0); 
while(rs.next()) {
Object[] row = {rs.getString(1), rs.getString(2), rs.getString(3),rs.getString(4), rs.getString(5), rs.getString(6)};
staff.addRow(row);
}
} catch(Exception ex) {
ex.printStackTrace();
}
}

if(e.getSource()==delete2)
{
String str4 = searchtf2.getText();
try {
PreparedStatement ps = con.prepareStatement("DELETE FROM staff WHERE name = ?");
ps.setString(1, str4);
ps.executeUpdate();

JOptionPane.showMessageDialog(f, str4+" record deleted successfully!");
staff.setRowCount(0);  
} catch(Exception ex) {
ex.printStackTrace();
JOptionPane.showMessageDialog(f, "Error deleting staff data: " + ex.getMessage());
}
}
if(e.getSource()==back2)
{
p6.setVisible(false);
p2.setVisible(true);
}


if(e.getSource()==b5)
{
p2.setVisible(false);
p1.setVisible(true);
}

if(e.getSource()==b6)
{
try {
String sql = "INSERT INTO stud VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
PreparedStatement ps = con.prepareStatement(sql);

ps.setString(1, p3t1.getText());        
ps.setString(2, cb.getSelectedItem().toString());
ps.setString(3, p3t4.getText());         
ps.setString(4, p3t5.getText());         
ps.setString(5, p3t6.getText());         
ps.setString(6, p3t7.getText());        
ps.setString(7, p3t8.getText());         
ps.setString(8, p3t10.getText());       
ps.setString(9, cb0.getSelectedItem().toString()); 

if (photoFile != null) {
FileInputStream fis = new FileInputStream(photoFile);
ps.setBinaryStream(10, fis, (int) photoFile.length());
} else {
ps.setNull(10, java.sql.Types.BLOB); 
}

ps.executeUpdate();
JOptionPane.showMessageDialog(f, "Student Data Saved Successfully");

p3t1.setText(" ");
p3t4.setText(" ");
p3t5.setText(" ");
p3t6.setText(" ");
p3t7.setText(" ");
p3t8.setText(" ");
p3t10.setText(" ");

} catch(Exception ex) {
ex.printStackTrace();
JOptionPane.showMessageDialog(f, "Error saving student data: " + ex.getMessage());
}
}

if(e.getSource()==b7)
{
p3.setVisible(false);
p2.setVisible(true);
}

if(e.getSource() == b8) {
try {
String sql = "INSERT INTO staff VALUES (?, ?, ?, ?, ?, ?)";
PreparedStatement ps = con.prepareStatement(sql);
ps.setString(1, p4t1.getText());              
ps.setString(2, p4t2.getText());               
ps.setString(3, cb1.getSelectedItem().toString()); 
ps.setString(4, p4t3.getText());               
ps.setString(5, cb2.getSelectedItem().toString()); 
ps.setString(6, p4t6.getText());               
ps.executeUpdate();
JOptionPane.showMessageDialog(f, "Staff Data Saved Successfully");


p4t1.setText(" ");
p4t2.setText(" ");
p4t3.setText(" ");
p4t6.setText(" ");


} catch(Exception ex) {
ex.printStackTrace();
JOptionPane.showMessageDialog(f, "Error saving staff data: " + ex.getMessage());
}
}


if(e.getSource()==b9)
{
p4.setVisible(false);
p2.setVisible(true);
}


}
public static void main(String[] args) 
{
try
{
con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "kumaran", "12345");
con.setAutoCommit(true);
if(con!=null)
{
System.out.println("Connected Successfully!!!");
}
}catch(Exception e)
{
System.out.println(e);
}
new ft2();
}
}
