package javaStudy;

import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.border.Border;

public class FlyingListener extends JFrame {
	private final int FLYING_UNIT=5;
	private JLabel label = new JLabel("Hello");
	
	public FlyingListener() {
		this.setTitle("상 하 좌 우 움직이기");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setSize(300,300);
		Container container = this.getContentPane();
		container.setLayout(null);
		
		container.addMouseListener(new MouseAdapter() {
			public void MouseClicked(MouseEvent e) {
				Component component = (Component)e.getSource();
				component.requestFocus();
			}
		});
		container.addKeyListener(new MyKeyListener);
		label.setLocation(50,50);
		label.setSize(100,20);
		label.setBorder(BorderFactory.createLineBorder(Color.BLACK,1));
		container.add(label);
		
		this.setVisible(true);
		container.setFocusable(true);
		container.requestFocus();
		
	}
	class MyKeyListener implements KeyListener{

		@Override
		public void keyPressed(KeyEvent e) {
			int keyCode = e.getKeyCode();
			if((keyCode == KeyEvent.VK_UP)&&(label.getY()>=5))
				label.setLocation(label.getX(),label.getY()-FLYING_UNIT);
			
		}
		@Override
		public void keyTyped(KeyEvent e) {
			// TODO Auto-generated method stub
			
		}


		@Override
		public void keyReleased(KeyEvent e) {
			// TODO Auto-generated method stub
			
		}
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new FlyingListener();
	}

}
