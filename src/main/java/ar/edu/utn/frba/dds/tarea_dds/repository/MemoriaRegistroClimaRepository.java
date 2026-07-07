package ar.edu.utn.frba.dds.tarea_dds.repository;

import ar.edu.utn.frba.dds.tarea_dds.domain.RegistroClima;
import ar.edu.utn.frba.dds.tarea_dds.utils.GeneradorIdSecuencial;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class MemoriaRegistroClimaRepository implements RegistroClimaRepository {

    private final List<RegistroClima> registros = new ArrayList<>();
    private final GeneradorIdSecuencial generadorId = new GeneradorIdSecuencial();

    @Override
    public List<RegistroClima> findAll() {
        return new ArrayList<>(registros);
    }

    @Override
    public void save(RegistroClima registro) {
        registro.setId(generadorId.nextId());
        registros.add(registro);
    }

    @Override
    public RegistroClima getLast() {
        if (registros.isEmpty()) {
            return null;
        }
        return registros.getLast();
    }
}
