package pe.edu.upeu.service;

import pe.edu.upeu.model.Vehiculo;
import java.util.List;

public interface VehiculoService {
    void save(Vehiculo v);
    List<Vehiculo> finAll();
    void update(Vehiculo v);
    void delete(String placa);
}