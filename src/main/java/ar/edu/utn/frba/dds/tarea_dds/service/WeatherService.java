package ar.edu.utn.frba.dds.tarea_dds.service;

import ar.edu.utn.frba.dds.tarea_dds.client.WeatherApiClient;
import ar.edu.utn.frba.dds.tarea_dds.domain.Alerta;
import ar.edu.utn.frba.dds.tarea_dds.domain.RegistroClima;
import ar.edu.utn.frba.dds.tarea_dds.dtos.WeatherApiResponse;
import ar.edu.utn.frba.dds.tarea_dds.repository.MemoriaRegistroClimaRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class WeatherService {

    private final WeatherApiClient weatherApiClient;
    private final MemoriaRegistroClimaRepository repository;
    private final EmailService emailService;

    @Value("${weatherapi.location}")
    private String location;

    public WeatherService(WeatherApiClient weatherApiClient, MemoriaRegistroClimaRepository repository, EmailService emailService) {
        this.weatherApiClient = weatherApiClient;
        this.repository = repository;
        this.emailService = emailService;
    }

    public void obtenerYGuardarClimaActual() {
        try {
            System.out.println("Obteniendo clima actual para " + location + "...");
            WeatherApiResponse response = weatherApiClient.getCurrentWeather(location);
            
            if (response != null && response.getCurrent() != null) {
                RegistroClima registro = new RegistroClima(
                        LocalDateTime.now(),
                        response.getCurrent().getTemp_c(),
                        response.getCurrent().getHumidity(),
                        location
                );
                repository.save(registro);
                System.out.println("Registro de clima guardado: " + registro);
            }
        } catch (Exception e) {
            System.err.println("Error obteniendo los datos del clima: " + e.getMessage());
        }
    }

    public void procesarAlertas() {
        RegistroClima ultimoRegistro = repository.getLast();
        if (ultimoRegistro != null) {
            System.out.println("Procesando ultimo registro" + ultimoRegistro);
            //entiendo que se tienen que cumplir ambas para que sea critica
            if (ultimoRegistro.getTemperatura() > 35.0 && ultimoRegistro.getHumedad() > 60) {
                System.out.println("Generando alerta");
                Alerta alerta = new Alerta(
                        LocalDateTime.now(),
                        ultimoRegistro.getTemperatura(),
                        ultimoRegistro.getHumedad(),
                        "Temperatura mayor a 35° y humedad superior al 60% detectada en " + ultimoRegistro.getUbicacion()
                );
                
                emailService.sendAlertEmail(alerta);
            } else {
                System.out.println("No se genero alerta.");
            }
        } else {
            System.out.println("No hay registros climáticos para procesar.");
        }
    }
}
