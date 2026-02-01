package cl.duoc.app.controller;

import cl.duoc.app.model.dto.VentaDTO;
import cl.duoc.app.model.entities.VentaEntity;
import cl.duoc.app.model.repositories.VentaRepository;
import cl.duoc.app.services.WebPayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("*")
public class WebPayController {

    @Autowired
    WebPayService webPayService;

    @Autowired
    VentaRepository ventaRepository;


    @PostMapping("/db/venta")
    public VentaDTO initTransacion(@RequestBody VentaDTO ventaDto){
        return webPayService.initTransaction(ventaDto);
    }


    @GetMapping("/db/venta")
    public List<VentaEntity> listarVentas() {
        return ventaRepository.findAll();
    }

    @DeleteMapping("/db/venta/{id}")
    public boolean eliminarVenta(@PathVariable Long id) {
        try {
            ventaRepository.deleteById(id);
            return true;
        } catch (Exception e) {
            return false;
        }
    }


}