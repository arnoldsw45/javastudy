package javaStudy;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;

import javax.swing.JButton;
import javax.swing.JFrame;

public class MyFrame extends JFrame {
	public MyFrame() {
		this.setTitle("300x300프레임 만들기");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		Container container = getContentPane();
		container.setBackground(Color.ORANGE);
		container.setLayout(new BorderLayout());
		container.add(new JButton("OK"),BorderLayout.EAST);
		container.add(new JButton("CANCEL"),BorderLayout.CENTER);
		container.add(new JButton("IGNORE"),BorderLayout.WEST);
		
		this.setSize(300,300);
		this.setVisible(true);
	}
	public static void main(String[] args) {
		new MyFrame();
		System.out.println("여기가마지막입니다.");
	}

}
