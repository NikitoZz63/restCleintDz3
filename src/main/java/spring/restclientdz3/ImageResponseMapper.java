package spring.restclientdz3;

import org.springframework.stereotype.Component;
import spring.restclientdz3.dto.response.ImageItem;
import spring.restclientdz3.dto.response.ImageResult;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;

@Component
public class ImageResponseMapper {

    private final ObjectMapper objectMapper;

    public ImageResponseMapper(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    public ImageResult map(String json) {
        JsonNode root = objectMapper.readTree(json);

        if (root.has("images")) {
            return mapMulti(root);
        } else {
            return mapSingle(root);
        }
    }

    private ImageResult mapSingle(JsonNode root) {
        ImageResult result = new ImageResult();

        result.setSuccess(root.path("success").asBoolean());
        result.setStatus(root.path("status").asInt());
        result.setTotalCount(root.path("count").asInt());

        ImageItem item = objectMapper.treeToValue(root, ImageItem.class);

        result.setImages(List.of(item));
        return result;
    }

    private ImageResult mapMulti(JsonNode root) {
        ImageResult result = new ImageResult();

        result.setSuccess(root.path("success").asBoolean());
        result.setStatus(root.path("status").asInt());
        result.setTotalCount(root.path("count").asInt());

        List<ImageItem> items = new ArrayList<>();

        for (JsonNode images : root.path("images")) {
            ImageItem item = objectMapper.treeToValue(images, ImageItem.class);
            items.add(item);
        }
        result.setImages(items);
        return result;

    }
}
