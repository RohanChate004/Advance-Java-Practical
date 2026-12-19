import javax.swing.*;
import java.awt.event.*;

class LoginForm{
public static void main(String args[]){
JFrame f = new JFrame("Login");

JLabel l1=new JLabel("Username: ");
JLabel l2=new JLabel("Password: ");
JLabel res = new JLabel();

l1.setBounds(20,20,80,30);
l2.setBounds(20,75,80,30);
res.setBounds(20, 170, 300, 50);

JTextField t1=new JTextField();
JPasswordField p1=new JPasswordField();

t1.setBounds(100,20,100,30);
p1.setBounds(100,75,100,30);

JButton b=new JButton("Login");
b.setBounds(100,120,80,30);
b.addActionListener(new ActionListener(){ 
public void actionPerformed(ActionEvent e){
String data1="Username: "+ t1.getText();
String data2="Password: "+ new String(p1.getPassword());
res.setText("<html>" + data1 + "<br>" + data2 + "</html>");
}});

f.add(l1); f.add(l2); f.add(b); f.add(t1); f.add(p1); f.add(res);
f.setSize(400,400);
f.setLayout(null);
f.setVisible(true);
}}