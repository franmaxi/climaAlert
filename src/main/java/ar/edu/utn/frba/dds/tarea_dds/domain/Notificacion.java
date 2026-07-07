package ar.edu.utn.frba.dds.tarea_dds.domain;

public class Notificacion {
    private String email;
    private Alerta alerta;

    public Notificacion(String email,Alerta alerta){
        this.alerta = alerta;
        this.email = email;
    }
}
