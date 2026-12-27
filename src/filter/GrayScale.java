package filter;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

public class GrayScale implements ImageFilter
{

	@Override
	public BufferedImage process(BufferedImage original) {
		if (original == null) {
            return null;
        }

        BufferedImage grayscaleImage = new BufferedImage(
                original.getWidth(),
                original.getHeight(),
                BufferedImage.TYPE_BYTE_GRAY
        );


        Graphics2D g2d = grayscaleImage.createGraphics();
        g2d.drawImage(original, 0, 0, null);
        g2d.dispose(); 

        return grayscaleImage;
	}

	
}
