package javaStudy;

import java.awt.Color;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JFrame;
import javax.swing.JLabel;

public class KeyListener2025 extends JFrame {
	private JLabel[] keyMessage;
	
	public KeyListener2025() {
		this.setTitle("keyListener예제");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		Container container = this.getContentPane();
		container.setLayout(new FlowLayout());
		
		initLabel();
		container.addKeyListener(new MyKeyListener());
		container.addMouseListener(new MyMouseListener());
		
		this.setSize(350,150);
		this.setVisible(true);
		
		container.setFocusable(true);
		container.requestFocus();
	}
	public void initLabel() {
		keyMessage = new JLabel[3];
		keyMessage[0] = new JLabel("getKeyCode()");
		keyMessage[1] = new JLabel("getKeyChar()");
		keyMessage [2]= new JLabel("getKeyCode()");
		for(int i=0;i<keyMessage.length;i++) {
			this.getContentPane().add(keyMessage[i]);
			keyMessage[i].setOpaque(true);
			keyMessage[i].setBackground(Color.YELLOW);
		}
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new KeyListener2025();
	}
	class MyKeyListener extends KeyAdapter{

		@Override
		public void keyTyped(KeyEvent e) {
			int keyCode = e.getKeyCode();
			char keyChar = e.getKeyChar();
			
			keyMessage[0].setText(Integer.toString(keyCode));
			keyMessage[1].setText(Character.toString(keyChar));
			keyMessage[2].setText(KeyEvent.getKeyText(keyCode));
		}
	}
	class MyMouseListener extends MouseAdapter{

		@Override
		public void mouseClicked(MouseEvent e) {
			for(int i=0;i<keyMessage.length;i++) {
				if(i==0)keyMessage[i].setText("getKeyCode()");
				if(i==1)keyMessage[i].setText("getKeyCher()");
				if(i==2)keyMessage[i].setText("getKeyText()");
			}
		}
	}
}

	
		
	
