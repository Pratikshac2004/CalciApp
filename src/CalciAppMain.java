import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class CalciApp extends JFrame{

	Container c;
	JLabel labNumber,labMsg;
	JTextField txtNumber;
	JButton btnSquare,btnCube;
	
	CalciApp(){
		c = getContentPane();
		c.setLayout(new FlowLayout(FlowLayout.CENTER,20,20));

		labNumber = new JLabel("Enter Number");
		txtNumber = new JTextField(15);
		btnSquare = new JButton("Square");
		btnCube = new JButton("Cube");
		labMsg = new JLabel("");

		Font f = new Font("Arial",Font.BOLD,50);
		labNumber.setFont(f);
		txtNumber.setFont(f);
		btnSquare.setFont(f);
		btnCube.setFont(f);
		labMsg.setFont(f);

		c.add(labNumber);
		c.add(txtNumber);
		c.add(btnSquare);
		c.add(btnCube);
		c.add(labMsg);


		ActionListener a = (ae) -> {
			
		try{
			double num = Double.parseDouble(txtNumber.getText());
			double square = num * num;
			String res = "Square = " + String.format("%.2f",square); 
			labMsg.setForeground(Color.blue);
			labMsg.setText(res);
		}catch(NumberFormatException e){
				String msg = "Please enter integers only";
				labMsg.setForeground(Color.red);
				labMsg.setText(msg);
		}
	
};
	btnSquare.addActionListener(a);
		ActionListener b = (ae) -> {
			try{
			double num = Double.parseDouble(txtNumber.getText());
			double cube = num * num * num;
			String res = "Cube = " + String.format("%.2f", cube); 
			labMsg.setForeground(Color.blue);
			labMsg.setText(res);
		}catch(NumberFormatException e){
				String msg = "Please enter numbers only";
				labMsg.setForeground(Color.red);
				labMsg.setText(msg);
		}
	
};
 btnCube.addActionListener(b);
		setVisible(true);
		setSize(700,400);
		setTitle("Calci App");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setResizable(false);

	}


}


class CalciAppMain{

	public static void main(String args[]){
		CalciApp ca = new CalciApp();


}
}