package ar.edu.utn.frba.dds.tarea_dds.cron;

import ar.edu.utn.frba.dds.tarea_dds.service.WeatherService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ClimaScheduler {

    private final WeatherService weatherService;

    public ClimaScheduler(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @Scheduled(fixedRateString = "${cron.clima.registrar}")
    public void registrarClimaTask() {
        weatherService.obtenerYGuardarClimaActual();
    }

    @Scheduled(fixedRateString = "${cron.clima.procesar_alertas}")
    public void procesarAlertasTask() {
        weatherService.procesarAlertas();
    }
}
