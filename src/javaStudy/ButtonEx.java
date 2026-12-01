package javaStudy;

import java.awt.Container;
import java.awt.FlowLayout;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;

public class ButtonEx extends JFrame {
	public ButtonEx() {
		this.setTitle("이미지 버튼 예제");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setSize(250,150);
		Container container=this.getContentPane();
		container.setLayout(new FlowLayout());
		
		ImageIcon normalIcon = new ImageIcon();
		ImageIcon rolloverlIcon = new ImageIcon();
		ImageIcon presslIcon = new ImageIcon();
		
		JButton btn = new JButton("전화 걸어...,"normalIcon);
		btn.setPressedIcon(presslIcon);
		btn.setRolloverIcon(rolloverlIcon);
		container.add(btn);
		this.setVisible(true);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
