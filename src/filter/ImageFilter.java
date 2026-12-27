package filter;

import java.awt.image.BufferedImage;

public interface ImageFilter 
{
	public BufferedImage process(BufferedImage img);
}
