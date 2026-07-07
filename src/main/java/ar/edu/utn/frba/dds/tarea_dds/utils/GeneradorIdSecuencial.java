package ar.edu.utn.frba.dds.tarea_dds.utils;

import java.util.concurrent.atomic.AtomicLong;

public class GeneradorIdSecuencial {
    private final AtomicLong contador = new AtomicLong(1);

    public Long nextId() {
        return contador.getAndIncrement();
    }
}
