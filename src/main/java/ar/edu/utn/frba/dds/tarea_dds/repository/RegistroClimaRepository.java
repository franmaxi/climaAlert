package ar.edu.utn.frba.dds.tarea_dds.repository;

import ar.edu.utn.frba.dds.tarea_dds.domain.RegistroClima;

import java.util.ArrayList;
import java.util.List;

public interface RegistroClimaRepository {
     List<RegistroClima> findAll();
     void save(RegistroClima registro);
     RegistroClima getLast();
}
