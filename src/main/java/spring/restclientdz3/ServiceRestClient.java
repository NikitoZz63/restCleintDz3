package spring.restclientdz3;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import spring.restclientdz3.dto.response.Rating;

@Service
public class ServiceRestClient {

    private final RestClient restClient;

    public ServiceRestClient(RestClient restClient) {
        this.restClient = restClient;
    }

    public String getImage(
            String category,
            int count, String additionalTags,
            String blacklistedTags,
            Rating rating) {
        return restClient
                .get()
                .uri(uriBuilder -> {
                    uriBuilder.path("/" + category)
                            .queryParam("count", count)
                            .queryParam("rating", rating);

                    if (additionalTags != null && !additionalTags.isEmpty()) {
                        uriBuilder.queryParam("additionalTags", additionalTags);
                    }

                    if (blacklistedTags != null && !blacklistedTags.isEmpty()) {
                        uriBuilder.queryParam("blacklistedTags", blacklistedTags);
                    }
                    var uri = uriBuilder.build();
//                    System.out.println("ЮРИЙ" + uri);
                    return uri;
                }).retrieve().body(String.class);
    }

}

