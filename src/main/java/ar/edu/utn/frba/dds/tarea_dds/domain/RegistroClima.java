package ar.edu.utn.frba.dds.tarea_dds.domain;



import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
public class RegistroClima {
    @Setter
    private Long id;
    private LocalDateTime fechaRegistro;
    private Double temperatura;
    private Integer humedad;
    private String ubicacion;

    public RegistroClima(LocalDateTime fechaRegistro,Double temperatura, Integer humedad,String ubicacion){
        this.fechaRegistro = fechaRegistro;
        this.temperatura = temperatura;
        this.humedad = humedad;
        this.ubicacion = ubicacion;
    }

    @Override
    public String toString() {
        return "RegistroClima{" +
                "id=" + id +
                ", fechaRegistro=" + fechaRegistro +
                ", temperatura=" + temperatura +
                ", humedad=" + humedad +
                ", ubicacion='" + ubicacion + '\'' +
                '}';
    }

}
