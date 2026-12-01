package javaStudy;

import java.awt.Color;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;

public class JComponent extends JFrame {
	public JComponent() {
		super("JComponent의 공통 메소드 예제");
		Container container = this.getContentPane();
		container.setLayout(new FlowLayout());
		JButton b1=new JButton("Magenta/Yellow Button");
		JButton b2=new JButton("Disabled Button");
		JButton b3=new JButton("getX(),getY()");
		
		b1.setBackground(Color.YELLOW);
		b1.setForeground(Color.MAGENTA);
		b1.setFont(new Font("Arial",Font.ITALIC,20));
		b2.setEnabled(false);
		b3.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				JButton b =(JButton)e.getSource();
				JComponent frame = (JComponent)b.getTopLevelAncestor();
				frame.setTitle(b.getX()+","+b.getY());
				
				
			}
		});
		container.add(b1);container.add(b2);container.add(b3);
		this.setSize(260,200);
		this.setVisible(true);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new JComponent();
	}

}
