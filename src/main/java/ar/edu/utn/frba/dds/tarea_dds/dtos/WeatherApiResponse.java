package ar.edu.utn.frba.dds.tarea_dds.dtos;

import lombok.Data;

@Data
public class WeatherApiResponse {
    private Location location;
    private Current current;

    @Data
    public static class Location {
        private String name;
        private String country;
        private String localtime;
    }

    @Data
    public static class Current {
        private double temp_c;
        private int humidity;
    }
}
