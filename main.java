import java.util.Scanner; 
import java.util.ArrayList;
import java.util.List;
import java.io.File;
import net.sourceforge.tess4j.*;
import javax.imageio.*;
import java.awt.image.*;

public class main {
  public static void main(String[] args) {
    ITesseract tess = new Tesseract();
    Scanner scanner = new Scanner(System.in);
    try {
        tess.setDatapath("C:/Users/Nigger/Downloads/java project/tessdata");
        System.out.println("Image path?");

        String path = scanner.nextLine();
        File file = new File(path);

        if (!file.exists()) {
            System.out.println("Invalid path!");
            return;
        }

        BufferedImage image = ImageIO.read(file);

        if (image == null) {
            System.out.println("Invalid image.");
            return;
        }

        String text = tess.doOCR(image);

        if (text == null) {
            System.out.println("Image extracting failed!");
        } else if (text.trim().isEmpty()) {
            System.out.println("No text extracted!");
        } else {
            System.out.println("Text extracted:\n" + text);
        }
    } catch (Exception err) {
       err.printStackTrace();
    }
  }
}