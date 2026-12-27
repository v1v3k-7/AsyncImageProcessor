package processor;

import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import image.DrawImgOnCanvas;
import image.ImgData;
import javafx.embed.swing.SwingFXUtils;
import javafx.scene.image.Image;
import filter.ImageFilter;

public class ImgProcess 
{
	private DrawImgOnCanvas doc;
	private ExecutorService executors;
	
	public ImgProcess()
	{
		this.executors=Executors.newFixedThreadPool(100);
	}
	public void processImg(BufferedImage img, int num, ImageFilter filter, DrawImgOnCanvas doc)
	{
		int hori=img.getWidth()/num;
		int verti=img.getHeight()/num;
		List<Future<ImgData>> futures=new ArrayList<>();
		
		for(int i=0; i<=hori; i++)
		{
			for(int j=0; j<=verti; j++)
			{
				int finalI=i;
				int finalJ=j;
				Future<ImgData> future=executors.submit(new Callable<ImgData>() {

					@Override
					public ImgData call() throws Exception {
						BufferedImage subImg=img.getSubimage(num*finalI, num*finalJ, num, num);
						BufferedImage result=filter.process(subImg);
						
						ImgData imgData=new ImgData(SwingFXUtils.toFXImage(result, null), num*finalI, num*finalJ, num, num);
						doc.addQueue(imgData);
						return imgData;
					}
				});
				futures.add(future);
			}
		}
	}
	
	public void shutdown() {
	    executors.shutdownNow();
	}
}
