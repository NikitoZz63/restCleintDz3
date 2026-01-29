package spring.restclientdz3;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import spring.restclientdz3.dto.response.ImageResult;
import spring.restclientdz3.dto.response.Rating;

import java.io.IOException;

@RestController
public class ImageController {

    private final ServiceRestClient service;
    private final ImageSaveService imageSaveService;
    private final ImageResponseMapper imageResponseMapper;

    public ImageController(ServiceRestClient service, ImageSaveService imageSaveService, ImageResponseMapper imageResponseMapper) {
        this.service = service;
        this.imageSaveService = imageSaveService;
        this.imageResponseMapper = imageResponseMapper;
    }


    @GetMapping("/{category}")
    public ImageResult getImage(@PathVariable String category,
                                @RequestParam(defaultValue = "1") int count,
                                @RequestParam(required = false) String additionalTags,
                                @RequestParam(required = false) String blacklistedTags,
                                @RequestParam(defaultValue = "safe") Rating rating) throws IOException {

//        ApiResponse apiResponse = service.getImage(category, count, additionalTags, blacklistedTags, rating);
//        imageSaveService.saveImage("output", apiResponse.getImage().getOriginal().getUrl(), apiResponse.getImage().getOriginal().getExtension());

        String json = service.getImage(category, count, additionalTags, blacklistedTags, rating);
        ImageResult imageResult = imageResponseMapper.map(json);
        imageSaveService.saveImage("output", imageResult);

        return imageResult;
    }

}
