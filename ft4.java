//javac -cp ".;D:\jdk1.8.0_112\ojdbc8.jar" ft4.java


import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
import javax.swing.table.*;

public class ft4 implements ActionListener
{
Connection con;
Statement stmt;
JFrame f;
JPanel temppanel, p1,p2,p3,p4;
JLabel main, image, image1,image2,image3,image4,ad, l1, l2,admin,ice,flavour,qty,pl1,pl2,pl3,pl4,pl5,pl6,pl7,pl8,pl9,pl10,pl11,pl12,al1,al2,id,shadow4,main4;
JTextField tf1,tf2,tf3,tf4,tf5;
JPasswordField pf1,pf2;
JButton b,b1,b2,b3,b4,b5,b6,b7,find,total,back,profit,back2;
JComboBox cb1,cb2;
JCheckBox ch1,ch2,ch3,ch4,ch5,ch6,ch7,ch8,ch9,ch10,ch11,ch12,ch13,ch14,ch15,ch16,ch17,ch18,ch19,ch20,ch21,ch22,ch23,ch24,ch25,ch26,ch27,ch28,ch29,ch30,ch31,ch32,ch33,ch34,ch35,ch36;
    JTable table,table2;
    DefaultTableModel model,model2;
    JScrollPane scrollPane,scrollPane2;
Font labelFont;
public ft4() {
try {

Class.forName("oracle.jdbc.driver.OracleDriver");
con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "kumaran", "12345");
stmt = con.createStatement();
if (con != null) {
System.out.println("Connected Successfully!!!");
 }
 } catch (Exception e) {
e.printStackTrace();
}

f = new JFrame();
temppanel = new JPanel();
temppanel.setBounds(0, 0, 1950, 1080);
temppanel.setLayout(null);

ImageIcon originalIcon = new ImageIcon("D:/jdk1.8.0_112/bin/hprzmo6o.png");
Image scaledImage = originalIcon.getImage().getScaledInstance(1950, 1080, Image.SCALE_SMOOTH);
ImageIcon i = new ImageIcon(scaledImage);
image = new JLabel(i);
image.setBounds(0, 0, 1950, 1080);
image.setLayout(null); // so we can add components on top

JLabel shadow = new JLabel("THE ICECREAM PALACE & DESSERT BOUTIQUE", SwingConstants.CENTER);
shadow.setFont(new Font("Serif", Font.BOLD| Font.ITALIC, 42));
shadow.setBounds(2, 52, 1950, 80);  // slight offset for shadow

main = new JLabel("THE ICECREAM PALACE & DESSERT BOUTIQUE", SwingConstants.CENTER);
main.setFont(new Font("Serif", Font.BOLD| Font.ITALIC, 42));
main.setBounds(0, 50, 1950, 80);
//main.setForeground(new Color(101, 67, 33)); // Chocolate brown
shadow.setForeground(Color.BLACK); // Cornsilk (cream)

image.add(shadow);
//image.add(main);


ad = new JLabel("CUSTOMER LOGIN");
l1 = new JLabel("Username");
l2 = new JLabel("Password");

labelFont = new Font("Calibri", Font.BOLD, 22);
Font labelFont1 = new Font("Calibri",Font.PLAIN, 22); 
Font labelFont2 = new Font("Serif", Font.BOLD, 30);
ad.setFont(labelFont2);
l1.setFont(labelFont);
l2.setFont(labelFont);

tf1 = new JTextField(10);
pf1 = new JPasswordField();

b = new JButton("Login");
b.setFont(labelFont);

ad.setBounds(770, 390, 300, 30);
l1.setBounds(737, 520, 150, 30);
tf1.setBounds(887, 520, 200, 30);
l2.setBounds(737, 600, 150, 30);
pf1.setBounds(887, 600, 200, 30);
b.setBounds(850, 705, 100, 30);
b.addActionListener(this);

admin = new JLabel("Click here for admin login..");
admin.setFont(labelFont1);
admin.setForeground(Color.BLUE); 
admin.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)); 
admin.setBounds(737,825,300,30); 


image.add(ad);
image.add(l1);
image.add(tf1);
image.add(l2);
image.add(pf1);
image.add(b);
image.add(admin);
temppanel.add(image);
f.add(temppanel);



al1=new JLabel("Username");
al2=new JLabel("Password");
id=new JLabel("Staff_id");
tf3=new JTextField(10);
pf2 = new JPasswordField();
tf4=new JTextField(10);
b6=new JButton("Login");
b7=new JButton("Back");
b6.addActionListener(this);
b7.addActionListener(this);

al1.setFont(labelFont);
al2.setFont(labelFont);
id.setFont(labelFont);
b6.setFont(labelFont);
b7.setFont(labelFont);
admin.addMouseListener(new MouseAdapter() 
{
public void mouseClicked(MouseEvent e) {
JOptionPane.showMessageDialog(f, "Welcome to Admin login!");
ad.setText("     ADMIN LOGIN");
ad.setBounds(770, 390, 300, 30);
al1.setBounds(737, 520, 150, 30);
tf3.setBounds(887, 520, 200, 30);
al2.setBounds(737, 600, 150, 30);
pf2.setBounds(887, 600, 200, 30);
id.setBounds(737, 680, 150, 30);
tf4.setBounds(887, 680, 200, 30);
b6.setBounds(780, 805, 100, 30);
b7.setBounds(930, 805, 100, 30);
admin.setText("");
admin.setBounds(600, 795, 100, 30); 
image.remove(l1);
image.remove(tf1);
image.remove(l2);
image.remove(pf1);
image.remove(b);
image.repaint();
image.add(al1);
image.add(tf3);
image.add(al2);
image.add(pf2);
image.add(id);
image.add(tf4);
image.add(b6);
image.add(b7); 
}});



p1 = new JPanel();
ImageIcon originalIcon1 = new ImageIcon("ice4.jpg");
Image scaledImage1= originalIcon1.getImage().getScaledInstance(1950, 1080, Image.SCALE_SMOOTH);
ImageIcon i1 = new ImageIcon(scaledImage1);
image1 = new JLabel(i1);
image1.setBounds(0, 0, 1950, 1080);

ice=new JLabel("Ice Cream");
String icec[]={"Cup ice", "Cone ice","Kulfi","Ice cream sandwich","Roll ice cream","Ice cream cake"}; 
cb1=new JComboBox(icec); 
flavour=new JLabel("Flavour");
String fla[]={"Vannila", "Chocolate","Butterscotch","Strawberry","Mango","Blueberry","BrownieBatter","Pineapple"}; 
cb2=new JComboBox(fla); 
qty=new JLabel("Quantity");
tf2=new JTextField(10);
b1=new JButton("Next");
b1.addActionListener(this);
ice.setFont(labelFont);
flavour.setFont(labelFont);
qty.setFont(labelFont);
b1.setFont(labelFont);



JLabel shadow1 = new JLabel("THE ICECREAM PALACE & DESSERT BOUTIQUE", SwingConstants.CENTER);
shadow1.setFont(new Font("Serif", Font.BOLD | Font.ITALIC, 42));
shadow1.setForeground(Color.BLACK);
shadow1.setBounds(2, 52, 1950, 80);

JLabel main1 = new JLabel("THE ICECREAM PALACE & DESSERT BOUTIQUE", SwingConstants.CENTER);
main1.setFont(new Font("Serif", Font.BOLD | Font.ITALIC, 42));
main1.setForeground(new Color(255, 215, 0)); // Gold
main1.setBounds(0, 50, 1950, 80);

image1.add(shadow1);
image1.add(main1);


ice.setBounds(730, 300, 150, 30);       // label
cb1.setBounds(910, 300, 200, 30);       // combo box

flavour.setBounds(730, 380, 150, 30);   // label
cb2.setBounds(910, 380, 200, 30);       // combo box

qty.setBounds(730, 460, 150, 30);       // label
tf2.setBounds(910, 460, 200, 30);       // text field

b1.setBounds(800, 550, 100, 30); 
b1.addActionListener(this); 

b2 = new JButton("Back");
b2.setFont(labelFont);
b2.setBounds(930, 550, 100, 30);  // Back button (left side)
b2.addActionListener(this); 

image1.add(ice);
image1.add(cb1);
image1.add(flavour);
image1.add(cb2);
image1.add(qty);
image1.add(tf2);
image1.add(b1);
image1.add(b2);

p1.setBounds(0, 0, 1950, 1080);
p1.setLayout(null);
p1.add(image1);
p1.setVisible(false);
f.add(p1);



p2= new JPanel();


JLabel shadow2 = new JLabel("THE ICECREAM PALACE & DESSERT BOUTIQUE", SwingConstants.CENTER);
shadow2.setFont(new Font("Serif", Font.BOLD| Font.ITALIC, 42));
shadow2.setBounds(2, 52, 1950, 80);  // slight offset for shadow

JLabel main2 = new JLabel("THE ICECREAM PALACE & DESSERT BOUTIQUE", SwingConstants.CENTER);
main2.setFont(new Font("Serif", Font.BOLD| Font.ITALIC, 42));
main2.setBounds(0, 50, 1950, 80);
shadow2.setForeground(new Color(101, 67, 33)); // Chocolate brown
main2.setForeground(new Color(255, 248, 220)); // Cornsilk (cream)



ImageIcon originalIcon2 = new ImageIcon("ice1.jpg");
Image scaledImage2= originalIcon2.getImage().getScaledInstance(1950, 1080, Image.SCALE_SMOOTH);
ImageIcon i2 = new ImageIcon(scaledImage2);
image2 = new JLabel(i2);
image2.setBounds(0, 0, 1950, 1080);

image2.add(shadow2);
image2.add(main2);

//cup ice
ch1=new JCheckBox("Choco Chips");
ch2=new JCheckBox("Sprinklers");
ch3=new JCheckBox("Nuts");
ch4=new JCheckBox("Caramel syrup");
ch5=new JCheckBox("Fudge sauce");
ch6=new JCheckBox("Marshmallows");

ch1.setBounds(300, 330, 200, 30);
ch2.setBounds(300, 400, 200, 30);
ch3.setBounds(300, 470, 200, 30);
ch4.setBounds(730, 330, 200, 30);
ch5.setBounds(730, 400, 200, 30);
ch6.setBounds(730, 470, 200, 30);



//cone
ch7=new JCheckBox("Chocolate dip");
ch8=new JCheckBox("Crushed nuts");
ch9=new JCheckBox("Sprinklers");
ch10=new JCheckBox("Cookie crumbs");
ch11=new JCheckBox("Wafers");
ch12=new JCheckBox("Honey drizzle");

ch7.setBounds(300, 330, 200, 30);
ch8.setBounds(300, 400, 200, 30);
ch9.setBounds(300, 470, 200, 30);
ch10.setBounds(730, 330, 200, 30);
ch11.setBounds(730, 400, 200, 30);
ch12.setBounds(730, 470, 200, 30);


//kulfi
ch13=new JCheckBox("Pistachio");
ch14=new JCheckBox("Saffron syrup");
ch15=new JCheckBox("Almond flakes");
ch16=new JCheckBox("Cashew Bits");
ch17=new JCheckBox("Rose syrup");
ch18=new JCheckBox("Cardamon Powder");

ch13.setBounds(300, 330, 200, 30);
ch14.setBounds(300, 400, 200, 30);
ch15.setBounds(300, 470, 200, 30);
ch16.setBounds(730, 330, 200, 30);
ch17.setBounds(730, 400, 200, 30);
ch18.setBounds(730, 470, 200, 30);


//ice cream sandwich
ch19=new JCheckBox("Chocolate Drizzle");
ch20=new JCheckBox("Powered sugar");
ch21=new JCheckBox("Crushed cookies");
ch22=new JCheckBox("Peanut Butter Drizzle");
ch23=new JCheckBox("Toffee Bits");
ch24=new JCheckBox("Caramel crunch");

ch19.setBounds(300, 330, 200, 30);
ch20.setBounds(300, 400, 200, 30);
ch21.setBounds(300, 470, 200, 30);
ch22.setBounds(730, 330, 200, 30);
ch23.setBounds(730, 400, 200, 30);
ch24.setBounds(730, 470, 200, 30);


//roll ice cream
ch25=new JCheckBox("Fruit pieces");
ch26=new JCheckBox("Oreo crumbs");
ch27=new JCheckBox("Honey");
ch28=new JCheckBox("Gummy Bears");
ch29=new JCheckBox("Jelly cubes");
ch30=new JCheckBox("Choco sauce");

ch25.setBounds(300, 330, 200, 30);
ch26.setBounds(300, 400, 200, 30);
ch27.setBounds(300, 470, 200, 30);
ch28.setBounds(730, 330, 200, 30);
ch29.setBounds(730, 400, 200, 30);
ch30.setBounds(730, 470, 200, 30);


//ice cream cake
ch31=new JCheckBox("Strawberry slices");
ch32=new JCheckBox("Chocolate shavings");
ch33=new JCheckBox("Cherries");
ch34=new JCheckBox("Rainbow Sprinkles");
ch35=new JCheckBox("Whipped cream");
ch36=new JCheckBox("Edible glitter");

ch31.setBounds(300, 330, 200, 30);
ch32.setBounds(300, 400, 200, 30);
ch33.setBounds(300, 470, 200, 30);
ch34.setBounds(730, 330, 200, 30);
ch35.setBounds(730, 400, 200, 30);
ch36.setBounds(730, 470, 200, 30);


ch1.setFont(labelFont);
ch2.setFont(labelFont);
ch3.setFont(labelFont);
ch4.setFont(labelFont);
ch5.setFont(labelFont);
ch6.setFont(labelFont);
ch7.setFont(labelFont);
ch8.setFont(labelFont);
ch9.setFont(labelFont);
ch10.setFont(labelFont);
ch11.setFont(labelFont);
ch12.setFont(labelFont);
ch13.setFont(labelFont);
ch14.setFont(labelFont);
ch15.setFont(labelFont);
ch16.setFont(labelFont);
ch17.setFont(labelFont);
ch18.setFont(labelFont);
ch19.setFont(labelFont);
ch20.setFont(labelFont);
ch21.setFont(labelFont);
ch22.setFont(labelFont);
ch23.setFont(labelFont);
ch24.setFont(labelFont);
ch25.setFont(labelFont);
ch26.setFont(labelFont);
ch27.setFont(labelFont);
ch28.setFont(labelFont);
ch29.setFont(labelFont);
ch30.setFont(labelFont);
ch31.setFont(labelFont);
ch32.setFont(labelFont);
ch33.setFont(labelFont);
ch34.setFont(labelFont);
ch35.setFont(labelFont);
ch36.setFont(labelFont);

JLabel tl=new JLabel("Choose the Toppings");
tl.setBounds(300, 250, 300, 40);
tl.setFont(labelFont2);

b3=new JButton("Order");
b4=new JButton("Back");
b3.addActionListener(this);
b4.addActionListener(this);
b3.setFont(labelFont);
b3.setBounds(420, 620, 100, 30);
b4.setFont(labelFont);
b4.setBounds(650, 620, 100, 30);

image2.add(tl);
image2.add(ch1);
image2.add(ch2);
image2.add(ch3);
image2.add(ch4);
image2.add(ch5);
image2.add(ch6);
image2.add(ch7);
image2.add(ch8);
image2.add(ch9);
image2.add(ch10);
image2.add(ch11);
image2.add(ch12);
image2.add(ch13);
image2.add(ch14);
image2.add(ch15);
image2.add(ch16);
image2.add(ch17);
image2.add(ch18);
image2.add(ch19);
image2.add(ch20);
image2.add(ch21);
image2.add(ch22);
image2.add(ch23);
image2.add(ch24);
image2.add(ch25);
image2.add(ch26);
image2.add(ch27);
image2.add(ch28);
image2.add(ch29);
image2.add(ch30);
image2.add(ch31);
image2.add(ch32);
image2.add(ch33);
image2.add(ch34);
image2.add(ch35);
image2.add(ch36);
image2.add(b3);
image2.add(b4);

p2.setBounds(0, 0, 1950, 1080);
p2.setLayout(null);
p2.add(image2);
p2.setVisible(false);
f.add(p2);


p3=new JPanel();

JLabel shadow3 = new JLabel("THE ICECREAM PALACE & DESSERT BOUTIQUE", SwingConstants.CENTER);
shadow3.setFont(new Font("Serif", Font.BOLD| Font.ITALIC, 42));
shadow3.setBounds(2, 52, 1950, 80);  // slight offset for shadow

JLabel main3 = new JLabel("THE ICECREAM PALACE & DESSERT BOUTIQUE", SwingConstants.CENTER);
main3.setFont(new Font("Serif", Font.BOLD| Font.ITALIC, 42));
main3.setBounds(0, 50, 1950, 80);
shadow3.setForeground(new Color(101, 67, 33)); // Chocolate brown
main3.setForeground(new Color(255, 248, 220)); // Cornsilk (cream)

ImageIcon originalIcon3= new ImageIcon("ice2.jpg");
Image scaledImage3= originalIcon3.getImage().getScaledInstance(1950, 1080, Image.SCALE_SMOOTH);
ImageIcon i3= new ImageIcon(scaledImage3);
image3 = new JLabel(i3);
image3.setBounds(0, 0, 1950, 1080);
b5=new JButton("Pay");
b5.addActionListener(this);
image3.add(shadow3);
image3.add(main3);

p3.setBounds(0, 0, 1950, 1080);
p3.setLayout(null);
p3.add(image3);

p3.setVisible(false);
f.add(p3);



p4=new JPanel();

 shadow4 = new JLabel("THE ICECREAM PALACE & DESSERT BOUTIQUE", SwingConstants.CENTER);
shadow4.setFont(new Font("Serif", Font.BOLD| Font.ITALIC, 42));
shadow4.setBounds(2, 52, 1950, 80);  // slight offset for shadow

main4 = new JLabel("THE ICECREAM PALACE & DESSERT BOUTIQUE", SwingConstants.CENTER);
main4.setFont(new Font("Serif", Font.BOLD| Font.ITALIC, 42));
main4.setBounds(0, 50, 1950, 80);
shadow4.setForeground(new Color(101, 67, 33)); // Chocolate brown
main4.setForeground(new Color(255, 248, 220)); // Cornsilk (cream)


ImageIcon originalIcon4= new ImageIcon("ice3.jpg");
Image scaledImage4= originalIcon3.getImage().getScaledInstance(1950, 1080, Image.SCALE_SMOOTH);
ImageIcon i4= new ImageIcon(scaledImage4);
image4 = new JLabel(i4);
image4.setBounds(0, 0, 1950, 1080);

image4.add(shadow4);
image4.add(main4);


find= new JButton("Search");
total= new JButton("Total");
back = new JButton("Back");

profit=new JButton("Profit");
back2=new JButton("Back");

find.setFont(labelFont);
total.setFont(labelFont);
back.setFont(labelFont);

profit.setFont(labelFont);
back2.setFont(labelFont);


find.addActionListener(this);
back.addActionListener(this);
total.addActionListener(this);

profit.addActionListener(this);
back2.addActionListener(this);

tf5=new JTextField(10);

find.setBounds(660, 850, 100, 30);
tf5.setBounds(760, 850, 250, 30);
total.setBounds(1010, 850, 100, 30);
profit.setBounds(1110, 850, 100, 30);

back.setBounds(1210, 850, 100, 30);
back2.setBounds(860, 850, 100, 30);

image4.add(find);
image4.add(tf5);
image4.add(total);
image4.add(profit);
image4.add(back);



model = new DefaultTableModel();
table = new JTable(model);
scrollPane = new JScrollPane(table);
table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
table.setFillsViewportHeight(true);
table.setRowHeight(30);
table.getTableHeader().setFont(labelFont);
table.setFont(new Font("Arial",Font.PLAIN,14));


scrollPane.setBounds(100, 200, 1700, 500);
image4.add(scrollPane);
p4.add(image4);


// Initialize second table for Profit button
model2 = new DefaultTableModel();
table2 = new JTable(model2);
scrollPane2 = new JScrollPane(table2);

table2.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
table2.setFillsViewportHeight(true);
table2.setRowHeight(30);
table2.getTableHeader().setFont(new Font("Calibri", Font.BOLD, 18));
table2.setFont(new Font("Arial", Font.PLAIN, 14));

// Position for the second table



p4.setSize(1950, 1080);
p4.setBounds(0, 0, 1950, 1080);
p4.setLayout(null);
p4.setVisible(false);
f.add(p4);


f.setLayout(null);
f.setSize(1950, 1080);
f.setVisible(true);
f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
}
public void actionPerformed(ActionEvent e)
{


String user = tf1.getText().trim();
String pass = pf1.getText().trim();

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
pf1.setText("");
temppanel.setVisible(false);
p1.setVisible(true);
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


if(e.getSource()==b1)
{
String str = cb1.getSelectedItem().toString();
String qtyText = tf2.getText().trim();
if(qtyText.isEmpty()) {
    JOptionPane.showMessageDialog(f, "Enter Quantity of Item.");
    return;
}

JCheckBox[] allToppings = {ch1,ch2,ch3,ch4,ch5,ch6,ch7,ch8,ch9,ch10,ch11,ch12,ch13,ch14,ch15,ch16,ch17,ch18,ch19,ch20,ch21,ch22,ch23,ch24,ch25,ch26,ch27,ch28,ch29,ch30,ch31,ch32,ch33,ch34,ch35,ch36};
for(JCheckBox c : allToppings){
c.setVisible(false);
}
ch1.setOpaque(false);
ch2.setOpaque(false);
ch3.setOpaque(false);
ch4.setOpaque(false);
ch5.setOpaque(false);
ch6.setOpaque(false);
ch7.setOpaque(false);
ch8.setOpaque(false);
ch9.setOpaque(false);
ch10.setOpaque(false);
ch11.setOpaque(false);
ch12.setOpaque(false);
ch13.setOpaque(false);
ch14.setOpaque(false);
ch15.setOpaque(false);
ch16.setOpaque(false);
ch17.setOpaque(false);
ch18.setOpaque(false);
ch19.setOpaque(false);
ch20.setOpaque(false);
ch21.setOpaque(false);
ch22.setOpaque(false);
ch23.setOpaque(false);
ch24.setOpaque(false);
ch25.setOpaque(false);
ch26.setOpaque(false);
ch27.setOpaque(false);
ch28.setOpaque(false);
ch29.setOpaque(false);
ch30.setOpaque(false);
ch31.setOpaque(false);
ch32.setOpaque(false);
ch33.setOpaque(false);
ch34.setOpaque(false);
ch35.setOpaque(false);
ch36.setOpaque(false);

ch1.setOpaque(false);
ch2.setOpaque(false);

switch(str) {
case "Cup ice":
ch1.setVisible(true); 
ch2.setVisible(true); 
ch3.setVisible(true); 
ch4.setVisible(true);
ch5.setVisible(true); 
ch6.setVisible(true); 

break;
case "Cone ice":
ch7.setVisible(true);
ch8.setVisible(true); 
ch9.setVisible(true); 
ch10.setVisible(true);
ch11.setVisible(true); 
ch12.setVisible(true); 

break;
case "Kulfi":
ch13.setVisible(true);
ch14.setVisible(true); 
ch15.setVisible(true); 
ch16.setVisible(true); 
ch17.setVisible(true);
ch18.setVisible(true); 

break;
case "Ice cream sandwich":
ch19.setVisible(true); 
ch20.setVisible(true); 
ch21.setVisible(true);
ch22.setVisible(true); 
ch23.setVisible(true); 
ch24.setVisible(true);

break;
case "Roll ice cream":
ch25.setVisible(true); 
ch26.setVisible(true); 
ch27.setVisible(true);
ch28.setVisible(true); 
ch29.setVisible(true); 
ch30.setVisible(true);

break;
case "Ice cream cake":
ch31.setVisible(true); 
ch32.setVisible(true); 
ch33.setVisible(true);
ch34.setVisible(true); 
ch35.setVisible(true); 
ch36.setVisible(true);

break;
}

p1.setVisible(false);
p2.setVisible(true);
}




if(e.getSource()==b2)
{
p1.setVisible(false);
temppanel.setVisible(true);
}


if(e.getSource() == b3) 
{
String username = tf1.getText();  // logged-in user
String iceType = cb1.getSelectedItem().toString();
String flavourType = cb2.getSelectedItem().toString();
int qty = Integer.parseInt(tf2.getText());
int basePrice = 0;


switch(iceType)
{
case "Cup ice": basePrice = 50; break;
case "Cone ice": basePrice = 60; break;
case "Kulfi": basePrice = 70; break;
case "Ice cream sandwich": basePrice = 80; break;
case "Roll ice cream": basePrice = 90; break;
case "Ice cream cake": basePrice = 120; break;
}

int toppingCount = 0;
StringBuilder selectedToppings = new StringBuilder();
JCheckBox[] allToppings = {
        ch1,ch2,ch3,ch4,ch5,ch6,ch7,ch8,ch9,ch10,ch11,ch12,ch13,ch14,ch15,ch16,
        ch17,ch18,ch19,ch20,ch21,ch22,ch23,ch24,ch25,ch26,ch27,ch28,ch29,ch30,
        ch31,ch32,ch33,ch34,ch35,ch36
    };

for(JCheckBox c : allToppings) {
if(c.isVisible() && c.isSelected()) {
toppingCount++;
selectedToppings.append(c.getText()).append(", ");
}
}

int totalPrice = (basePrice + (toppingCount * 10)) * qty;

try {
    con.setAutoCommit(false);

    // Check stock
    String checkStock = "SELECT stock_qty FROM icecream_stock WHERE item_name = ?";
    PreparedStatement psCheck = con.prepareStatement(checkStock);
    psCheck.setString(1, iceType);
    ResultSet rs = psCheck.executeQuery();

    int available = 0;
    if (rs.next()) {
        available = rs.getInt(1);
    }
    rs.close();
    psCheck.close();

    if (qty > available) {
        JOptionPane.showMessageDialog(f, 
            "Not enough stock! Available: " + available + " units. You requested: " + qty);
        con.rollback();   // Prevent any update
        con.setAutoCommit(true);
        return;           // Stop execution here
    }

    // Insert order
    String insertOrder = "INSERT INTO orders(username, ice, fla, qty, top, price) VALUES(?,?,?,?,?,?)";
    PreparedStatement psInsert = con.prepareStatement(insertOrder);
    psInsert.setString(1, username);
    psInsert.setString(2, iceType);
    psInsert.setString(3, flavourType);
    psInsert.setInt(4, qty);
    psInsert.setString(5, selectedToppings.toString());
    psInsert.setInt(6, totalPrice);
    psInsert.executeUpdate();
    psInsert.close();

    // Update stock
    String updateStock = "UPDATE icecream_stock SET stock_qty = stock_qty - ? WHERE item_name = ?";
    PreparedStatement psUpdate = con.prepareStatement(updateStock);
    psUpdate.setInt(1, qty);
    psUpdate.setString(2, iceType);
    psUpdate.executeUpdate();
    psUpdate.close();

    con.commit();
    JOptionPane.showMessageDialog(f, "Order placed successfully! Stock updated.");

} catch (SQLException ex) {
    try { con.rollback(); } catch (SQLException ignore) {}
    JOptionPane.showMessageDialog(f, "Error: " + ex.getMessage());
} finally {
    try { con.setAutoCommit(true); } catch (SQLException ignore) {}
}
p2.setVisible(false);
p3.removeAll(); 

JLabel billTitle = new JLabel("Order Summary", SwingConstants.CENTER);
billTitle.setFont(new Font("Serif", Font.BOLD, 36));
billTitle.setBounds(180, 200, 500, 50);


pl1=new JLabel("Customer  : ");
pl2=new JLabel("Item            : ");
pl3=new JLabel("Flavour      : ");
pl4=new JLabel("Toppings   : ");
pl5=new JLabel("Quantity    : ");
pl11=new JLabel("Price          : ");

pl6=new JLabel(username);
pl7=new JLabel(iceType);
pl8=new JLabel(flavourType);
pl9=new JLabel(selectedToppings.toString());
pl10 = new JLabel(String.valueOf(qty));
pl12=new JLabel(String.valueOf(totalPrice));



Font labelFont = new Font("Calibri", Font.BOLD, 22);

pl1.setFont(labelFont);
pl2.setFont(labelFont);
pl3.setFont(labelFont);
pl4.setFont(labelFont);
pl5.setFont(labelFont);
pl6.setFont(labelFont);
pl7.setFont(labelFont);
pl8.setFont(labelFont);
pl9.setFont(labelFont);
pl10.setFont(labelFont);
pl11.setFont(labelFont);
pl12.setFont(labelFont);
b5.setFont(labelFont);


pl1.setBounds(300, 330, 200, 30);
pl2.setBounds(300, 400, 200, 30);
pl3.setBounds(300, 470, 200, 30);
pl4.setBounds(300, 540, 200, 30);
pl5.setBounds(300, 610, 200, 30);
pl11.setBounds(300, 680, 200, 30);

pl6.setBounds(430, 330, 200, 30);
pl7.setBounds(430, 400, 200, 30);
pl8.setBounds(430, 470, 200, 30);
pl9.setBounds(430, 540, 700, 30);
pl10.setBounds(430, 610, 200, 30);
pl12.setBounds(430, 680, 200, 30);

b5.setBounds(350, 750, 100, 30);



image3.add(billTitle);
image3.add(pl1);
image3.add(pl2);
image3.add(pl3);
image3.add(pl4);
image3.add(pl5);
image3.add(pl6);
image3.add(pl7);
image3.add(pl8);
image3.add(pl9);
image3.add(pl10);
image3.add(pl11);
image3.add(pl12);
image3.add(b5);
p3.add(image3); 
p3.setVisible(true);
}


if(e.getSource()==b4)
{
p2.setVisible(false);
p1.setVisible(true);
}

if(e.getSource()==b5)
{
JOptionPane.showMessageDialog(f, "Cash Received!!!");
JOptionPane.showMessageDialog(f, "Thank you!!! Visit Again!!!");
tf2.setText("");
pl1.setText("");
pl2.setText("");
pl3.setText("");
pl4.setText("");
pl5.setText("");
pl6.setText("");

pl7.setText("");
pl8.setText("");
pl9.setText("");
pl10.setText("");
pl11.setText("");
pl12.setText("");
p3.setVisible(false);
p1.setVisible(true);
}


if (e.getSource() == b6) {
String user1 = tf3.getText().trim();
String pass1 = pf2.getText().trim();
String sid1 = tf4.getText().trim();

if (user1.isEmpty() || pass1.isEmpty() || sid1.isEmpty()) 
{
JOptionPane.showMessageDialog(f, "Please fill all fields!");
return;
}


String[] columnNames = {"ORDER_ID", "ITEM", "FLAVOUR", "QUANTITY", "TOPPINGS", "PRICE", "ORDER_DATE"};
        model.setColumnIdentifiers(columnNames);
 try {
            // Database Connection
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "kumaran", "12345");
            Statement stmt = con.createStatement();

            String query = "SELECT ORDER_ID,  ICE, FLA, QTY, TOP, PRICE, O_DATE FROM ORDERS";
            ResultSet rs = stmt.executeQuery(query);

            // Add data to JTable
            while (rs.next()) {
                Object[] row = new Object[8];
                row[0] = rs.getInt("ORDER_ID");
//                row[1] = rs.getString("USERNAME");
                row[1] = rs.getString("ICE");
                row[2] = rs.getString("FLA");
                row[3] = rs.getInt("QTY");
                row[4] = rs.getString("TOP");
                row[5] = rs.getDouble("PRICE");
                row[6] = rs.getDate("O_DATE");

                model.addRow(row);
            }

            rs.close();
            stmt.close();
            con.close();
        } catch (Exception ex) {
            ex.printStackTrace();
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
tf3.setText("");
pf2.setText("");
tf4.setText("");
temppanel.setVisible(false);
p1.setVisible(false);
p2.setVisible(false);
p3.setVisible(false);
p4.setVisible(true);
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


if(e.getSource() == b7) 
{
tf1.setText("");
pf1.setText("");
JOptionPane.showMessageDialog(f, "Welcome to Customer login!");
ad.setText("CUSTOMER LOGIN");
image.remove(al1); 
image.remove(tf3);
image.remove(al2); 
image.remove(pf2);
image.remove(id);  
image.remove(tf4);
image.remove(b6);  
image.remove(b7);

image.add(l1); 
image.add(tf1);
image.add(l2); 
image.add(pf1);
image.add(b);  
image.add(admin);

admin.setText("Click here for admin login..");
admin.setBounds(737,825,300,30); 
temppanel.repaint();
f.revalidate(); 
f.repaint();   
}



if (e.getSource() == find) {
    String iceName = tf5.getText().trim();

    try {
        String query;
        PreparedStatement pst;

        if (iceName.isEmpty()) {
            // If no input, fetch all records
            query = "SELECT ORDER_ID, ICE, FLA, QTY, TOP, PRICE, O_DATE FROM orders";
            pst = con.prepareStatement(query);
        } else {
            // Search with partial match (case-insensitive)
            query = "SELECT ORDER_ID, ICE, FLA, QTY, TOP, PRICE, O_DATE FROM orders WHERE UPPER(ICE) LIKE ?";
            pst = con.prepareStatement(query);
            pst.setString(1, "%" + iceName.toUpperCase() + "%");
        }

        ResultSet rs = pst.executeQuery();

        // Clear existing rows
        model.setRowCount(0);

        boolean hasData = false;

        while (rs.next()) {
            hasData = true;
            Object[] row = {
                rs.getInt("ORDER_ID"),
                rs.getString("ICE"),
                rs.getString("FLA"),
                rs.getInt("QTY"),
                rs.getString("TOP"),
                rs.getDouble("PRICE"),
                rs.getDate("O_DATE")
            };
            model.addRow(row);
        }

        if (!hasData) {
            JOptionPane.showMessageDialog(f, "No orders found for \"" + iceName + "\"");
        }

        rs.close();
        pst.close();

    } catch (Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(f, "Error searching orders: " + ex.getMessage());
    }
}



if (e.getSource() == total) {
    try {
        // 1. Get investments from user
        String materialStr = JOptionPane.showInputDialog(f, "Enter Material Investment:");
        String wagesStr = JOptionPane.showInputDialog(f, "Enter Wages Investment:");
        String electricityStr = JOptionPane.showInputDialog(f, "Enter Electricity Investment:");

        if (materialStr == null || wagesStr == null || electricityStr == null) {
            JOptionPane.showMessageDialog(f, "Operation cancelled!");
            return;
        }

        double material = Double.parseDouble(materialStr.trim());
        double wages = Double.parseDouble(wagesStr.trim());
        double electricity = Double.parseDouble(electricityStr.trim());
        double totalInvestment = material + wages + electricity;

        // 2. Get current month & year
        java.time.LocalDate now = java.time.LocalDate.now();
        int month = now.getMonthValue();
        int year = now.getYear();
        String monthYear = month + "-" + year;

        // 3. Calculate monthly income from orders table
        String incomeQuery = "SELECT NVL(SUM(price),0) AS total_income FROM orders WHERE EXTRACT(MONTH FROM o_date)=? AND EXTRACT(YEAR FROM o_date)=?";
        PreparedStatement psIncome = con.prepareStatement(incomeQuery);
        psIncome.setInt(1, month);
        psIncome.setInt(2, year);
        ResultSet rsIncome = psIncome.executeQuery();

        double monthlyIncome = 0;
        if (rsIncome.next()) {
            monthlyIncome = rsIncome.getDouble("total_income"); // use alias
        }
        rsIncome.close();
        psIncome.close();

        // 4. Calculate profit
        double profitVal = monthlyIncome - totalInvestment;

        // 5. Insert into MONTHLY_FINANCIALS table
        String insertSQL = "INSERT INTO monthly_financials (month_year, monthly_investment, monthly_income, monthly_profit) VALUES (?,?,?,?)";
        PreparedStatement psInsert = con.prepareStatement(insertSQL);
        psInsert.setString(1, monthYear);
        psInsert.setDouble(2, totalInvestment);
        psInsert.setDouble(3, monthlyIncome);
        psInsert.setDouble(4, profitVal);
        psInsert.executeUpdate();
        psInsert.close();

        // 6. Show result
        JOptionPane.showMessageDialog(f,
                "Month: " + monthYear +
                "\nTotal Investment: " + totalInvestment +
                "\nMonthly Income: " + monthlyIncome +
                "\nProfit: " + profitVal);

    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(f, "Please enter valid numeric values!");
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(f, "Database Error: " + ex.getMessage());
        ex.printStackTrace();
    }
}



if (e.getSource() == profit) {
    String[] options = {"Current Month Profit", "Previous Month Profit", "Search by Month"};
    int choice = JOptionPane.showOptionDialog(f, "Choose an option:", "Profit Options",
            JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);

    if (choice == 0) {
        try {
            // Get current month income from orders table
            String sqlIncome = "SELECT NVL(SUM(price),0) FROM orders WHERE TO_CHAR(o_date,'MM-YYYY') = TO_CHAR(SYSDATE,'MM-YYYY')";
            PreparedStatement ps1 = con.prepareStatement(sqlIncome);
            ResultSet rs1 = ps1.executeQuery();
            double totalIncome = 0;
            if (rs1.next()) {
                totalIncome = rs1.getDouble(1);
            }

            // Ask user for investments
            String mat = JOptionPane.showInputDialog(f, "Enter Material Cost:");
            String wag = JOptionPane.showInputDialog(f, "Enter Wages Cost:");
            String elec = JOptionPane.showInputDialog(f, "Enter Electricity Cost:");

            double material = Double.parseDouble(mat);
            double wages = Double.parseDouble(wag);
            double electricity = Double.parseDouble(elec);

            double totalInvestment = material + wages + electricity;
            double profit = totalIncome - totalInvestment;

            // Insert record into monthly_financials table
            String insertSql = "INSERT INTO monthly_financials (id, month_year, monthly_investment, monthly_income, monthly_profit) VALUES (monthly_financials_seq.NEXTVAL, TO_CHAR(SYSDATE,'MM-YYYY'), ?, ?, ?)";
            PreparedStatement ps2 = con.prepareStatement(insertSql);
            ps2.setDouble(1, totalInvestment);
            ps2.setDouble(2, totalIncome);
            ps2.setDouble(3, profit);
            ps2.executeUpdate();

            JOptionPane.showMessageDialog(f,
                    "Current Month Profit: ₹" + profit +
                            "\nIncome: ₹" + totalIncome +
                            "\nInvestment: ₹" + totalInvestment);

            rs1.close();
            ps1.close();
            ps2.close();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(f, "Error: " + ex.getMessage());
        }
    }

    if (choice == 1) {
        //  Previous Month Profit Display
        try {
            String sql = "SELECT month_year, monthly_income, monthly_investment, monthly_profit FROM monthly_financials WHERE month_year = TO_CHAR(ADD_MONTHS(SYSDATE, -1),'MM-YYYY')";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String monthYear = rs.getString("month_year");
                double income = rs.getDouble("monthly_income");
                double invest = rs.getDouble("monthly_investment");
                double prevProfit = rs.getDouble("monthly_profit");

                JOptionPane.showMessageDialog(f,
                        "Previous Month (" + monthYear + ") Details:\n" +
                                "Income: ₹" + income + "\n" +
                                "Investment: ₹" + invest + "\n" +
                                "Profit: ₹" + prevProfit);
            } else {
                JOptionPane.showMessageDialog(f, "No data for previous month.");
            }

            rs.close();
            ps.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(f, "Error: " + ex.getMessage());
        }
    }

    if (choice == 2) {
        //  Search by Month
        String monthYear = JOptionPane.showInputDialog(f, "Enter Month-Year (MM-YYYY):");
        if (monthYear != null && !monthYear.trim().isEmpty()) {
            try {
                String sql = "SELECT month_year, monthly_income, monthly_investment, monthly_profit FROM monthly_financials WHERE month_year = ?";
                PreparedStatement ps1 = con.prepareStatement(sql);
                ps1.setString(1, monthYear);
                ResultSet rs1 = ps1.executeQuery();

                if (rs1.next()) {
                    double income = rs1.getDouble("monthly_income");
                    double invest = rs1.getDouble("monthly_investment");
                    double profit = rs1.getDouble("monthly_profit");

 try {
 String query = "SELECT month_year, monthly_investment, monthly_income, monthly_profit FROM monthly_financials ORDER BY id"; 
PreparedStatement ps = con.prepareStatement(query); 
ResultSet rs = ps.executeQuery(); 
// Create table model 
javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel();
 model.addColumn("Month-Year"); 
model.addColumn("Investment"); 
model.addColumn("Income"); 
model.addColumn("Profit"); 
while (rs.next()) 
{ 
model.addRow(new Object[]{ rs.getString("month_year"), rs.getDouble("monthly_investment"), rs.getDouble("monthly_income"), rs.getDouble("monthly_profit") }); 
} 
rs.close(); 
ps.close(); // Create JTable 
JTable table = new JTable(model); 
JScrollPane scrollPane = new JScrollPane(table); 
table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS); 
table.setFillsViewportHeight(true);
 table.setRowHeight(30); 
table.getTableHeader().setFont(labelFont);
 table.setFont(new Font("Arial",Font.PLAIN,14));
 image4.removeAll(); 
image4.repaint();
 image4.add(shadow4); 
image4.add(main4);
 scrollPane.setBounds(100, 200, 1700, 500);
 image4.add(scrollPane);
 image4.add(back2);
 } catch (SQLException ex) 
{ JOptionPane.showMessageDialog(f, "Error fetching data: " + ex.getMessage()); ex.printStackTrace(); 
}
                } else {
                    JOptionPane.showMessageDialog(f, "No data for " + monthYear);
                }

            //                ps.close();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(f, "Error: " + ex.getMessage());
            }
        }
    }
}




if(e.getSource()==back2)
{
image4.removeAll();
image4.repaint();

model.setRowCount(0);
tf5.setText("");
p4.setVisible(false);
image4.add(shadow4);
image4.add(main4);
image4.add(scrollPane);

image4.add(find);
image4.add(tf5);
image4.add(total);
image4.add(profit);
image4.add(back);
temppanel.setVisible(true);
}





if(e.getSource()==back)
{
model.setRowCount(0);
tf5.setText("");
p4.setVisible(false);
temppanel.setVisible(true);
}
}

public static void main(String args[]) {
new ft4();
}
}
