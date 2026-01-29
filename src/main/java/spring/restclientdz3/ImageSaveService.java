package spring.restclientdz3;

import org.springframework.stereotype.Service;
import spring.restclientdz3.dto.response.ImageItem;
import spring.restclientdz3.dto.response.ImageResult;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

@Service
public class ImageSaveService {

    //    public void saveImage(String saveDir, String url, String extension) throws IOException {
    public void saveImage(String saveDir, ImageResult imageResult) throws IOException {

//        BufferedImage image = ImageIO.read(new URL(url));
        for (ImageItem imageItem : imageResult.getImages()) {
            String url = imageItem.getImage().getOriginal().getUrl();
            BufferedImage image = ImageIO.read(new URL(url));
            String extension = imageItem.getImage().getOriginal().getExtension();

            String fileName = UUID.randomUUID().toString().substring(0, 8) + "." + extension;

            Path dirPath = Path.of(saveDir);
            Files.createDirectories(dirPath);

            Path filePath = dirPath.resolve(fileName);
            ImageIO.write(image, extension, filePath.toFile());

        }


    }

}
