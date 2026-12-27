package image;

import java.util.Queue;
import java.util.concurrent.LinkedBlockingDeque;

import javafx.animation.AnimationTimer;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class DrawImgOnCanvas 
{
	private static DrawImgOnCanvas instance;
	private Queue<ImgData> imgQueue=new LinkedBlockingDeque<>();
	private GraphicsContext gc;
	
	
	public static DrawImgOnCanvas getInstance()
	{
		if(instance==null) instance=new DrawImgOnCanvas();
		return instance;
	}
	
	public void addQueue(ImgData i)
	{
		imgQueue.offer(i);
	}
	
	public void initialize(Stage stage, int width, int height)
	{
		double scaleX = 1000.0 / width;
	    double scaleY = 700.0 / height;

	    double scale = Math.min(scaleX, scaleY);
	    scale = Math.min(scale, 1.0); //chhota image bda na hoye

	    double newWidth = width * scale;
	    double newHeight = height * scale;

	    Canvas canvas = new Canvas(newWidth, newHeight);

		this.gc=canvas.getGraphicsContext2D();
		this.gc.scale(scale, scale);
		
		new AnimationTimer() {
			
			@Override
			public void handle(long arg0) {
				if(!imgQueue.isEmpty())
				{
					drawImg();
				}
			}
		}.start();
		StackPane stack=new StackPane(canvas);
		Scene scene = new Scene(stack, 1000, 700);
		stage.setScene(scene);
		stage.setTitle("Async Image Processor");
		stage.show();
	}
	
	public void drawImg()
	{
		ImgData img=imgQueue.poll();
		if (img == null) return;
		this.gc.drawImage(img.getImg(), img.getI(), img.getJ(), img.getX(), img.getY());
		System.out.println("Drawing using thread "+Thread.currentThread().getName());
		
//		Platform.runLater(() -> {
//			this.gc.drawImage(img.getImg(), img.getI(), img.getJ(), img.getX(), img.getY());
//			System.out.println("Drawing using thread "+Thread.currentThread().getName());
//		});

	}
	
	
}
