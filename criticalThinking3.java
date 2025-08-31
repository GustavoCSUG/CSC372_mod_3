package java4;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Random;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;



public class criticalThinking3 {
	
	private JFrame myframe;
	
	LocalDateTime originalLocalDateTime = LocalDateTime.now();
	LocalDateTime TruncatedDateTime = originalLocalDateTime.truncatedTo(ChronoUnit.SECONDS);
	String todaysDate = TruncatedDateTime.toString();
	

	public void assignmentGUI(){
		myframe = new JFrame();
		myframe.setTitle("My Frame");
		myframe.setSize(450,300);
		myframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		JPanel outerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
		outerPanel.setOpaque(false);
		
		JPanel myPanel = new JPanel();
		myPanel.setLayout(new GridLayout(4,2,10,10));
		myPanel.setOpaque(false);
		
		// Button 1 and Its text field 
		
		JButton button1 = new JButton("Print Date and Time");
		button1.setPreferredSize(new Dimension(200, 30)); 
		
		JTextField textField = new JTextField();
		textField.setBounds(50,20,200,30);
		
		ActionListener listener_1 = new ActionListener(){
			@Override
			public void actionPerformed(ActionEvent e) {
				textField.setText(todaysDate);
			}
		};
		
		button1.addActionListener(listener_1);
		myPanel.add(button1);
		myPanel.add(textField);
		button1.addActionListener(listener_1);
		
		// Button 2 and code for writing text to a file
		
		JButton button2 = new JButton(" Write to Text ");
		JTextField textField2 = new JTextField();
		
		ActionListener listener_2 = new ActionListener(){
			@Override
			public void actionPerformed(ActionEvent e) {
				textField2.setText("Text written to FIle Succesfully !");
				try {
					File file = new File("/home/Gustavo/Documents/textLog.txt");
					FileWriter writer = new FileWriter(file);
					writer.write(todaysDate);
					writer.close();
					System.out.println(" information printed to to file");
				}catch (IOException i) {
		            System.out.println("Error writing to log.txt: " + i.getMessage());
		            i.printStackTrace();
		        }
		    }
		};
		
		button2.addActionListener(listener_2);
		myPanel.add(button2);
		myPanel.add(textField2);
		
		
		JButton button3 = new JButton("Change Background");
		
		JTextField textField3 = new JTextField();
		ActionListener listener_3 = new ActionListener(){
			@Override
			public void actionPerformed(ActionEvent e) {
				setbroundCol();
				Color backgroundColor = myframe.getContentPane().getBackground();

		        // Convert to HSB
		        float[] hsbValues = Color.RGBtoHSB(
		            backgroundColor.getRed(),
		            backgroundColor.getGreen(),
		            backgroundColor.getBlue(),
		            null
		        );

		        // Get the hue
		        float hue = hsbValues[0];
		        String hueString = String.valueOf(hue);
		        textField3.setText(hueString);
			}
		};
		
		button3.addActionListener(listener_3);
		myPanel.add(button3);
		myPanel.add(textField3);
		
		JButton button4 = new JButton("Exit Program");
		ActionListener listener_4 = new ActionListener(){
			@Override
			public void actionPerformed(ActionEvent e) {
				System.exit(1);
				}
		};
	
		button4.addActionListener(listener_4);
		myPanel.add(button4);
	
		
		
		outerPanel.add(myPanel);
		myframe.add(outerPanel);
		myframe.setVisible(true);
	}
	
	
	
	private void setbroundCol() {
		float min = .009f;
		float max = .099f;
		Random rand = new Random();
		float randomHue = min + rand.nextFloat() * (max - min);
		float hue = randomHue;
	    float saturation = 0.5f; 
	    float brightness = 0.8f;
	    Color randomHueColor = Color.getHSBColor((float) hue, saturation, brightness);

		myframe.getContentPane().setBackground(randomHueColor);
		
	}
	
	public static void main(String[] args) {
		 criticalThinking3 obj = new criticalThinking3();
	       obj.assignmentGUI();}
}
