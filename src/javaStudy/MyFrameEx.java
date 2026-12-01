package javaStudy;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;

import javax.swing.JButton;
import javax.swing.JFrame;

public class MyFrameEx extends JFrame {
	public MyFrameEx() {
		this.setTitle("프레임 예제");
		this.setSize(300,300);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		
		Container container = this.getContentPane();
		container.setBackground(Color.ORANGE);
		container.setLayout(new BorderLayout());
		
		container.add(new JButton("OK"),BorderLayout.EAST);
		container.add(new JButton("CANCEL"),BorderLayout.CENTER);
		container.add(new JButton("IGNORE"),BorderLayout.WEST);
		this.setVisible(true);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new MyFrameEx();
		System.out.println("여기가 끝입니다");
	}

}
