import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Point;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.*;

public class InspectorFrame extends JFrame{
	PicPanel panel;
	BigFrame bf;
	public InspectorFrame(BigFrame bfe) {
		super();
		bf=bfe;
		getContentPane().setPreferredSize(new Dimension(150,150));
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		panel = new PicPanel(bf, this) {
			
		};
		
		add(panel);
		addKeyListener(panel);
		addComponentListener(new ComponentAdapter() {
            @Override
            public void componentMoved(ComponentEvent e) {
            	if(panel.showingImage)
            	panel.showImage();
            }
        });
		
		
		pack();
		setResizable(false);
		setVisible(true);
		
	}
}
class PicPanel extends JPanel implements KeyListener{
	BigFrame bf;
	InspectorFrame inf;
	boolean showingImage = false;
	public PicPanel(BigFrame bf, InspectorFrame inf) {
		this.bf = bf;
		this.inf=inf;
		requestFocusInWindow();
	}
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		setBackground(Color.black);
		
	}
	
	void takePicture() {
		Point me = this.getLocationOnScreen();
		Point he = bf.panel.getLocationOnScreen();
		int dx = he.x-me.x;
		int dy = he.y-me.y;
		
		Graphics g = getGraphics();
		int[] alpha = {255};
		Timer[] t = new Timer[1];
		t[0]=new Timer(1000/255, e->{
			g.setColor(getBackground());
			g.fillRect(0, 0, getWidth(),  getHeight());
			g.drawImage(bf.image, dx, dy, bf.getWidth(), bf.getHeight(), this);
			g.setColor(new Color(255,255,255,alpha[0]));
			g.fillRect(0, 0, getWidth(),  getHeight());
			alpha[0]--;
			if(alpha[0]<0) { t[0].stop(); 
			g.setColor(getBackground());
			g.fillRect(0, 0, getWidth(),  getHeight());
			g.drawImage(bf.image, dx, dy, bf.getWidth(), bf.getHeight(), this);
			}
		});
		t[0].start();
		
		
	}
	void showImage() {
		Point me = this.getLocationOnScreen();
		Point he = bf.panel.getLocationOnScreen();
		int dx = he.x-me.x;
		int dy = he.y-me.y;
		Graphics g = getGraphics();
		g.setColor(getBackground());
		g.fillRect(0, 0, getWidth(),  getHeight());
		g.drawImage(bf.image, dx, dy, bf.getWidth(), bf.getHeight(), this);
	}
	@Override
	public void keyTyped(KeyEvent e) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void keyPressed(KeyEvent e) {
		
		// TODO Auto-generated method stub
		if(e.getKeyChar()==' ') {
			takePicture();
			showingImage = false;
		}
		if(e.getKeyChar()=='r') {
			inf.setResizable(!inf.isResizable());
		}
		if(e.getKeyChar()=='s') {
			showingImage=!showingImage;
		}
	}
	@Override
	public void keyReleased(KeyEvent e) {
		// TODO Auto-generated method stub
		
	}
}
