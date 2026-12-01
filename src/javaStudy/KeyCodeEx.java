package javaStudy;

import java.awt.Color;
import java.awt.Container;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import javax.swing.*;

public class KeyCodeEx extends JFrame {
	private JLabel la = new JLabel();
	
	public KeyCodeEx() {
		this.setTitle("KeyCode 예제 : F1키:초록색,%키 노란색");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		Container c =getContentPane();
		
		c.addKeyListener(new MyKeyListener());
		c.add(la);
		
		this.setSize(300,150);
		this.setVisible(true);
		
		c.setFocusable(true);
		c.requestFocus();
	}
	
	
	class MyKeyListener extends KeyAdapter{
		public void keyPressed(KeyEvent e) {
			la.setText(e.getKeyText(e.getKeyCode()));
			
			if(e.getKeyChar() == '%')
				getContentPane().setBackground(Color.YELLOW);
			else if(e.getKeyCode()==KeyEvent.VK_F1)
				getContentPane().setBackground(Color.GREEN);
			
		}
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new KeyCodeEx();
	}

}
