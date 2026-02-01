package cl.duoc.app.model.repositories;

import cl.duoc.app.model.entities.RegistroVentaEntity;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface RegistroVentaRepository extends JpaRepository<RegistroVentaEntity, Long> {

}