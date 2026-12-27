package image;


import javafx.scene.image.Image;

public class ImgData 
{
	private Image img;
	private int i;
	private int j;
	private int x;
	private int y;
	public ImgData(Image img, int i, int j, int x, int y) {
		super();
		this.img = img;
		this.i = i;
		this.j = j;
		this.x = x;
		this.y = y;
	}
	
	public Image getImg() {
		return img;
	}
	public void setImg(Image img) {
		this.img = img;
	}
	public int getI() {
		return i;
	}
	public void setI(int i) {
		this.i = i;
	}
	public int getJ() {
		return j;
	}
	public void setJ(int j) {
		this.j = j;
	}
	public int getX() {
		return x;
	}
	public void setX(int x) {
		this.x = x;
	}
	public int getY() {
		return y;
	}
	public void setY(int y) {
		this.y = y;
	}
	
}
