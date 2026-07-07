package ar.edu.utn.frba.dds.tarea_dds.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Getter
public class Alerta {
    private LocalDateTime fecha;
    private Double temperatura;
    private Integer humedad;
    private String mensaje;

    public Alerta(LocalDateTime fecha,Double temperatura, Integer humedad, String mensaje){
        this.fecha = fecha;
        this.temperatura = temperatura;
        this.humedad = humedad;
        this.mensaje = mensaje;
    }
}
