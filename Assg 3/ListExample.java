import javax.swing.*;
import java.awt.*;
import javax.swing.event.*;

public class ListExample extends JFrame implements ListSelectionListener{
JFrame f;
JList b1,b2,b3;
JLabel l1;

ListExample(){
f=new JFrame("List Box");
JPanel p=new JPanel();

JLabel l=new JLabel("Select your birthday");

l1=new JLabel();
String month[]={"Jan","Feb","Mar","Apr","May","Jun","Jul","Aug","Sept","Oct","Nov","Dec"};
String date[]=new String[31],year[]=new String[31];

for(int i=0;i<31;i++){
date[i]=""+(int)(i+1);
year[i]=""+(int)(2018-i);
}

b1=new JList(date);
b2=new JList(month);
b3=new JList(year);

b1.setSelectedIndex(2);
b2.setSelectedIndex(1);
b3.setSelectedIndex(0);

l1.setText(b1.getSelectedValue()+" "+b2.getSelectedValue()+" "+b3.getSelectedValue());

b1.addListSelectionListener(this);
b2.addListSelectionListener(this);
b3.addListSelectionListener(this);

p.add(l);
p.add(b1);
p.add(b2);
p.add(b3);
p.add(l1);

f.add(p);
f.setSize(500,600);
f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
f.setVisible(true);
}

public void valueChanged(ListSelectionEvent e){
l1.setText(b1.getSelectedValue()+" "+b2.getSelectedValue()+" "+b3.getSelectedValue());
}

public static void main(String args[]){
new ListExample();
}
}
