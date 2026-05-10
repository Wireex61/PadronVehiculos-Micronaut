package pe.edu.upeu.service;

import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import pe.edu.upeu.model.Vehiculo;
import pe.edu.upeu.repository.VehiculoRepository;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Singleton
public class VehiculoServiceImp implements VehiculoService {

    @Inject
    private VehiculoRepository vr;

    @Override
    public void save(Vehiculo v) {
        vr.save(v);
    }

    @Override
    public List<Vehiculo> finAll() {
        return StreamSupport.stream(vr.findAll().spliterator(), false)
                .collect(Collectors.toList());
    }

    @Override
    public void update(Vehiculo v) {
        vr.update(v); // Micronaut Data JDBC usa update para entidades existentes
    }

    @Override
    public void delete(String placa) {
        vr.deleteById(placa);
    }
}