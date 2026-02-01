package cl.duoc.app.controller;

import cl.duoc.app.model.entities.RegistroVentaEntity;
import cl.duoc.app.model.repositories.RegistroVentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/db/registro-ventas")
@CrossOrigin("*")
public class RegistroVentaController {

    @Autowired
    RegistroVentaRepository repository;

    @PostMapping
    public RegistroVentaEntity guardar(@RequestBody RegistroVentaEntity venta) {
        return repository.save(venta);
    }

    @GetMapping
    public List<RegistroVentaEntity> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public RegistroVentaEntity buscar(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public boolean eliminar(@PathVariable Long id) {
        try {
            repository.deleteById(id);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}