package Application;

import java.awt.image.BufferedImage;

import filter.GrayScale;
import filter.ImageFilter;
import image.DrawImgOnCanvas;
import io.ImgRead;
import io.ImgReadInf;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.stage.Stage;
import processor.ImgProcess;

public class Main extends Application {

    private ImgProcess processor;

    @Override
    public void start(Stage stage) throws Exception {

        ImgReadInf imgData = new ImgRead();
        BufferedImage img = imgData.readImg("C:\\Users\\cv\\codes\\java\\Eclipse\\AsyncImageProcessor\\src\\io\\test.jpg");
        if (img == null) {
            throw new IllegalArgumentException(
                "Unable to read image"
            );
        }

        DrawImgOnCanvas doc = DrawImgOnCanvas.getInstance();
        doc.initialize(
            stage,
            img.getWidth(),
            img.getHeight()
        );
        ImageFilter gray = new GrayScale();
        processor = new ImgProcess();
        processor.processImg(img, 50, gray, doc);
    }

    @Override
    public void stop() {

        if (processor != null) {
            processor.shutdown();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
