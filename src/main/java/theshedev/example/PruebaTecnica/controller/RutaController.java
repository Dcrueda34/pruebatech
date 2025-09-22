package theshedev.example.PruebaTecnica.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import theshedev.example.PruebaTecnica.entity.Ruta;
import theshedev.example.PruebaTecnica.service.RutaService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/rutas")
public class RutaController {

    @Autowired
    private RutaService rutaService;

    @GetMapping
    public List<Ruta> obtenerTodas(){
        return rutaService.obtenerTodas();
    }

    @GetMapping("/{id}")
    public Optional<Ruta> obtenerPorId(@PathVariable Long id) {
        return rutaService.obtenerPorId(id);
    }

    @PostMapping
    public Ruta crear(@RequestBody Ruta ruta) {
        return rutaService.crear(ruta);
    }

    @PutMapping("/{id}")
    public Ruta actualizar(@PathVariable Long id, @RequestBody Ruta ruta) {
        return rutaService.actualizar(id, ruta);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        rutaService.eliminar(id);
    }
}
