import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

public class Spotlight {

	
	public static void main(String[] args) {
		new Spotlight();
	}
	public Spotlight() {
		BufferedImage image=null;
		try {
			image = ImageIO.read(new File("src/painting.png"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		BigFrame bf = new BigFrame(image);
		new InspectorFrame(bf);
		
	}
}
