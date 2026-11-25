package com.prueba1.repository;

import com.prueba1.model.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {
    // Caso especial 3: Salario mayor a un valor
    List<Empleado> findBySalarioGreaterThan(Double salario);
}
