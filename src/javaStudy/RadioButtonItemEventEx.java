package javaStudy;

import java.awt.*;
import java.awt.event.*;

import javax.swing.*;
import javax.swing.event.*;

import javaStudy.CheckBoxItemEventEx.MyItemListener;

public class RadioButtonItemEventEx extends JFrame {
	private String[] names = {"사과","배","체리"};
	private JRadioButton[] button = new JRadioButton[names.length];
	private ImageIcon[] image = {
			new ImageIcon("images/apple.jpg"),
			new ImageIcon("images/pear.jpg"),
			new ImageIcon("images/cherry.jpg")};
	private JLabel label = new JLabel();
	
	MyItemListener listener = new MyItemListener();
	
	public RadioButtonItemEventEx() {
		// TODO Auto-generated constructor stub
		this.setTitle("라디오버튼 예제");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setSize(250,200);
		
		Container container = this.getContentPane();
		container.setLayout(new BorderLayout());
		
		JPanel radioPanel = new JPanel();
		radioPanel.setBackground(Color.GRAY);
		ButtonGroup group = new ButtonGroup();
		
		for(int i=0;i<names.length;i++) {
			button[i] = new JRadioButton(names[i]);
			group.add(button[i]);
			radioPanel.add(button[i]);
			button[i].addItemListener(listener);
	}
	
		container.add(radioPanel,BorderLayout)
	
	
	
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new RadioButtonItemEventEx();
	}

}
