package Marmoleria.Roma.demo.Controller;

import Marmoleria.Roma.demo.Excepciones.GriferiaNoEncontrada;
import Marmoleria.Roma.demo.Modelos.Elementos.Griferias;
import Marmoleria.Roma.demo.Service.ServiceGriferias;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/Griferias")
public class ControllerGriferias {
    @Autowired
    ServiceGriferias service;

    @PreAuthorize("hasAnyRole('USUARIO','ADMINISTRADOR')")
    @PostMapping("/Guardar")
    public ResponseEntity<Map<String, String>> guardar(@Valid @RequestBody Griferias g) {
        if (service.buscarPorCodigo(g.getCodigo()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Ya existe una grifería con ese código");
        }
        service.guardarGriferia(g);
        return ResponseEntity.ok(Map.of("mensaje", "Grifería guardada correctamente"));
    }

    @PreAuthorize("hasAnyRole('USUARIO','ADMINISTRADOR')")
    @GetMapping("/Todas")
    public List<Griferias> todas() { return service.todas(); }

    @PreAuthorize("hasAnyRole('USUARIO','ADMINISTRADOR')")
    @GetMapping("/BuscarId/{id}")
    public Griferias buscarPorId(@PathVariable long id) {
        Griferias g = service.buscarPorId(id);
        if (g == null) throw new GriferiaNoEncontrada("Grifería no encontrada");
        return g;
    }

    @PreAuthorize("hasAnyRole('USUARIO','ADMINISTRADOR')")
    @PutMapping("/Modificar/{id}")
    public ResponseEntity<Griferias> modificar(@PathVariable long id,
                                               @Valid @RequestBody Griferias datos) {
        return Optional.ofNullable(service.buscarPorId(id)).map(g -> {
            g.setMarca(datos.getMarca());
            g.setModelo(datos.getModelo());
            g.setCodigo(datos.getCodigo());
            g.setCosto(datos.getCosto());
            g.setPrecio(datos.getPrecio());
            g.setAmbiente(datos.getAmbiente());
            g.setTipo(datos.getTipo());
            g.setCantidad(datos.getCantidad());
            service.modificarGriferia(g);
            return ResponseEntity.ok(g);
        }).orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @PreAuthorize("hasAnyRole('USUARIO','ADMINISTRADOR')")
    @PutMapping("/ModificarStock/{id}/{cantidad}")
    public ResponseEntity<String> actualizarStock(@PathVariable long id, @PathVariable int cantidad) {
        if (cantidad < 0) return ResponseEntity.badRequest().body("La cantidad no puede ser negativa");
        return Optional.ofNullable(service.buscarPorId(id)).map(g -> {
            g.setCantidad(cantidad);
            service.modificarGriferia(g);
            return ResponseEntity.ok("Stock actualizado correctamente");
        }).orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).body("Grifería no encontrada"));
    }

    @PreAuthorize("hasRole('ADMINISTRADOR')")
    @DeleteMapping("/Eliminar/{id}")
    public ResponseEntity<String> eliminar(@PathVariable long id) {
        Griferias g = service.buscarPorId(id);
        if (g == null) return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Grifería no encontrada");
        service.eliminarGriferia(g);
        return ResponseEntity.ok("Grifería eliminada correctamente");
    }
}
