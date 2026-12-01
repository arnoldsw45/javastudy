package javaStudy;

import java.awt.*;
import javax.swing.*;

public class GraphicsClipEx extends JFrame {
	class MyPanel extends JPanel{
		private ImageIcon icon = new ImageIcon("images/selectedCherry.jpg");
		private Image img = icon.getImage();
		public void paintComponent(Graphics g) {
			super.paintComponent(g);
			g.setClip(100,20,150,105);
			g.drawImage(img, 0, 0,getWidth(), getHeight(), this);
			g.setColor(Color.YELLOW);
			g.setFont(new Font("Arial",Font.ITALIC,40));
			g.drawString("Go Gator!!",10,150);
		} 
	}
	
	private MyPanel panel = new MyPanel();
	public GraphicsClipEx() {
		setTitle("클리핑 예제");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setContentPane(panel);
		setSize(300,400);
		setVisible(true);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new GraphicsClipEx();
	}

}
