import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.image.BufferedImage;

import javax.swing.*;

public class BigFrame extends JFrame{

	BufferedImage image;
	JPanel panel;
	public BigFrame(BufferedImage img) {
		super();
		image = img;
		this.getContentPane().setPreferredSize(new Dimension(image.getWidth(), image.getHeight()));
		
		panel = new JPanel() {
			public void paintComponent(Graphics g) {
				super.paintComponent(g);
				//g.drawImage(img, 0, 0, getWidth(), getHeight(), this);
				
			}
		};
		panel.setBackground(Color.black);
		add(panel);
		this.pack();
		this.setVisible(true);
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
	}
	
}
