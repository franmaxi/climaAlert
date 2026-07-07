package ar.edu.utn.frba.dds.tarea_dds.client;

import ar.edu.utn.frba.dds.tarea_dds.dtos.WeatherApiResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Component
public class WeatherApiClient {

    private final RestTemplate restTemplate;
    
    @Value("${weatherapi.url}")
    private String apiUrl;
    
    @Value("${weatherapi.key}")
    private String apiKey;

    public WeatherApiClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public WeatherApiResponse getCurrentWeather(String location) {
        String url = apiUrl + "/current.json?key=" + apiKey + "&q=" + location;

        return restTemplate.getForObject(url, WeatherApiResponse.class);
    }
}
