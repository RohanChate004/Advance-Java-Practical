import java.awt.event.* ;
import javax.swing.* ;

public class ButtonExample {
public static void main(String[] args){

//creating a frame
JFrame f = new JFrame("Swing Button");

//create textfield
final JTextField tf=new JTextField();
tf.setBounds(50,50,150,20);

//create button
JButton b=new JButton("Click Here");
b.setBounds(50,100,120,30);

//add event
b.addActionListener(new ActionListener() {
public void actionPerformed(ActionEvent e){
tf.setText("Welcome to Javapoint");
}});


//add elements like textfield, button
f.add(b);
f.add(tf);

//formatting
f.setSize(400,400);
f.setLayout(null);
f.setVisible(true);
}}