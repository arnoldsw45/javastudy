package javaStudy;

import java.awt.*;
import java.awt.event.*;

import javax.swing.*;
import javax.swing.event.*;

import javaStudy.CheckBoxItemEventEx.MyItemListener;

public class RadioButtonEx extends JFrame {
	public RadioButtonEx() {
		private String[] names = {"사과","배","체리"};
		private JRadioButton[] button = new JRadioButton[names.length];
		private ImageIcon[] image = {
				new ImageIcon("images/apple.jpg"),
				new ImageIcon("images/apple.jpg"),
				new ImageIcon("images/apple.jpg")
		};
		private JLabel label = new JLabel();
		
		private MyItemListener listener = new MyItemListener();
		
	public RadioButtonEx() {
		this.setTitle("라디오 버튼 예제");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setSize(250,200);
		
		Container container = this.getContentPane();
		container.setLayout(new BorderLayout());
		
		JPanel radioPanel = new JPanel();
		radioPanel.setBackground(Color.GRAY);
		ButtonGroup group = new ButtonGroup();
		
		for(int i=0;i<names.length;i++) {
			button[i]=new JRadioButton(names[i]);
			group.add(button[i]);
			radioPanel.add(button[i]);
			button[i].addItemListener(listener);
		}
		container.add(radioPanel,BorderLayout.NORTH);
		container.add(label,BorderLayout.CENTER);
		label.setHorizontalAlignment(SwingConstants.CENTER);
		
		button[0].setSelected(true);
	}
	
	class MyItemListener implements ItemListener{

		@Override
		public void itemStateChanged(ItemEvent e) {
			if(e.getStateChange()==ItemEvent.SELECTED)
			{
				if(button[0].isSelected()) {
					label.setIcon(image[0]);
				}
				else if(button[1].isSelected()) {
					label.setIcon(image[1]);
				}
				else if(button[2].isSelected()) {
					label.setIcon(image[2]);
				}
			}
			
		}
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new RadioButtonEx();
	}

}
