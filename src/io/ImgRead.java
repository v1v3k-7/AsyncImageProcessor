package io;

import java.awt.image.BufferedImage;
import java.io.File;

import javax.imageio.ImageIO;

public class ImgRead implements ImgReadInf
{

	@Override
	public <T> BufferedImage readImg(T src) {
		try
		{
			String path=(String) src;
			File file=new File(path);
			BufferedImage img=ImageIO.read(file);
			return img;
		}
		catch(Exception ex)
		{
			System.out.println("Error in Opening Image: " + ex);
			return null;
		}
	}
	
}
