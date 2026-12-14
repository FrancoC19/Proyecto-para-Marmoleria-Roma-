package Marmoleria.Roma.demo.Repository;

import Marmoleria.Roma.demo.Modelos.Elementos.Griferias;
import Marmoleria.Roma.demo.Modelos.Enumeradores.Ambiente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.ArrayList;
import java.util.Optional;

public interface RepositoryGriferias extends JpaRepository<Griferias, Long> {
    Optional<Griferias> findByCodigo(String codigo);
    ArrayList<Griferias> findByAmbiente(Ambiente ambiente);
}
