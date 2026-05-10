package pe.edu.upeu.repository;

import io.micronaut.data.jdbc.annotation.JdbcRepository;
import io.micronaut.data.model.query.builder.sql.Dialect;
import io.micronaut.data.repository.CrudRepository;
import pe.edu.upeu.model.Vehiculo;

@JdbcRepository(dialect = Dialect.H2)
public interface VehiculoRepository extends CrudRepository<Vehiculo, String> {
    // Hereda automáticamente: save, findAll, findById, deleteById, etc.
}