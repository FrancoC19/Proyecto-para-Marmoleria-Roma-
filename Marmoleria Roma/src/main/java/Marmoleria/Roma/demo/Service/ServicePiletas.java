package Marmoleria.Roma.demo.Service;

import Marmoleria.Roma.demo.Modelos.Elementos.Piletas;
import Marmoleria.Roma.demo.Modelos.Enumeradores.Ambiente;
import Marmoleria.Roma.demo.Repository.RepositoryPiletas;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class ServicePiletas {
    @Autowired
    private RepositoryPiletas repoPiletas;

    public void guardarPileta(Piletas pileta){  validarInstalacion(pileta);repoPiletas.save(pileta);}

    public Piletas buscarPorId(Long id){
        return repoPiletas.findById(id).orElse(null);
    }

    public Optional<List<Piletas>> buscarPorModelo(String modelo){ return Optional.of(repoPiletas.findByModelo(modelo));}

    public Optional<List<Piletas>> buscarPorMarca(String marca){return Optional.of(repoPiletas.findByMarca(marca));}

    public Optional<List<Piletas>> buscarModeloYMarca (String marca,String modelo){return Optional.of(repoPiletas.findByModeloAndMarca( modelo,marca));}

    public Optional<List<Piletas>> todasLasPiletas (){ return Optional.of(repoPiletas.findAll());}

    public void eliminarPileta (Piletas pileta){repoPiletas.delete(pileta);}

    @Transactional
    public void modificarPileta(Piletas piletas){
        validarInstalacion(piletas);
        try{
            repoPiletas.saveAndFlush(piletas);
        }catch (OptimisticLockingFailureException e){
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "La pileta fue modificado por otro usuario"
            );
        }
    }
    private void validarInstalacion(Piletas p) {
        if (p.getAmbiente() == Ambiente.COCINA) {
            p.setInstalacion(null);
        } else if (p.getAmbiente() == Ambiente.BANIO && p.getInstalacion() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Las piletas de baño deben indicar si son de apoyo o bajo mesada");
        }
    }

}
