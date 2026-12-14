package Marmoleria.Roma.demo.Service;

import Marmoleria.Roma.demo.Modelos.Elementos.Griferias;
import Marmoleria.Roma.demo.Repository.RepositoryGriferias;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class ServiceGriferias {
    @Autowired
    private RepositoryGriferias repo;

    public void guardarGriferia(Griferias g) { repo.save(g); }
    public Griferias buscarPorId(Long id) { return repo.findById(id).orElse(null); }
    public Optional<Griferias> buscarPorCodigo(String codigo) { return repo.findByCodigo(codigo); }
    public List<Griferias> todas() { return repo.findAll(); }
    public void eliminarGriferia(Griferias g) { repo.delete(g); }

    @Transactional
    public void modificarGriferia(Griferias g) {
        try {
            repo.saveAndFlush(g);
        } catch (OptimisticLockingFailureException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "La grifería fue modificada por otro usuario");
        }
    }
}
